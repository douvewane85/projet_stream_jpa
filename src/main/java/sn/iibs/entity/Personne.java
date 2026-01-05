package sn.iibs.entity;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class Personne {
    protected int id;
    protected String nom; 
    protected String tel;
    protected TypePersonne type;
   
}
