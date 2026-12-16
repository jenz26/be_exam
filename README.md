# Travel Planner

API REST per organizzare viaggi, destinazioni, trasporti, alloggi ed escursioni. Per ogni viaggio si possono registrare le spese, consultarle in ordine di data e calcolare il totale in euro.

## Avvio

Servono JDK 17 e PostgreSQL. Il progetto include il Maven Wrapper.

1. Creare un database vuoto chiamato `travel_planner_corso`.
2. Impostare le variabili d'ambiente nel terminale o nella configurazione Run di IntelliJ. L'applicazione non legge automaticamente i file `.env`.
3. Dalla cartella del progetto eseguire `.\mvnw.cmd spring-boot:run` in PowerShell oppure `sh mvnw spring-boot:run` su Linux e macOS. In IntelliJ si può avviare direttamente `TravelPlannerApplication`.

Hibernate crea le tabelle all'avvio. L'API risponde su `http://localhost:8080`.

### Configurazione

| Variabile | Uso | Significato |
| --- | --- | --- |
| `DB_URL` | Opzionale | Default `jdbc:postgresql://localhost:5433/travel_planner_corso`. Cambiare la porta se PostgreSQL usa 5432. |
| `DB_USER` | Opzionale | Default `postgres`. |
| `DB_PASSWORD` | Obbligatoria | Password dell'utente PostgreSQL. |
| `JWT_SECRET` | Obbligatoria | Chiave casuale Base64 di almeno 32 byte decodificati. |
| `CLOUDINARY_CLOUD_NAME` | Per la foto | Nome dell'ambiente Cloudinary. |
| `CLOUDINARY_API_KEY` | Per la foto | Chiave con permessi di caricamento nella cartella del progetto. |
| `CLOUDINARY_API_SECRET` | Per la foto | Segreto della chiave. |

Per generare una chiave JWT valida in PowerShell, eseguire il comando seguente e copiare il risultato in `JWT_SECRET`.

```powershell
$jwtBytes = New-Object byte[] 32
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($jwtBytes)
[Convert]::ToBase64String($jwtBytes)
$rng.Dispose()
```

### Servizi esterni

**Cloudinary** gestisce la foto del profilo. La chiave deve poter caricare e sostituire immagini nella cartella dinamica `travel-planner-corso/profili`. Senza le tre variabili Cloudinary, il caricamento restituisce 503 e le altre funzioni restano disponibili. Il database conserva l'URL pubblico della foto. Un nuovo caricamento sostituisce la foto dello stesso utente.

**[Open-Meteo](https://open-meteo.com/en/docs)** fornisce le temperature minime e massime in gradi Celsius e le precipitazioni in millimetri per sette giorni a partire da oggi, nel fuso della destinazione. Le date del viaggio non cambiano il periodo. Per uso didattico non serve una chiave. La ricerca geografica usa i dati di [GeoNames](https://www.geonames.org/) e sceglie il primo risultato nel paese indicato. Per le città omonime si possono controllare regione e coordinate nella risposta.

## Autenticazione e permessi

Registrazione e login sono pubblici. Per le altre richieste usare `Authorization: Bearer <token>`. Il JWT dura un'ora. Le password vengono salvate con BCrypt e ogni nuovo utente riceve il ruolo `USER`.

| Ruolo | Lettura | Modifica/eliminazione |
| --- | --- | --- |
| USER | Viaggi propri e dati collegati | Solo i propri |
| TRAVEL_AGENT | Tutti i viaggi e dati collegati | Solo i propri |
| ADMIN | Tutti | Tutti |

Il profilo e la foto sono personali per tutti i ruoli. Ogni viaggio creato tramite API appartiene all'utente autenticato. Eventuali viaggi preesistenti senza proprietario sono visibili solo ad agenti e amministratori. Per eliminare un viaggio occorre prima rimuovere destinazioni, attività e spese, altrimenti l'API risponde con 409.

## Prova con Postman

Importare la [raccolta Postman](postman/Travel-Planner.postman_collection.json) e controllare che `baseUrl` corrisponda all'indirizzo del server. Eseguire le cartelle in ordine. Alcune richieste verificano risposte di errore previste. L'esito si legge in **Test Results**.

1. **Flusso principale**. Registra il proprietario, esegue il login e salva automaticamente il token e gli ID delle risorse create.
2. **API esterne**. Per la foto selezionare un JPEG o PNG fino a 2 MiB in **Body > form-data > foto**. Per il meteo serve una destinazione con città e paese, ad esempio Roma e Italia.
3. **Permessi**. Aprire **Preparazione account** e inviare le tre registrazioni. Se l'email esiste, la risposta prevista è 409. Prima dei login assegnare i ruoli come indicato sotto. I tre login salvano i token separatamente. Eseguire quindi le cinque prove di accesso.
4. **Appartenenza e pulizia dati creati**. Verifica che le risorse appartengano al viaggio indicato e le elimina insieme ai viaggi di prova. Gli account restano registrati.

### Assegnazione dei ruoli per la cartella 3

Eseguire queste query una volta nel database di prova, dopo aver verificato che le email corrispondano ai due account appena creati. Se si cambiano le email in Postman, aggiornarle anche qui.

```sql
UPDATE users SET ruolo = 'TRAVEL_AGENT' WHERE email = 'agente-esame@example.com';
UPDATE users SET ruolo = 'ADMIN' WHERE email = 'admin-esame@example.com';
```

Ogni comando deve aggiornare una riga. Il terzo account resta `USER`. Quando scadono i token basta ripetere i rispettivi login.

## Test e build

Eseguire `.\mvnw.cmd verify` in PowerShell oppure `sh mvnw verify` su Linux e macOS. Maven esegue i test JUnit e genera il JAR in `target/`.

I test verificano le regole su utenti, viaggi, alloggi, escursioni e spese senza avviare Spring. Per provare le API con PostgreSQL, JWT e i servizi esterni usare la raccolta Postman.
