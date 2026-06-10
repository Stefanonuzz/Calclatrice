# Esercizio 01 — Calcolatrice CLI con gestione eccezioni

**Fase**: 1 — Java Foundations  
**Argomenti coperti**: Operatori aritmetici, operatori relazionali/logici, condizionali (if/else, switch), loop, eccezioni base, input da console (Scanner)  
**Lezioni di riferimento**: Arithmetic Operators · Relational Operators · Logical Operators · If Else · Switch Statement · While Loop · For Loop · What is Exception · Exception Handling using try catch · User Input using BufferedReader and Scanner

---

## Obiettivo

Costruire una calcolatrice interattiva da terminale che:
- accetta due numeri e un'operazione dall'utente
- esegue il calcolo
- gestisce errori (divisione per zero, input non valido)
- gira in loop finché l'utente non decide di uscire

È il primo programma "vero" che mette insieme tutto ciò che si studia nelle prime lezioni: operatori, condizionali, loop e gestione delle eccezioni.

---

## Requisiti funzionali

### R1 — Operazioni supportate
La calcolatrice deve supportare:
| Simbolo | Operazione |
|---------|-----------|
| `+` | Addizione |
| `-` | Sottrazione |
| `*` | Moltiplicazione |
| `/` | Divisione (intera) |
| `%` | Modulo (resto della divisione) |
| `^` | Potenza (es. 2^8 = 256) |

### R2 — Flusso di interazione
```
Benvenuto nella Calcolatrice CLI!
Digita 'exit' per uscire.

Inserisci il primo numero: 10
Inserisci l'operatore (+, -, *, /, %, ^): /
Inserisci il secondo numero: 0

ERRORE: Divisione per zero non consentita.

Inserisci il primo numero: 10
Inserisci l'operatore (+, -, *, /, %, ^): /
Inserisci il secondo numero: 3

Risultato: 10 / 3 = 3

Inserisci il primo numero: exit

Arrivederci!
```

### R3 — Gestione errori obbligatoria
| Situazione | Comportamento atteso |
|------------|---------------------|
| Divisione per zero (`/ 0` o `% 0`) | Stampa messaggio di errore, **non** va in crash, torna al menu |
| Input non numerico (es. `abc` al posto di un numero) | Stampa "Input non valido, riprova." e richiede di nuovo il numero |
| Operatore non riconosciuto | Stampa "Operatore non supportato." e richiede di nuovo |
| Potenza con esponente negativo | Stampa avviso e restituisce 0 (semplificazione accettabile) |

### R4 — Uscita
L'utente può digitare `exit` (case-insensitive) al posto del primo numero per terminare il programma.

---

## Struttura del codice suggerita

Non esiste un'unica soluzione giusta, ma questa struttura è un buon punto di partenza:

```
src/
└── main/
    └── java/
        └── calculator/
            ├── Main.java              ← entry point, gestisce il loop principale
            ├── Calculator.java        ← logica di calcolo (metodi per ogni operazione)
            └── InputReader.java       ← lettura e validazione input da console
```

### Responsabilità di ogni classe

**`Calculator.java`**
- Deve avere un metodo `calculate(double a, String operator, double b)` che restituisce il risultato
- Non usa `System.out` direttamente: lancia eccezioni in caso di errore, è il chiamante a gestirle
- Esempio di firma:
```java
public double calculate(double a, String operator, double b) throws ArithmeticException, IllegalArgumentException {
    // ...
}
```

**`InputReader.java`**
- Legge l'input dell'utente con `Scanner`
- Ha metodi separati per leggere un numero e per leggere un operatore
- Gestisce `InputMismatchException` internamente, richiedendo l'input finché non è valido

**`Main.java`**
- Contiene il loop `while(true)` che coordina tutto
- Chiama `InputReader` per leggere, `Calculator` per calcolare, stampa il risultato
- Gestisce il caso `exit`

---

## Step by step

Costruisci il programma in questa sequenza. Non andare al passo successivo finché quello corrente non funziona.

### Step 1 — Versione minima (no loop, no eccezioni)
Scrivi un programma che:
1. Chiede all'utente due numeri e un operatore (hardcoded come variabili va benissimo)
2. Fa il calcolo con `if/else` o `switch`
3. Stampa il risultato

```java
// Punto di partenza: tutto in main, nessuna classe separata
double a = 10;
double b = 3;
String op = "/";
// calcola e stampa
```

✅ **Verifica**: `10 / 3` stampa `3.0`, `2 ^ 8` stampa `256.0`

---

### Step 2 — Aggiungi input da console
Sostituisci i valori hardcoded con `Scanner`:

```java
Scanner scanner = new Scanner(System.in);
System.out.print("Inserisci il primo numero: ");
double a = scanner.nextDouble();
```

✅ **Verifica**: il programma legge i valori dall'utente e calcola correttamente

---

### Step 3 — Gestisci la divisione per zero
Prima di dividere, controlla se `b == 0`:

```java
if (op.equals("/") && b == 0) {
    System.out.println("ERRORE: Divisione per zero non consentita.");
} else {
    // calcola
}
```

✅ **Verifica**: `10 / 0` stampa l'errore senza crashare

---

### Step 4 — Aggiungi il loop
Avvolgi tutto in un `while(true)` e aggiungi la condizione di uscita:

```java
while (true) {
    System.out.print("Inserisci il primo numero (o 'exit'): ");
    String input = scanner.next();
    if (input.equalsIgnoreCase("exit")) break;
    double a = Double.parseDouble(input);
    // resto del codice...
}
```

✅ **Verifica**: il programma continua a girare dopo ogni calcolo, si ferma con `exit`

---

### Step 5 — Gestisci input non valido con try/catch
Se l'utente digita `abc` al posto di un numero, `Double.parseDouble("abc")` lancia `NumberFormatException`. Catturala:

```java
try {
    double a = Double.parseDouble(input);
} catch (NumberFormatException e) {
    System.out.println("Input non valido, riprova.");
    continue; // torna all'inizio del loop
}
```

✅ **Verifica**: digitare `abc` non crasha il programma, torna a chiedere il numero

---

### Step 6 — Refactoring nelle classi
Ora che tutto funziona in `main`, estrai la logica nelle classi `Calculator` e `InputReader`.

- Il metodo `calculate()` di `Calculator` deve lanciare `ArithmeticException` per divisione per zero e `IllegalArgumentException` per operatore sconosciuto
- `Main` cattura queste eccezioni e stampa i messaggi di errore

✅ **Verifica**: il comportamento è identico a prima, ma il codice è organizzato in classi

---

## Comportamento atteso — esempi completi

```
Inserisci il primo numero: 15
Inserisci l'operatore: +
Inserisci il secondo numero: 7
Risultato: 15.0 + 7.0 = 22.0

Inserisci il primo numero: 2
Inserisci l'operatore: ^
Inserisci il secondo numero: 10
Risultato: 2.0 ^ 10.0 = 1024.0

Inserisci il primo numero: 9
Inserisci l'operatore: %
Inserisci il secondo numero: 4
Risultato: 9.0 % 4.0 = 1.0

Inserisci il primo numero: 5
Inserisci l'operatore: /
Inserisci il secondo numero: 0
ERRORE: Divisione per zero non consentita.

Inserisci il primo numero: hello
Input non valido, riprova.

Inserisci il primo numero: exit
Arrivederci!
```

---

## Domande di comprensione

Prima di considerare l'esercizio completo, riesci a rispondere a queste?

1. Qual è la differenza tra `int` e `double` per la divisione? Cosa stampa `10 / 3` se usi `int` invece di `double`?
2. Perché `"exit".equals(input)` è più sicuro di `input == "exit"` in Java?
3. Cosa succede se non catturi `NumberFormatException`? Chi la gestisce al tuo posto?
4. Nel tuo `switch` sull'operatore, cosa fa il `default`?
5. Perché nel metodo `calculate()` è meglio lanciare un'eccezione piuttosto che stampare direttamente il messaggio di errore?

---

## Bonus (se finisce in anticipo)

- **Bonus 1 — Cronologia**: tieni una `List<String>` con le ultime 5 operazioni eseguite. Aggiungi il comando `history` per stamparle.
- **Bonus 2 — Operatori logici**: aggiungi i comandi `max` e `min` (es. `max 3 7` → `7`).
- **Bonus 3 — Double vs Integer**: se entrambi i numeri sono interi (nessun decimale), mostra il risultato senza `.0` (es. `3` invece di `3.0`). Suggerimento: controlla con `a % 1 == 0`.
- **Bonus 4 — Input su una riga**: accetta il calcolo tutto su una riga, es. `10 / 3`, usando `split(" ")`.

---

## Concetti Java che questo esercizio consolida

| Concetto | Dove lo usi |
|----------|------------|
| `int` vs `double` | tipi dei numeri in ingresso |
| Operatori aritmetici (`+`, `-`, `*`, `/`, `%`) | nel metodo `calculate()` |
| `Math.pow()` | per l'operatore `^` |
| `if/else` e `switch` | selezione dell'operazione |
| `while (true)` + `break` | loop principale |
| `Scanner` | lettura input da console |
| `try/catch` | `NumberFormatException`, `ArithmeticException` |
| Lancio eccezioni (`throw`) | nel metodo `calculate()` |
| `String.equalsIgnoreCase()` | confronto stringhe |
| Refactoring in classi | separazione responsabilità |
