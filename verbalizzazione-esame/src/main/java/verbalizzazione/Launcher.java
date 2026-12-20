/*
 *    Questo file è parte dei materiali di supporto sviluppati per il
 *    TUTORAGGIO del corso di ISPW (A.A. 2026-2027) presso
 *    l'Università degli Studi di Roma "Tor Vergata".
 *
 *    NOTA BENE: Il presente codice ha uno scopo strettamente didattico.
 *    È concepito ESCLUSIVAMENTE come una linea guida
 *
 */

package verbalizzazione;

import verbalizzazione.view.BoundaryFactory;

public class Launcher {
    public static void main(String[] args) {
        BoundaryFactory.getInstance().creaAvvio().avvia();
    }
}
