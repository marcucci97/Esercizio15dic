package dic15;

public class RecProgramma {
    private int canale, anno, mese, giorno, ora, minuto, durataRegistrazione;

    public void setCanale(int c) {
        if (c >= 1 && c <= 160) {
            canale = c;
            System.out.println("Ok, hai scelto il canale: " + c);
        } else {
            System.out.println("[ERRORE] Seleziona un canale valido nel tuo territorio[RM] (da 1 a 160)");
        }
    }

    public int getCanale() {
        return canale;
    }

    public void setAnno(int a) {
        if (a >= 2026 && a <= 2028) {
            anno = a;
            System.out.println("Hai selezionato l'anno: " + a);
        } else {
            System.out.println("[ERRORE] Selezionare una finestra temporale valida (dal 12/2026 al 12/2028)");
        }
    }

    public int getAnno() {
        return anno;
    }

    public void setMese(int me) {
        if (me >= 1 && me <= 12) {
            mese = me;
            System.out.println("Hai selezionato il mese: " + me);
        } else {
            System.out.println("[ERRORE] Seleziona un mese valido (da 1 a 12)");
        }
    }

    public int getMese() {
        return mese;
    }

    public void setGiorno(int g) {
        if (g >= 1 && g <= 31) {
            giorno = g;
            System.out.println("Ok, hai scelto il giorno: " + g);
        } else {
            System.out.println("[ERRORE] Seleziona un giorno valido (da 1 a 31)");
        }
    }

    public int getGiorno() {
        return giorno;
    }

    public void setOra(int o) {
        if (o >= 0 && o <= 23) {
            ora = o;
            System.out.println("Hai selezionato le ore: " + o);
        } else {
            System.out.println("[ERRORE] Selezionare un orario valido (MIN 0, MAX 23)");
        }
    }

    public int getOra() {
        return ora;
    }

    public void setMinuto(int m) {
        if (m >= 0 && m <= 59) {
            minuto = m;
            System.out.println("Hai selezionato i minuti: " + m);
        } else {
            System.out.println("[ERRORE] Selezionare minuti validi (MIN 0, MAX 59)");
        }
    }

    public int getMinuto() {
        return minuto;
    }

    public void setDurataRegistrazione(int durata) {
        if (durata > 0) {
            durataRegistrazione = durata;
            System.out.println("Durata impostata a: " + durata + " minuti");
        } else {
            System.out.println("[ERRORE] La durata deve essere maggiore di 0 minuti");
        }
    }

    public int getDurataRegistrazione() {
        return durataRegistrazione;
    }
    
    public void stampaDettagli() {
        System.out.println("--- RIEPILOGO REGISTRAZIONE ---");
        System.out.println("Canale: " + canale + " | Data: " + giorno + "/" + mese + "/" + anno);
        System.out.println("Inizio: " + ora + ":" + minuto + " | Durata: " + durataRegistrazione + " minuti");
    }
}