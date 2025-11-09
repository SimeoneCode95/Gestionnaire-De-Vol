/* Nom : Simeone Stellato et Alpha Louda Baldet
   Date  : 24 juin 2024
   Project : Gestionnaire de vols avec serveur SQL
 */

package edu.java.dao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import edu.java.dao.models.modelVols.Vols;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.Date;
import java.sql.ResultSet;

public class ApplicationVols extends JFrame {
	//Instanciations des variables pour les champs de textes, les boutons ainsi que l'ArrayList.
    private JTextField champId, champNumeroVol, champDestination, champDateVol, champNombrePlace, champNombrePlacesAReserver, champNumeroAvion;
    private JButton boutonAjouter, boutonRetirer, boutonRechercher, boutonModifierDate, boutonReserver, boutonSave;
    private JTextArea zoneAffichage;
    private JTable tableVols;
    private DefaultTableModel modeleTable;
    private ArrayList<Vols> listeVols;

    public ApplicationVols() {
        // Initialisation des de l'interface graphique
        setTitle("Gestion des vols");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Programmation des boutons et des champs de texte ainsi que de la liste des vols.
        champId = new JTextField();
        champNumeroVol = new JTextField();
        champDestination = new JTextField();
        champDateVol = new JTextField();
        champNombrePlace = new JTextField();
        champNombrePlacesAReserver = new JTextField(); 
        champNumeroAvion = new JTextField();
        boutonAjouter = new JButton("Ajouter");
        boutonAjouter.setBackground(Color.CYAN);
        boutonRetirer = new JButton("Retirer");
        boutonRetirer.setBackground(Color.ORANGE);
        boutonRechercher = new JButton("Rechercher");
        boutonRechercher.setBackground(Color.LIGHT_GRAY);
        boutonModifierDate = new JButton("Modifier Date");
        boutonModifierDate.setBackground(Color.MAGENTA);
        boutonReserver = new JButton("Réserver Place");
        boutonReserver.setBackground(Color.YELLOW);
        boutonSave = new JButton("Sauvegarder");
        boutonSave.setBackground(Color.PINK);
        zoneAffichage = new JTextArea();
        zoneAffichage.setBackground(Color.GREEN);
        tableVols = new JTable();
        modeleTable = new DefaultTableModel(new String[]{"ID", "Numéro Vol", "Destination", "Date", "Place disponible"}, 0);
        tableVols.setModel(modeleTable);
        listeVols = new ArrayList<>();

        //Insertion des boutons et champs de texte dans l'interface graphique.
        JPanel inputPanel = new JPanel(new GridLayout(10, 2)); 
        inputPanel.add(new JLabel("ID Vol :"));
        inputPanel.add(champId);
        inputPanel.add(new JLabel("Numéro Vol :"));
        inputPanel.add(champNumeroVol);
        inputPanel.add(new JLabel("Destination :"));
        inputPanel.add(champDestination);
        inputPanel.add(new JLabel("Date Vol :"));
        inputPanel.add(champDateVol);
        inputPanel.add(new JLabel("Nombre de Places :"));
        inputPanel.add(champNombrePlace);
        inputPanel.add(new JLabel("Nombre de Places à Réserver :")); 
        inputPanel.add(champNombrePlacesAReserver);
        inputPanel.add(new JLabel("Numéro de l'avion :"));
        inputPanel.add(champNumeroAvion);
        inputPanel.add(boutonAjouter);
        inputPanel.add(boutonRetirer);
        inputPanel.add(boutonRechercher);
        inputPanel.add(boutonModifierDate);
        inputPanel.add(boutonReserver);
        inputPanel.add(boutonSave);
       

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(tableVols), BorderLayout.CENTER);
        add(new JScrollPane(zoneAffichage), BorderLayout.SOUTH);

        //Section des ActionListener pour les boutons d'ajout, retrait, rechercher, modification de date, réservation et sauvegarde.
        boutonAjouter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ajouterVol();
            }
        });

        boutonRetirer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                retirerVol();
            }
        });

        boutonRechercher.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                rechercherVol();
            }
        });

        boutonModifierDate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modifierDateVol();
            }
        });

        boutonReserver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                reserverPlace();
            }
        });
        
        boutonSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveVolsToDatabase();
            }
        });
    }
//Méthode privée pour ajouter des vols à l'ArrayList des vols.
    private void ajouterVol() {
        try {
            int id = Integer.parseInt(champId.getText());
            int numeroVol = Integer.parseInt(champNumeroVol.getText());
            String destination = champDestination.getText();
            String dateVol = champDateVol.getText();
            int nombrePlace = Integer.parseInt(champNombrePlace.getText());
            int numeroAvion = Integer.parseInt(champNumeroAvion.getText()); // Read the new field

            Vols vol = new Vols(id, numeroVol, destination, dateVol, nombrePlace, numeroAvion); // Pass the new field to the constructor
            listeVols.add(vol);
            modeleTable.addRow(new Object[]{id, numeroVol, destination, dateVol, nombrePlace, numeroAvion});
            zoneAffichage.setText("Vol ajouté avec succès.");
        } catch (NumberFormatException e) {
            zoneAffichage.setText("Erreur de format des données.");
        }
    }
//Méthode privée pour retirer des vols de l'ArrayList des vols.
    private void retirerVol() {
        try {
            int id = Integer.parseInt(champId.getText());
            int rowIndex = getRowIndexById(id);

            if (rowIndex != -1) {
                Vols vol = listeVols.get(rowIndex);
                if (deleteVolFromDatabase(vol.getId())) {
                    listeVols.remove(rowIndex);
                    modeleTable.removeRow(rowIndex);
                    zoneAffichage.setText("Vol retiré avec succès.");
                } else {
                    zoneAffichage.setText("Erreur lors de la suppression du vol de la base de données.");
                }
            } else {
                zoneAffichage.setText("Vol non trouvé !");
            }
        } catch (NumberFormatException e) {
            zoneAffichage.setText("Erreur de format des données.");
        }
    }
  //Méthode privée pour retirer des vols de la base de données phpMyAdmin
    private boolean deleteVolFromDatabase(int id) {
        String url = "jdbc:mysql://localhost:3306/bdvols";
        String user = "root";
        String password = "root";
        String query = "DELETE FROM vols WHERE ID = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);
            int affectedRows = pstmt.executeUpdate();

            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
  //Méthode privée pour rechercher des vols dans l'ArrayList des vols.
    private void rechercherVol() {
        try {
            int id = Integer.parseInt(champId.getText());
            Vols vol = findVolById(id);

            if (vol != null) {
                zoneAffichage.setText("Vol trouvé: " + vol);
            } else {
                vol = findVolInDatabase(id);
                if (vol != null) {
                    zoneAffichage.setText("Vol trouvé dans la base de données: " + vol);
                } else {
                    zoneAffichage.setText("Vol non trouvé !");
                }
            }
        } catch (NumberFormatException e) {
            zoneAffichage.setText("Erreur de format des données.");
        }
    }
  //Méthode privée pour rechercher des vols dans l'ArrayList des vols à travers leurs ID.
    private Vols findVolById(int id) {
        for (Vols vol : listeVols) {
            if (vol.getId() == id) {
                return vol;
            }
        }
        return null;
    }
  //Méthode privée pour rechercher des vols dans la base de données phpMyAdmin.
    private Vols findVolInDatabase(int id) {
        String url = "jdbc:mysql://localhost:3306/bdvols";
        String user = "root";
        String password = "root";
        String query = "SELECT * FROM vols WHERE ID = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                int numeroVol = rs.getInt("Numero de vol");
                String destination = rs.getString("Destination");
                String dateVol = rs.getDate("Date de vol").toString();
                int nombrePlace = rs.getInt("Nombre de place");
                int numeroAvion = rs.getInt("Numero de l'avion");
                return new Vols(id, numeroVol, destination, dateVol, nombrePlace, numeroAvion);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
  //Méthode privée pour modifier la date des vols dans l'ArrayList des vols.
    private void modifierDateVol() {
        try {
            int id = Integer.parseInt(champId.getText());
            String newDateVol = champDateVol.getText();
            int rowIndex = getRowIndexById(id);

            if (rowIndex != -1) {
                Vols vol = listeVols.get(rowIndex);
                vol.setDateVol(newDateVol);
                modeleTable.setValueAt(newDateVol, rowIndex, 3);
                if (updateDateVolInDatabase(vol)) {
                    zoneAffichage.setText("Date du vol modifiée avec succès.");
                } else {
                    zoneAffichage.setText("Erreur lors de la mise à jour de la date du vol dans la base de données.");
                }
            } else {
                zoneAffichage.setText("Vol non trouvé !");
            }
        } catch (NumberFormatException e) {
            zoneAffichage.setText("Erreur de format des données.");
        }
    }
  //Méthode privée pour mettre à jour les vols dans la base de données phpMyAdmin.
    private boolean updateDateVolInDatabase(Vols vol) {
        String url = "jdbc:mysql://localhost:3306/bdvols";
        String user = "root";
        String password = "root";
        String query = "UPDATE vols SET `Date de vol` = ? WHERE ID = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setDate(1, Date.valueOf(vol.getDateVol()));
            pstmt.setInt(2, vol.getId());
            int affectedRows = pstmt.executeUpdate();

            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
  //Méthode privée pour réserver une ou plusieurs places dans un vols dans l'ArrayList des vols.
    private void reserverPlace() {
        try {
            int id = Integer.parseInt(champId.getText());
            int rowIndex = getRowIndexById(id);

            if (rowIndex != -1) {
                Vols vol = listeVols.get(rowIndex);
                int nombrePlacesAReserver = Integer.parseInt(champNombrePlacesAReserver.getText());
                int nombrePlacesDispo = vol.getNombrePlace();
                
                if (nombrePlacesDispo >= nombrePlacesAReserver) {
                    vol.setNombrePlace(nombrePlacesDispo - nombrePlacesAReserver);
                    modeleTable.setValueAt(vol.getNombrePlace(), rowIndex, 4);
                    if (updateNombrePlacesInDatabase(vol)) {
                        zoneAffichage.setText("Réservation effectuée avec succès.");
                    } else {
                        zoneAffichage.setText("Erreur lors de la mise à jour des places disponibles dans la base de données.");
                    }
                } else {
                    zoneAffichage.setText("Nombre de places disponibles insuffisant.");
                }
            } else {
                zoneAffichage.setText("Vol non trouvé !");
            }
        } catch (NumberFormatException e) {
            zoneAffichage.setText("Erreur de format des données.");
        }
    }
  //Méthode privée pour réserver une ou plusieurs places dans un vols dans la base de données phpMyAdmin.
    private boolean updateNombrePlacesInDatabase(Vols vol) {
        String url = "jdbc:mysql://localhost:3306/bdvols";
        String user = "root";
        String password = "root";
        String query = "UPDATE vols SET `Nombre de place` = ? WHERE ID = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, vol.getNombrePlace());
            pstmt.setInt(2, vol.getId());
            int affectedRows = pstmt.executeUpdate();

            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
  //Méthode privée pour sauvegarder les vols dans la base de données phpMyAdmin.
    private void saveVolsToDatabase() {
        String url = "jdbc:mysql://localhost:3306/bdvols";
        String user = "root";
        String password = "root";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            for (Vols vol : listeVols) {
                String query = "INSERT INTO vols (ID, `Numero de vol`, `Destination`, `Date de vol`, `Nombre de place`, `Numero de l'avion`) VALUES (?, ?, ?, ?, ?, ?) " +
                               "ON DUPLICATE KEY UPDATE `Numero de vol` = VALUES(`Numero de vol`), `Destination` = VALUES(`Destination`), " +
                               "`Date de vol` = VALUES(`Date de vol`), `Nombre de place` = VALUES(`Nombre de place`), `Numero de l'avion` = VALUES(`Numero de l'avion`)";

                try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                    pstmt.setInt(1, vol.getId());
                    pstmt.setInt(2, vol.getNumeroVol());
                    pstmt.setString(3, vol.getDestination());
                    pstmt.setDate(4, Date.valueOf(vol.getDateVol()));
                    pstmt.setInt(5, vol.getNombrePlace());
                    pstmt.setInt(6, vol.getNumeroAvion()); 
                    pstmt.executeUpdate();
                }
            }
            zoneAffichage.setText("Les vols ont été sauvegardés avec succès dans la base de données.");
        } catch (SQLException e) {
            e.printStackTrace();
            zoneAffichage.setText("Erreur lors de la sauvegarde des vols dans la base de données.");
        }
    }
  //Méthode privée pour aller chercher les vols par leurs ID pour les placer dans la liste.
    private int getRowIndexById(int id) {
        for (int i = 0; i < listeVols.size(); i++) {
            if (listeVols.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }
  //Méthode main qui va initialiser l'interface graphique.
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ApplicationVols().setVisible(true);
            }
        });
    }
}
