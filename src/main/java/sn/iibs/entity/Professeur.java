package sn.iibs.entity;


import lombok.Data;
import lombok.EqualsAndHashCode;


@Data
@EqualsAndHashCode(callSuper = false)
public class Professeur extends Personne {
    private String specialite;

    public Professeur(int id, String nom, String tel, String specialite) {
        super(id, nom, tel, TypePersonne.PROFESSEUR);
        this.specialite = specialite;
    }

    public Professeur() {
    }
    
}
    