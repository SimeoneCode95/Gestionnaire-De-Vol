/* Nom : Simeone Stellato et Alpha Louda Baldet
   Date  : 24 juin 2024
   Project : Gestionnaire de vols avec serveur SQL
 */

package edu.java.dao.controleurs.controleurVols;
import java.util.List;

import edu.java.dao.models.modelVols.Vols;

public interface ActionsVols {
    // Pour le CRUD - Create Read Update Delete

    // Create
    public Vols CtrF_Enregistrer(Vols vol);
    
    // // Read
    public List<Vols> CtrF_GetAllVols();

    public Vols CtrF_GetFilmById(int id);

    public Vols CtrF_GetFilmByTitre(int numeroVol);

    // // Update
    public int CtrF_Modifier(Vols user);

    // // Delete
    public int CtrF_Enlever(int id); 
}
