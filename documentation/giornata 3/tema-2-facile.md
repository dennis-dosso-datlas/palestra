# Tema 2 - Esercizio Facile: endpoint degli orari

## Obiettivo

Creare nel progetto `palestra` un controller che esponga `GET /api/orari` e
restituisca una stringa con gli orari di apertura della palestra.

## Soluzione passo passo

1. **Aggiungere un controller REST.** In
   `src/main/java/it/corso/palestra/controller/OrariController.java` la
   annotazione `@RestController` registra la classe come controller Spring e
   indica che il valore restituito da un metodo viene scritto direttamente
   nella risposta HTTP.
2. **Associare il metodo all'endpoint.** `@GetMapping("/api/orari")` collega
   le richieste HTTP GET a `/api/orari` al metodo `orari()`.
3. **Restituire gli orari.** Il metodo ritorna una stringa d'esempio:
   `Da lunedi a venerdi: 06:00-22:00; sabato e domenica: 08:00-20:00.`
   La traccia non impone orari specifici, quindi questi valori sono
   esemplificativi.
4. **Verificare endpoint e risposta.** Il test usa MockMvc per inviare una
   richiesta GET a `/api/orari` e controlla sia lo stato `200 OK` sia il testo
   restituito, senza dover avviare un server su una porta fissa.

## Avvio e verifica manuale

Avviare l'applicazione Spring Boot dall'IDE oppure dal terminale con
`.\mvnw.cmd spring-boot:run`. Quando l'applicazione è partita, aprire nel
browser `http://localhost:8080/api/orari` oppure eseguire:

```powershell
curl.exe http://localhost:8080/api/orari
```

La risposta attesa è:

```text
Da lunedi a venerdi: 06:00-22:00; sabato e domenica: 08:00-20:00.
```

## Esecuzione del test

Da PowerShell, nella cartella principale del progetto:

```powershell
.\mvnw.cmd test
```
