/* Nom : Simeone Stellato et Alpha Louda Baldet
   Date  : 24 juin 2024
   Project : Gestionnaire de vols avec serveur SQL
 */

public class Avion {
	//Créations des variables pour les informations sur l'avion.
    static int numeroAvion = 0;
    String typeAvion;
    int nombrePlace;
//Constructeurs Get et Set.
    public static int getNumeroAvion() {
        return numeroAvion;
    }

    public void setNumeroAvion(int numeroAvion) {
        Avion.numeroAvion = numeroAvion;
    }

    public String getTypeAvion() {
        return typeAvion;
    }

    public void setTypeAvion(String typeAvion) {
        this.typeAvion = typeAvion;
    }

    public int getNombrePlace() {
        return nombrePlace;
    }

    public void setNombrePlace(int nombrePlace) {
        this.nombrePlace = nombrePlace;
    }
}

