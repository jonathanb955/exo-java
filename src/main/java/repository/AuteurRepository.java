package repository;

import database.Database;
import modele.Auteur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AuteurRepository {
    private  Connection connection;

    public AuteurRepository() {
        this.connection = Database.getConnexion();
    }
    public ArrayList<Auteur> getAllAuteur(){

        String sql= "SELECT * FROM Auteur";
        ArrayList<Auteur> listeAuteur = null;
        try {
            PreparedStatement requte = this.connection.prepareStatement(sql);
            ResultSet rs = requte.executeQuery();
            listeAuteur = new ArrayList<>();
            while (rs.next()) {
                listeAuteur.add(
                        new Auteur(rs.getInt(1),
                                rs.getString(2),
                                rs.getString(3),
                                rs.getString(4),
                                rs.getInt(5))
                );
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return listeAuteur;
    }

    public Auteur getAuteur (int idAuteur){
        String sql= "SELECT * FROM Auteur WHERE id_auteur = ?";
        ArrayList<Auteur> listeAuteur = null;
        try {
            PreparedStatement requte = this.connection.prepareStatement(sql);
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public boolean addAuteur (Auteur auteur){
        return false;
    }

    public boolean modifAuteur (Auteur auteur){
        return false;
    }

    public boolean suppAuteur (Auteur auteur){
        return false;
    }

}
