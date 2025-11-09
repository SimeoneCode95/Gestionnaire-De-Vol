/* Nom : Simeone Stellato et Alpha Louda Baldet
   Date  : 24 juin 2024
   Project : Gestionnaire de vols avec serveur SQL
 */

package edu.java.dao.models.modelVols;

public class Vols {
	//Création des variables privées pour les informations de vols.
    private int id;
    private int numeroVol;
    private String destination;
    private String dateVol;
    private int nombrePlace;
    private int numeroAvion = 0;

    public Vols(int id, int numeroVol, String destination, String dateVol, int nombrePlace, int numeroAvion) {
        this.id = id;
        this.numeroVol = numeroVol;
        this.destination = destination;
        this.dateVol = dateVol;
        this.nombrePlace = nombrePlace;
        this.numeroAvion = numeroAvion;
    }
//Constructeurs Get et Set.
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumeroVol() {
        return numeroVol;
    }

    public void setNumeroVol(int numeroVol) {
        this.numeroVol = numeroVol;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDateVol() {
        return dateVol;
    }

    public void setDateVol(String dateVol) {
        this.dateVol = dateVol;
    }

    public int getNombrePlace() {
        return nombrePlace;
    }

    public void setNombrePlace(int nombrePlace) {
        this.nombrePlace = nombrePlace;
    }
    
    public int getNumeroAvion() {
		return numeroAvion;
	}

    public void setNumeroAvion(int numeroAvion) {
    	this.numeroAvion = numeroAvion;
    }
    //Méthode toString pour placer l'information sur la liste des vols.
    @Override
    public String toString() {
        return "Vols{" +
                "id=" + id +
                ", numeroVol=" + numeroVol +
                ", destination='" + destination + '\'' +
                ", dateVol='" + dateVol + '\'' +
                ", nombrePlace=" + nombrePlace +
                '}';
    }

	
}
