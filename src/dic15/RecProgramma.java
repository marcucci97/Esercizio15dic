package dic15;

public class RecProgramma {
    private int canale, anno, mese, giorno, ora, minuto, durataRegistrazione;

    public void setCanale(int c) {
        if (c >= 1 && c <= 160) {
            canale = c;
            System.out.println("Ok, hai scelto il canale: " + c);
        } else {
            System.out.println("[ERRORE] Seleziona un canale valido nel tuo territorio[RM] (MIN 1, MAX 160)");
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
            System.out.println("[ERRORE] Selezionare una finestra temporale valida (MIN 2026, MAX 2028)");
        }
    }

    public int getAnno() {
        return anno;
    }

    public void setMese(int me) {
        if (me < 1 || me > 12) {
            System.out.println("[ERRORE] Seleziona un mese valido (MIN 1, MAX 12)");
            return;
        }
        
        if (getAnno() == 2026 && me != 12) {
        	System.out.println("[ERRORE] Seleziona il mese valido per il 2026, il 12. (Dicembre)");
        } else {
        	mese = me;
            System.out.println("Hai selezionato il mese: " + me);
        }
    }

    public int getMese() {
        return mese;
    }

	public void setGiorno(int g) {
		int maxGiorni = 31;

		//Aprile (4), Giugno (6), Settembre (9), Novembre (11)
		if (getMese() == 4 || getMese() == 6 || getMese() == 9 || getMese() == 11) {
			maxGiorni = 30;
		} else if (getMese() == 2) {
			//Febbraio
			if (getAnno() == 2028) {
				maxGiorni = 29;
			} else {
				maxGiorni = 28;
			}
		}

		if (g >= 1 && g <= maxGiorni) {
			giorno = g;
			System.out.println("Ok, hai scelto il giorno: " + g);
		} else {
			System.out.println("[ERRORE] Seleziona un giorno valido per questo mese (da 1 a " + maxGiorni + ")");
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
        if (durata <= 0 || durata > 600) {
            System.out.println("[ERRORE] Selezionare una durata valida (MIN 1, MAX 600)");
        } else {
        	durataRegistrazione = durata;
            System.out.println("Durata impostata a: " + durata + " minuti");
        }
    }

    public int getDurataRegistrazione() {
        return durataRegistrazione;
    }
}