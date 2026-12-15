package dic15;

public class RettangoloTest {
	public static void main(String[] args) {
		
	// 1° istanza, costruttore vuoto e dimensioni passate via metodo
	Rettangolo r1 = new Rettangolo();
	r1.impostaDimensioni(8, 3);
        
	System.out.println("--- PRIMO RETTANGOLO ---");
	r1.stampaArea();
	r1.disegna('*');

	System.out.println();

	// 2° istanza, costruttore personalizzato
	Rettangolo r2 = new Rettangolo(4, 10);
        
	System.out.println("--- SECONDO RETTANGOLO ---");
	r2.stampaArea();
	r2.disegna('#');
    } 
}

