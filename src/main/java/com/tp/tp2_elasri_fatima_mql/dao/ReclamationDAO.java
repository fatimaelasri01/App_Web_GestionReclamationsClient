package com.tp.tp2_elasri_fatima_mql.dao;

import com.tp.tp2_elasri_fatima_mql.model.Reclamation;
import com.tp.tp2_elasri_fatima_mql.model.Utilisateur;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReclamationDAO {
    private Connection con;

    public ReclamationDAO(Connection con) {
        this.con = con;
    }

    //requetes CRUD
    public boolean ajouterReclamation(Reclamation reclamation){
        try{
            PreparedStatement stm = con.prepareStatement("INSERT INTO Reclamation (objet, description, dateCreation, statut, reponse, idUtilisateur) VALUES(?, ?, ?, ?, ?, ?)");
            stm.setString(1, reclamation.getObjet());
            stm.setString(2, reclamation.getDescription());
            stm.setDate(3, new Date(System.currentTimeMillis()));
            stm.setString(4, "En Attente");
            stm.setNull(5, Types.VARCHAR);
            stm.setInt(6, reclamation.getUtilisateur().getIdUtilisateur());

            int i = stm.executeUpdate();
            if( i== 1)
                return true;
            return false;
        }catch(SQLException se){
            System.err.println("erreur lors d ajout de reclamation a la BD");
            return false;
        }
    }

    public boolean modifierReclamation(Reclamation reclamation){
        try{
            PreparedStatement stm = con.prepareStatement("UPDATE Reclamation SET objet=?, description=? WHERE idReclamation=?");
            stm.setString(1, reclamation.getObjet());
            stm.setString(2, reclamation.getDescription());
            stm.setInt(3, reclamation.getIdReclamation());

            int i = stm.executeUpdate();
            if(i == 1)
                return true;
            return false;
        }catch(SQLException se){
            System.err.println("erreur lors d modification de reclamation a la BD");
            return false;
        }
    }

    public boolean supprimerReclamation(int idReclamation){
        try{
            PreparedStatement stm = con.prepareStatement("DELETE FROM Reclamation WHERE idReclamation=?");
            stm.setInt(1, idReclamation);

            int i = stm.executeUpdate();
            if(i == 1)
                return true;
            return false;
        }catch(SQLException se){
            System.err.println("erreur lors d supp de reclamation a la BD");
            return false;
        }
    }

    public Reclamation getReclamationParID(int idReclamation){
        try{
            PreparedStatement stm = con.prepareStatement("SELECT * FROM Reclamation WHERE idReclamation=?");
            stm.setInt(1, idReclamation);
            ResultSet resultSet = stm.executeQuery();
            if(resultSet.next()){
                Reclamation reclamation = new Reclamation(
                        resultSet.getInt("idReclamation"),
                        resultSet.getString("objet"),
                        resultSet.getString("description"),
                        resultSet.getDate("dateCreation"),
                        resultSet.getString("statut"),
                        resultSet.getString("reponse"),
                        new UtilisateurDAO(con).getUtilisateurParID(resultSet.getInt("idUtilisateur"))
                );
                System.out.println("reclamation");
                return reclamation;
            }
            return null;
        }catch(SQLException se){
            System.err.println("erreur lors de la recherche de reclamation par son id");
            return null;
        }
    }

    public List<Reclamation> getReclamationParClient(int idUtilisateur){
        try{
            PreparedStatement stm = con.prepareStatement("SELECT * FROM Reclamation WHERE idUtilisateur=?");
            stm.setInt(1, idUtilisateur);
            ResultSet resultSet = stm.executeQuery();
            return getReclamationList(resultSet);
        }catch(SQLException se){
            System.err.println("erreur lors de la recherche de reclamation par client");
            return null;
        }
    }

    // admin
    public List<Reclamation> getReclamations(){
        try{
            PreparedStatement stm = con.prepareStatement("SELECT * FROM Reclamation");
            ResultSet resultSet = stm.executeQuery();

            return getReclamationList(resultSet);
        }catch(SQLException se){
            System.err.println("erreur lors de get toutes reclamations");
            return null;
        }
    }

    public boolean modifierStatutReclamation(int idReclamation, String statut){
        try{
            PreparedStatement stm = con.prepareStatement("UPDATE Reclamation SET statut=? WHERE idReclamation=?");
            stm.setString(1, statut);
            stm.setInt(2, idReclamation);

            int i = stm.executeUpdate();
            if(i == 1)
                return true;
            return false;
        }catch(SQLException se){
            System.err.println("erreur lors de modifier Statut Reclamation");
            return false;
        }
    }

    public boolean enregistrerReponse(int idReclamation, String reponse){
        try{
            PreparedStatement stm = con.prepareStatement("UPDATE Reclamation SET reponse=? WHERE idReclamation=?");
            stm.setString(1, reponse);
            stm.setInt(2, idReclamation);

            int i = stm.executeUpdate();
            if(i == 1)
                return true;
            return false;
        }catch(SQLException se){
            System.err.println("erreur lors d enregistrer Reponse");
            return false;
        }
    }

    // statistique
    public Integer totalReclamations(){
        try{
            Statement stm = con.createStatement();
            ResultSet resultSet = stm.executeQuery("SELECT count(*) FROM Reclamation");
            if(resultSet.next())
                return resultSet.getInt(1);
            return 0;
        }catch(SQLException se){
            System.err.println("erreur lors de recuperation de total reclamations !");
            return null;
        }
    }

    public Integer nombreReclamationsParStatut(String statut){
        try{
            PreparedStatement stm = con.prepareStatement("SELECT count(*) FROM Reclamation WHERE statut=?");
            stm.setString(1, statut);
            ResultSet resultSet = stm.executeQuery();
            if(resultSet.next())
                return resultSet.getInt(1);
            return 0;
        }catch(SQLException se){
            System.err.println("erreur lors de recuperation de total reclamations par statut");
            return null;
        }
    }

    private List<Reclamation> getReclamationList(ResultSet resultSet) throws SQLException{
        List<Reclamation> reclamations = new ArrayList<>();
        while(resultSet.next()){
            int idUtilisateur = resultSet.getInt("idUtilisateur");
            Utilisateur utilisateur = new UtilisateurDAO(con).getUtilisateurParID(idUtilisateur);
            if(utilisateur != null){
                reclamations.add(new Reclamation(
                                resultSet.getInt("idReclamation"),
                                resultSet.getString("objet"),
                                resultSet.getString("description"),
                                resultSet.getDate("dateCreation"),
                                resultSet.getString("statut"),
                                resultSet.getString("reponse"),
                                utilisateur
                        )
                );
            }
        }
        return reclamations;
    }
}
