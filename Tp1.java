import java.util.Scanner;

public class Tp1 {

	// Le scanner permet de saisir au clavier des données lors de l'exécution du
	// programme.
	private static Scanner scanner;

	// Méthode principale
	public static void main(String[] args) {

		scanner = new Scanner(System.in);

		// Appel de la méthode de l'exercice 1.1
		// exercice1_1();
		// Appel de la méthode de l'exercice 1.2
		// exercice1_2();
		// Appel de la méthode de l'exercice 2.1
		// exercice2_1();
		// Appel de la méthode de l'exercice 2.2
		// exercice2_2();
		// Appel de la méthode de l'exercice 3.1
		// exercice3_1();
		// Appel de la méthode de l'exercice 4.1
		exercice4_1();

		scanner.close();
	}

	// Méthode de l'exercice n°1.1
	public static void exercice1_1() {

		// 1° - Déclaration
		String prenom;
		String nom;
		int age;

		// 2° - Initialisation
		System.out.print("Prénom : ");
		prenom = scanner.next();

		System.out.print("Nom : ");
		nom = scanner.next();

		System.out.print("Âge : ");
		age = scanner.nextInt();

		// 3° - Utilisation
		System.out.println("Bonjour " + prenom + " " + nom + " (" + age + " ans) .");
	}

	// Méthode de l'exercice n°1.2
	public static void exercice1_2() {
		int x;
		int y;

		System.out.print("Saisir valeur de x : ");
		x = scanner.nextInt();

		System.out.print("Saisir valeur de y : ");
		y = scanner.nextInt();

		// 2° - Permutation

		int tempx = x;
		int tempy = y;
		x = tempy;
		y = tempx;

		// 3° - Utilisation
		System.out.println("Les valeurs sont permutées, x vaut " + x + " et y vaut " + y + ".");
	}

	public static void exercice2_1() {
		String mots1;
		String mots2;

		System.out.print("Saisir un premier mot : ");
		mots1 = scanner.next();

		System.out.print("Saisir un deuxième mot : ");
		mots2 = scanner.next();

		if (mots1.length() > mots2.length()) {
			System.out.println(mots1 + " est le mot avec le plus de caractères.");
		} else {
			System.out.println(mots2 + " est le mot avec le plus de caractères.");
		}

		if (mots1.length() == mots2.length()) {
			System.out.println("Les deux mots ont le même nombre de caractères.");
		}
	}

	public static void exercice2_2() {
		int annee;

		System.out.print("Saisir une année : ");
		annee = scanner.nextInt();

		if ((annee % 4 == 0 && annee % 100 != 0) || (annee % 400 == 0)) {
			System.out.println("L annee " + annee + " est bissextile");
		} else {
			System.out.println("L annee " + annee + " n’est pas bissextile");
		}
	}

	public static void exercice3_1() {
		int minVal = Integer.MAX_VALUE;
		int maxVal = Integer.MIN_VALUE;
		int minIdx = -1;
		int maxIdx = -1;

		for (int i = 1; i <= 10; i++) {
			int rand = (int) (Math.random() * 101);
			System.out.println("le nombre " + i + " vaut " + rand);

			if (rand < minVal) {
				minVal = rand;
				minIdx = i;
			}
			if (rand > maxVal) {
				maxVal = rand;
				maxIdx = i;
			}
		}

		System.out.println("le maximum vaut " + maxVal + " (numéro " + maxIdx + ")");
		System.out.println("le minimum vaut " + minVal + " (numéro " + minIdx + ")");
	}

	public static void exercice4_1() {
		int number = (int) (Math.random() * 101);
		int tentatives = 0;
		int proposition = -1;

		while (proposition != number) {
			System.out.print("Entrer un nombre : ");
			proposition = scanner.nextInt();
			tentatives++;

			int diff = (proposition - number);

			if (diff > 20) {
				System.out.println("froid");
			} else if (diff >= 6 && diff <= 20) {
				System.out.println("tiède");
			} else if (diff >= 1 && diff <= 5) {
				System.out.println("chaud");
			} else {
				System.out.println("gagné en (" + tentatives + " tentatives)");
			}
		}
	}
}
