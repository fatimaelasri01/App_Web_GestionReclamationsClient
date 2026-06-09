package com.tp.tp2_elasri_fatima_mql.dao;

import com.tp.tp2_elasri_fatima_mql.model.Utilisateur;

import java.sql.*;

public class UtilisateurDAO {
    private Connection con;
    public UtilisateurDAO(Connection con) {
        this.con = con;
    }

    public String authentificationUtilisateur(Utilisateur utilisateur){
        try {
            if (con == null){
                System.err.println("erreur connection a la BD");
                return null;
            } else {
                String email = utilisateur.getEmail();
                String motDePasse = utilisateur.getMotDePasse();
                String emailBD = "";
                String motDePasseBD = "";

                Statement stm = con.createStatement();

                ResultSet resultSet = stm.executeQuery("SELECT * FROM Utilisateur");
                while(resultSet.next()){
                    emailBD = resultSet.getString("email");
                    motDePasseBD = resultSet.getString("motDePasse");
                    if (email.equals(emailBD) && motDePasse.equals(motDePasseBD)){
                        return resultSet.getInt("idUtilisateur") + "," + resultSet.getString("nom")+ " " +resultSet.getString("prenom") + "," + resultSet.getString("Role");
                    }
                }
                return null;
            }
        }catch(SQLException se){
            System.err.println("erreur d'authentification " + se.getMessage());
            return null;
        }
    }

    public Utilisateur getUtilisateurParID(int idUtilisateur){
        try{
            if(con == null){
                System.err.println("erreur connection a la BD");
                return null;
            }else{
                PreparedStatement stm = con.prepareStatement("SELECT * FROM Utilisateur WHERE idUtilisateur = ?");
                stm.setInt(1, idUtilisateur);
                ResultSet resultSet = stm.executeQuery();
                if(resultSet.next()){
                    Utilisateur utilisateur = new Utilisateur(
                            resultSet.getInt("idUtilisateur"),
                            resultSet.getString("nom"),
                            resultSet.getString("prenom"),
                            resultSet.getString("email"),
                            resultSet.getString("motDePasse"),
                            resultSet.getString("role")
                    );
                    return utilisateur;
                }
                return null;
            }
        }catch(SQLException se){
            System.err.println("erreur lors de la recuperation de l utilisateur " + se.getMessage());
            return null;
        }
    }

    //statistique
    public Integer totalClient(){
        try{
            Statement stm = con.createStatement();
            ResultSet resultSet = stm.executeQuery("SELECT count(*) FROM utilisateur WHERE role='user'");
            if(resultSet.next())
                return resultSet.getInt(1);
            return 0;
        }catch(SQLException se){
            System.err.println("erreur lors de recuperation de total client");
            return null;
        }
    }
}
