# Whitelabel Error Page su `/api/ping`

## Che cos'e la Whitelabel Error Page

La Whitelabel Error Page e la pagina di errore predefinita di Spring Boot,
mostrata quando una richiesta HTTP non puo essere gestita e non e stata
configurata una pagina di errore personalizzata. Non indica da sola la causa:
occorre controllare il codice HTTP e l'URL richiesto.

## Perche compare visitando `/api/ping`

Nel controller
`src/main/java/it/corso/palestra/controller/PingController.java`, il metodo
`ping()` e associato a questo percorso:

```java
@GetMapping("/ping")
```

Non c'e invece una mappatura per `/api/ping`. Di conseguenza, la richiesta
`GET http://localhost:8080/api/ping` non trova un handler e Spring Boot
restituisce un errore 404 (Not Found), visualizzandolo con la pagina Whitelabel.

La correzione piu semplice e usare il percorso effettivamente dichiarato:

```text
http://localhost:8080/ping
```

Con i valori correnti in `application.properties`, la risposta attesa e:

```text
pong da palestra (Palestruccia)
```

Il valore `Palestruccia` viene letto dalla proprieta `palestra.nome`; se la
proprieta non fosse presente, il controller userebbe il valore predefinito
`Palestrissima`.

## Verifica

Avviare l'applicazione dall'IDE oppure, dalla cartella del progetto, eseguire:

```powershell
.\mvnw.cmd spring-boot:run
```

Quindi aprire `http://localhost:8080/ping` nel browser, oppure usare PowerShell:

```powershell
curl.exe -i http://localhost:8080/ping
```

L'opzione `-i` mostra anche lo stato HTTP: per questa richiesta ci si aspetta
`200 OK`. Se si vuole mantenere il percorso `/api/ping`, bisogna modificare la
mappatura del controller, per esempio usando `@GetMapping("/api/ping")`.
