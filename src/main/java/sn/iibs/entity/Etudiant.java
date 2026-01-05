package sn.iibs.entity;



import lombok.Data;
import lombok.EqualsAndHashCode;


@Data
@EqualsAndHashCode(callSuper = false)
public class Etudiant extends Personne {
    private String matricule;
    public Etudiant(int id, String nom, String tel, String matricule) {
        super(id, nom, tel, TypePersonne.ETUDIANT);
        this.matricule = matricule;
    }

    public Etudiant() {
    }

    
  


}
