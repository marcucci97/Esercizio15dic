package dic15;

public class Rettangolo {
	int base;
	int altezza;
	
	//costruttore 1 vuoto
	public Rettangolo() {}

	//costruttore 2 personalizzato
	public Rettangolo(int base, int altezza) {
		this.base = base;
		this.altezza = altezza;
	}
	
	//dimensioni tramite argomenti
	public void impostaDimensioni(int base, int altezza) {
		this.base = base;
		this.altezza = altezza;
	}

	//calcolare e visualizzare l'area
	public void stampaArea() {
		int area = base * altezza;
		System.out.println("L'area del rettangolo (" + base + "x" + altezza + ") è: " + area);
	}

	//disegnare il rettangolo con un simbolo a piacere
	public void disegna(char simbolo) {
		for (int i = 0; i < altezza; i++) {
			for (int j = 0; j < base; j++) {
				System.out.print(simbolo + " ");
			}
			System.out.println();
		}
	}
}
