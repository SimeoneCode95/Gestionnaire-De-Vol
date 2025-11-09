/* Nom : Simeone Stellato et Alpha Louda Baldet
   Date  : 24 juin 2024
   Project : Gestionnaire de vols avec serveur SQL
 */

package edu.java.dao.models.modelVols;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DaoVols implements VolsDao {
	//Instanciation des variables privée pour établir une connexion avec la base de données phpMyAdmin.
    private static Connection conn = null;
    private static DaoVols instanceDao = null;

    
    private static final String PILOTE = "com.mysql.jdbc.Driver";
    private static final String URL_BD = "jdbc:mysql://localhost:3306/bdvols";
    private static final String USAGER = "root";
    private static final String PASS = "root";

    private static final String SUPPRIMER = "DELETE FROM vols WHERE id=?";
    private static final String GET_ALL = "SELECT * FROM vols ORDER BY id";
    private static final String GET_BY_ID = "SELECT * FROM vols WHERE id=?";
    private static final String GET_BY_NUMEROVOL = "SELECT * FROM vols WHERE numeroVol=?";
    private static final String ENREGISTRER = "INSERT INTO vols VALUES(0,?, ?, ?, ?)";
    private static final String MODIFIER = "UPDATE vols SET numeroVol=?, destination=?, dateVol=?, nombrePlace=? WHERE id=?";
    private static final String RECHERCHER = "SELECT * FROM vols WHERE id=?"; 
    
    // Singleton de connexion à la BD
    // getConnexion() est devenu une zonne critique. 
    // Pour ne pas avoir deux processus légers (threads) qui
    // appellent au même temps getConnexion

    private DaoVols(){};
//Méthode public qui va synchroniser la classe DaoVols et VolsDao.
    public static synchronized DaoVols getVolsDao() {
        try {
            // Class.forName(PILOTE);
            if (instanceDao == null) {
                instanceDao = new DaoVols();
                conn = DriverManager.getConnection(URL_BD, USAGER, PASS);
            }
            return instanceDao;
        } catch (Exception e) {
            // e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    // Create
    public Vols MdlF_Enregistrer(Vols vol) {
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement(ENREGISTRER, Statement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, vol.getNumeroVol());
            stmt.setString(2, vol.getDestination());
            stmt.setString(3, vol.getDateVol());
            stmt.setInt(4, vol.getNombrePlace());

            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                vol.setId(rs.getInt(1));
            }
            return vol;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            MdlF_Fermer(stmt);
        }
    }

    // Read
    public List<Vols> MdlF_GetAll() {
        PreparedStatement stmt = null;
        List<Vols> listeVols = new ArrayList<>();

        try {
            stmt = conn.prepareStatement(GET_ALL);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Vols vol = new Vols(0, 0, null, null, 0,0);
                vol.setId(rs.getInt("Id"));
                vol.setNumeroVol(rs.getInt("Numero de vol"));
                vol.setDestination(rs.getString("Destination"));
                vol.setDateVol(rs.getString("Date de vol"));
                vol.setNombrePlace(rs.getInt("Nombre de place"));
                vol.setNumeroAvion(0);

                listeVols.add(vol);
            }
        } catch (SQLException e) {
            // e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            MdlF_Fermer(stmt);
        }

        return listeVols;
    }

    public Vols MdlF_GetById(int id) {
        PreparedStatement stmt = null;

        try {
            stmt = conn.prepareStatement(GET_BY_ID);
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Vols vol = new Vols(id, rs.getInt("Numero de vol"), rs.getString("Destination"), rs.getString("Date de vol"), rs.getInt("Nombre de place"), rs.getInt("Numero de l'avion"));
                vol.setId(rs.getInt("Id"));
                return vol;
            } else {
                return null;
            }
        } catch (SQLException e) {
            // e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            MdlF_Fermer(stmt);
        }
    }

    public Vols MdlF_GetByTitre(int numeroVol) {
        PreparedStatement stmt = null;

        try {
            stmt = conn.prepareStatement(GET_BY_NUMEROVOL);
            stmt.setInt(1, numeroVol);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Vols vol = new Vols(rs.getInt("Id"), numeroVol, rs.getString("Destination"), rs.getString("Date de vol"), rs.getInt("Nombre de place"),rs.getInt("Numero de l'avion"));
                return vol;
            } else {
                return null;
            }
        } catch (SQLException e) {
            // e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            MdlF_Fermer(stmt);
        }
    }

    // Update, faudrat avant appeler MdlF_GetById(idf) pour obtenir
    // les données du film à modifier via une interface et après envoyer 
    // ce film à MdlF_Modifier(film) pour faire la mise à  jour.
    public int MdlF_Modifier(Vols vol) {
        PreparedStatement stmt = null;

        try {
            stmt = conn.prepareStatement(MODIFIER);
            stmt.setInt(1, vol.getNumeroVol());
            stmt.setString(2, vol.getDestination());
            stmt.setString(3, vol.getDateVol());
            stmt.setInt(4, vol.getNombrePlace());
            stmt.setInt(5, vol.getId());

            return stmt.executeUpdate();
        } catch (SQLException e) {
            // e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            MdlF_Fermer(stmt);
        }
    }

    // Delete
    public int MdlF_Supprimer(int id) {
        PreparedStatement stmt = null;

        try {
            stmt = conn.prepareStatement(SUPPRIMER);
            stmt.setInt(1, id);

            return stmt.executeUpdate();
        } catch (SQLException e) {
            // e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            MdlF_Fermer(stmt);
        }
    }

    // Search (Rechercher)
    public Vols MdlF_RechercherVol(int id) {
        PreparedStatement stmt = null;

        try {
            stmt = conn.prepareStatement(RECHERCHER);
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Vols vol = new Vols(id, rs.getInt("Numero de vol"), rs.getString("Destination"), rs.getString("Date de vol"), rs.getInt("Nombre de place"), rs.getInt("Numero de l'avion"));
                vol.setId(rs.getInt("Id"));
                return vol;
            } else {
                return null;
            }
        } catch (SQLException e) {
            // e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            MdlF_Fermer(stmt);
        }
    }

    private static void MdlF_Fermer(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                // e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
    }

    private static void MdlF_Fermer(Statement stmt) {
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                // e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
    }
}
