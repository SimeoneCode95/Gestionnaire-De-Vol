/* Nom : Simeone Stellato et Alpha Louda Baldet
   Date  : 24 juin 2024
   Project : Gestionnaire de vols avec serveur SQL
 */

package edu.java.dao.models.modelVols;

import java.util.List;

public interface VolsDao {

    // Pour le CRUD - Create Read Update Delete
    
    // Create
    public Vols MdlF_Enregistrer(Vols vol);
    
    // Read
    public List<Vols> MdlF_GetAll();

    public Vols MdlF_GetById(int id);

    public Vols MdlF_GetByTitre(int numeroVol);
    
    public Vols MdlF_RechercherVol(int id);
    
    // Update
    public int MdlF_Modifier(Vols user);

    // Delete
    public int MdlF_Supprimer(int id);

}
