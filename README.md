# ISPW · Tutoraggio 2026 - 2027

Materiale di supporto per il **tutoraggio del corso di Ingegneria del Software**,
Università degli Studi di Roma "Tor Vergata", A.A. 2026-2027.

Il repository raccoglie un caso d'uso modellato secondo il pattern **BCE**
(Boundary – Control – Entity), successivamente raffinato in **MVP** (Model – View – Presenter) e implementato in Java.

---

## Caso d'uso

| Caso d'uso | Cartella |
|------------|----------|
| Verbalizzazione esame | `verbalizzazione-esame/` |

Il professore compila il verbale, lo studente accetta o rifiuta il voto, il professore firma
e la segreteria vidima. L'applicazione si apre sempre come professore: studente e segreteria
compaiono come schermate aggiuntive che simulano le loro boundary.

---

## Cosa contiene

- **Interfaccia grafica e a riga di comando**: GUI in JavaFX (schermate disegnate in Scene Builder) e CLI,
  scelte all'avvio leggendo un file di configurazione.
- **Bean**
- **Eccezioni personalizzate**: ogni strato ha la sua eccezione e si fa *exception chaining*.
- **Controller applicativo stateless**
- **Persistenza tramite DAO**: due modalità, *demo* (i dati vivono solo in memoria) e *filesystem* (file CSV).

---

## Configurazione

Nella cartella principale del progetto si trova il file `config.properties`:

```properties
# Interfaccia utente: GUI oppure CLI
interfaccia=GUI
# Persistenza: DEMO oppure FS
persistenza=FS
```

Se il file manca o contiene valori non validi, l'applicazione parte in **CLI** con persistenza **demo**.

---

> **NOTE** 
> Il codice ha uno scopo strettamente didattico e contiene semplificazioni volute; si può consultare per avere un'idea di come **dovrebbe apparire** il progetto finale.
> 1. Si esorta, **dove possibile e qualora fossero migliori**, a intraprendere strade diverse da quella mostrata;
> 2. Il codice non presenta la versione di persistenza realizzata tramite DB;
> 3. Le schermate realizzate per la versione GUI sono state inserite SOLO per mostrare un altro modo di avvio dell'applicazione, quindi non rispettano in modo sempre rigoroso le regole di leggibilità e coerenza nello stile viste durante il corso;
> 4. Il codice non presenta test. 