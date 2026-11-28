package techstore;

public class Main {
	public static void main(String[] args) {
		SystemeExploitation s1 = SystemeExploitation.Windows;
		SystemeExploitation s2 = SystemeExploitation.Ubuntu;
		System.out.println(s1);
		System.out.println(s2);
		for (SystemeExploitation s : SystemeExploitation.values()) {
			System.out.println(s);
		}
		 Mobile m1 = new Mobile(1, "iPhone 15", "REF-M1", 3500,
	                6.1, "A16", 6, SystemeExploitation.IOS,
	                48, 12, 2, 3500);

	        Mobile m2 = new Mobile(2, "Redmi", "REF-M2", 800,
	                6.5, "Snapdragon", 4, SystemeExploitation.Android,
	                50, 8, 2, 5000);

	        OrdinateurDeBureau od = new OrdinateurDeBureau(3, "HP Desktop", "REF-OD1", 1200,
	                24, "Intel i5", 16, SystemeExploitation.Windows,
	                512, "NVIDIA GTX", "500W");

	        OrdinateurPortable op = new OrdinateurPortable(4, "Dell XPS", "REF-OP1", 2800,
	                15.6, "Intel i7", 16, SystemeExploitation.Ubuntu,
	                1000, "Intel Iris", 6000);

	        ComposantStockage c1 = new ComposantStockage(5, "SSD 256", "REF-C1", 90, 256);
	        ComposantStockage c2 = new ComposantStockage(6, "SSD 1To", "REF-C2", 250, 1000);

	        Peripheriques p1 = new Peripheriques(7, "Souris", "REF-P1", 40,
	                "Bluetooth", "sans fil");
	        System.out.println(m1);
	        System.out.println(m2);
	        System.out.println(od);
	        System.out.println(op);
	        System.out.println(c1);
	        System.out.println(c2);
	        System.out.println(p1);
	        Garantissable[] garantissables = { m1, m2, od, op, c1, c2 };
	        for (Garantissable g : garantissables) {
	            System.out.println(g.getClass().getSimpleName()
	                    + " -> garantie : " + g.garantirAppareil() + " an(s)");
	        }
	    }
	}

