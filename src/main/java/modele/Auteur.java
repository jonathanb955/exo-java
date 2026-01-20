package modele;

public class Auteur {
    private int idAuteur;
    private String nom;
    private String prenom;
    private String dateNaissance;
    private int refPays;

    public Auteur(int idAuteur, String nom, String prenom, String dateNaissance, int refPays) {
        this.idAuteur = idAuteur;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.refPays = refPays;
    }

    public Auteur(String nom, String prenom, String dateNaissance, int refPays) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.refPays = refPays;
    }


    public int getIdAuteur() {
        return idAuteur;
    }

    public void setIdAuteur(int idAuteur) {
        this.idAuteur = idAuteur;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(String dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public int getRefPays() {
        return refPays;
    }

    public void setRefPays(int refPays) {
        this.refPays = refPays;
    }




}
