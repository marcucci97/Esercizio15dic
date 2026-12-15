package dic15;
import java.util.Scanner;

public class RecProgrammaTest {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		 RecProgramma rec = new RecProgramma();

	        do {
	            System.out.print("Canale (1-160): ");
	            rec.setCanale(scanner.nextInt());
	        } while (rec.getCanale() == 0);

	        do {
	            System.out.print("Anno (2026-2028): ");
	            rec.setAnno(scanner.nextInt());
	        } while (rec.getAnno() == 0);

	        do {
	            System.out.print("Mese (1-12): ");
	            rec.setMese(scanner.nextInt());
	        } while (rec.getMese() == 0);

	        do {
	            System.out.print("Giorno (1-31): ");
	            rec.setGiorno(scanner.nextInt());
	        } while (rec.getGiorno() == 0);

	        int o;
	        do {
	            System.out.print("Ora (0-23): ");
	            o = scanner.nextInt();
	            rec.setOra(o);
	        } while (o < 0 || o > 23);

	        int m;
	        do {
	            System.out.print("Minuto (0-59): ");
	            m = scanner.nextInt();
	            rec.setMinuto(m);
	        } while (m < 0 || m > 59);

	        do {
	            System.out.print("Durata in minuti: ");
	            rec.setDurataRegistrazione(scanner.nextInt());
	        } while (rec.getDurataRegistrazione() == 0);

	        System.out.println("--- RIEPILOGO REGISTRAZIONE ---");
	        System.out.println("Canale: " + rec.getCanale() + " | Data: " + rec.getGiorno() + "/" + rec.getMese() + "/" + rec.getAnno());
	        System.out.println("Inizio: " + rec.getOra() + ":" + rec.getMinuto() + " | Durata: " + rec.getDurataRegistrazione() + " minuti");
	        
	        scanner.close();
	        System.exit(0);
	    }
	}
