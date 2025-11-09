/* Nom : Simeone Stellato et Alpha Louda Baldet
   Date  : 24 juin 2024
   Project : Gestionnaire de vols avec serveur SQL
 */

package edu.java.dao.controleurs.controleurVols;

import edu.java.dao.models.modelVols.DaoVols;
import edu.java.dao.models.modelVols.Vols;

public class ControleurVols {
	//Instanciations des variables privée pour le controlleur de vols.
    private static ControleurVols instance = null;
    private DaoVols daoVols;

    private ControleurVols() {
        daoVols = DaoVols.getVolsDao();
    }
   
    public static synchronized ControleurVols getControleurVols() {
        if (instance == null) {
            instance = new ControleurVols();
        }
        return instance;
    }
//Méthodes public pour les fonctions d'enregistrement, recherche, modification et suppression pour le controleur de vols. 
    public void CtrF_Enregistrer(Vols vol) {
        daoVols.MdlF_Enregistrer(vol);
    }

    public Vols CtrF_Rechercher(int id) {
        return daoVols.MdlF_RechercherVol(id);
    }

    public void CtrF_Modifier(Vols vol) {
        daoVols.MdlF_Modifier(vol);
    }

    public void CtrF_Supprimer(int idv) {
        daoVols.MdlF_Supprimer(idv);
    }
}
