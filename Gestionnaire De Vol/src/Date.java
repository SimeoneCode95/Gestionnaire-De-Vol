/* Nom : Simeone Stellato et Alpha Louda Baldet
   Date  : 24 juin 2024
   Project : Gestionnaire de vols avec serveur SQL
 */

import java.time.LocalDate;

public class Date {
//Créations de variables pour définir les dates des vols.
	private int jour;
	private int mois;
	private int an;
	static public String tabMois[] = { null, "Janvier", "Février", "Mars", "Avril", "Mai", "Juin", "Juillet", "Aoét",
			"Septembre", "Octobre", "Novembre", "Décembre" };
	static public LocalDate dateActuelle = LocalDate.now();

	public Date() {
		jour = mois = 1;
		an = 2000;
	}

	public Date(int jour, int mois, int an) {
		this.jour = jour;
		this.mois = mois;
		this.an = an;
	}

// Constructeurs Get et Set.
	public int getJour() {
		return this.jour;
	}

	public int getMois() {
		return this.mois;
	}

	public int getAn() {
		return this.an;
	}

	//Méthode String pour valider la date rentrée par l'utilisateur.
	public static String validerDate(int jour, int mois, int an, boolean etat[]) {
	    String message = "";
	    int nbJours = 0;

// Boucle If pour valider le mois.
	    if (mois < 1 || mois > 12) {
	        etat[1] = false;
	        message += "Mois " + mois + " n'est pas valide [1-12].\n";
	    } else {
	        etat[1] = true;
	    }

// Boucle If pour valider le jour.
	    if (etat[1]) {
	        nbJours = determinerNbJoursMois(mois, an);
	        if (jour > nbJours || jour <= 0) {
	            etat[0] = false;
	            message += "Jour " + jour + " n'est pas valide pour le mois de " + tabMois[mois].toLowerCase() + ".\n";
	        } else {
	            etat[0] = true;
	        }
	    } else {
	        message += "Impossible de valider le jour puisque votre mois est invalide.\n";
	    }

// Boucle If pour valider l'année.
	    int anneeActuelle = dateActuelle.getYear();
	    if (an < anneeActuelle) {
	        etat[2] = false;
	        message += "Année " + an + " ne peut pas être inférieure à l'année actuelle, soit " + anneeActuelle + ".\n";
	    } else {
	        etat[2] = true;
	    }

	    return message;
	}

//Méthode pour valider le format de l'affichage de la date.	
	public static boolean validerFormatDate(String dateStr) {
	    try {
	        String[] parts = dateStr.split("/");
	        if (parts.length != 3) {
	            System.out.println("Invalid date format: " + dateStr);
	            return false;
	        }

	        int jour = Integer.parseInt(parts[0]);
	        int mois = Integer.parseInt(parts[1]);
	        int an = Integer.parseInt(parts[2]);

	        boolean[] etat = new boolean[3];
	        String message = validerDate(jour, mois, an, etat);

	        System.out.println("Date validation message: " + message);
	        return message.isEmpty() && etat[0] && etat[1] && etat[2];
	    } catch (NumberFormatException e) {
	        System.out.println("Number format exception for date: " + dateStr);
	        return false;
	    }
	}

//Méthode pour valider la date lors d'une réservation d'un vol.	
     public static boolean validerDateReservation(Date dateReservation) {
		boolean etatDate = true;
		if (dateReservation.getMois() < dateActuelle.getMonthValue()) {
			etatDate = false;
		} else if (dateReservation.getJour() < dateActuelle.getDayOfMonth()) {
			etatDate = false;
		}
		return etatDate;
	}

 //Constructeurs Set pour faire afficher la date.    
	public void setJour(int jour) {
		int nbJours = determinerNbJoursMois(this.mois, this.an);
		if (jour > nbJours || jour < 1) {
			System.out.println("Jour invalide pour le mois de " + tabMois[this.mois].toLowerCase());
		} else {
			this.jour = jour;
		}
	}

	public void setMois(int mois) {
		int nbJours;
		if (mois < 1 || mois > 12) {
			System.out.println("Mois " + mois + " n'est un mois valide [1-12]");
		} else {
			nbJours = determinerNbJoursMois(mois, this.an);
			if (this.jour > nbJours) {
				System.out.println("Mois " + tabMois[mois].toLowerCase()
						+ " n'est un mois valide pour le jour actuel du vol qu'est " + this.jour);
			} else {
				this.mois = mois;
			}
		}
	}

	public void setAn(int an) {
		int anneActuelle = dateActuelle.getYear();
		if (an < anneActuelle) {
			System.out.println("Année " + an + " ne peut pas étre inférieure é l'année actuelle, soit " + anneActuelle);
		} else {
			this.an = an;
		}
	}

//Méthode pour vérfier si l'année est bissextile.	
	public static boolean estBissextile(int an) {
		return (an % 4 == 0 && an % 100 != 0) || (an % 400 == 0);
	}

	public static int determinerNbJoursMois(int mois, int an) {
		int nbJours;
		int tabJrMois[] = { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
		if (mois == 2 && estBissextile(an))
			nbJours = 29;
		else
			nbJours = tabJrMois[mois];
		return nbJours;
	}	

//Méthode main pour valider une modification de date.	
	public static void main(String[] args) {
		boolean etat[] = { true, true, true };
		Date d1;
		String message = Date.validerDate(12, 4, 2024, etat);
		if (message.length() == 0) {
			System.out.println("Votre date est valide.");
			d1 = new Date(12, 4, 2024);
			System.out.println(d1);
			if (Date.validerDateReservation(d1)) {
				System.out.println("Votre date est valide comme date de vol");
			} else {
				System.out.println("Votre date n'est pas valide comme date de vol");
			}
		} else {
			System.out.println(message);
		}
	}

}