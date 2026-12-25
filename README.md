# Finanza — analisi di portafoglio da CSV

Applicazione console Java che legge un portafoglio finanziario da file CSV (`finanza.csv`: ISIN, etichetta, tipo — bond, equity, ETF — date e importi in EUR/USD) e lo elabora da riga di comando.

## Tecnologie

Java (progetto Eclipse), lettura ed elaborazione di file CSV.

## Struttura

```
Finance/
├── src/Finance/   # Main, Main2
├── finanza.csv    # portafoglio di esempio
└── data.csv
```

## Avvio

Importare la cartella `Finance/` in Eclipse ed eseguire `Finance.Main`, dalla cartella `Finance/` in modo che i CSV vengano trovati.

## Stato

Esercizio di studio: parsing CSV e modellazione di strumenti finanziari in Java.
