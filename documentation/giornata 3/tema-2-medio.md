# Tema 2 - Esercizio Medio: informazioni sulla palestra

## Obiettivo

Esporre `GET /api/info` per restituire il nome della palestra e i suoi orari di
apertura, leggendo entrambi i valori da `application.properties`. Se la
proprieta `palestra.apertura` manca, il controller deve usare un valore di
riserva. Il nome deve inoltre poter essere sostituito con un argomento passato
all'avvio dell'applicazione.

## Soluzione passo passo

1. **Configurare i valori.** In
   `src/main/resources/application.properties` sono definite
   `palestra.nome=Palestruccia` e `palestra.apertura=...`. Il secondo valore
   descrive gli orari d'esempio.
2. **Creare il controller.** In
   `src/main/java/it/corso/palestra/controller/InfoController.java`, `@RestController`
   registra un controller REST. L'iniezione tramite costruttore legge le due
   proprieta con `@Value`.
3. **Impostare il fallback.** Il placeholder
   `${palestra.apertura:Orari non specificati}` usa `Orari non specificati`
   quando `palestra.apertura` non e definita. Il nome non ha un fallback ed e
   richiesto dalla configurazione.
4. **Associare la rotta e costruire la risposta.** `@GetMapping("/api/info")`
   collega il metodo `info()` alle richieste GET; il metodo compone una stringa
   con nome e orari.
5. **Sovrascrivere il nome all'avvio.** Gli argomenti da riga di comando hanno
   precedenza sulla configurazione nel file. Passando
   `--palestra.nome=NomeProva`, il valore di `palestra.nome` viene sostituito
   senza modificare `application.properties` e gli orari restano invariati.

## Avvio e verifica manuale

Da PowerShell, nella cartella principale del progetto, avviare l'applicazione
passando il nome da usare:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--palestra.nome=NomeProva"
```

Quando il server e pronto, visitare `http://localhost:8080/api/info` oppure
eseguire in un secondo terminale:

```powershell
curl.exe http://localhost:8080/api/info
```

La risposta attesa con l'argomento dell'esempio e:

```text
Palestra: NomeProva; orari di apertura: Da lunedi a venerdi: 06:00-22:00; sabato e domenica: 08:00-20:00.
```

Senza l'argomento, il nome restituito e quello configurato in
`application.properties` (`Palestruccia`).

## Esecuzione dei test

Da PowerShell, nella cartella principale:

```powershell
.\mvnw.cmd test
```

Il test di `InfoController` verifica la rotta e il contenuto della risposta con
MockMvc. `PalestraApplicationTests` avvia il contesto Spring passando
`--palestra.nome=NomeDaCLI` e verifica che il controller riceva il nome
sovrascritto insieme agli orari configurati. I test verificano quindi
l'override senza richiedere un server persistente sulla porta 8080.
