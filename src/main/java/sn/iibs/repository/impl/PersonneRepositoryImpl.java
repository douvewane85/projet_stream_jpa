package sn.iibs.repository.impl;



import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import sn.iibs.entity.Etudiant;
import sn.iibs.entity.Personne;
import sn.iibs.entity.Professeur;
import sn.iibs.entity.TypePersonne;
import sn.iibs.repository.PersonneRepository;

public class PersonneRepositoryImpl  implements PersonneRepository {

    private static int compteur = 0;
    List<Personne> personnes;

    private static PersonneRepositoryImpl instance=null;
    public static PersonneRepositoryImpl getInstance() {
        if (instance == null) {
            instance = new PersonneRepositoryImpl();
        }
        return instance;
    }
     
    private PersonneRepositoryImpl() {
        personnes =  new ArrayList<>();
        personnes.add(new Etudiant(++compteur, "Mamadou", "77000000", "MAT001"));
        personnes.add(new Professeur(++compteur, "Awa", "78000000", "Mathematiques"));
        personnes.add(new Etudiant(++compteur, "Khadija", "79000000", "MAT002"));
        personnes.add(new Professeur(++compteur, "Ibrahima", "76000000", "Physique"));
           
       
    }

    @Override
    public int save(Personne personne) {
        personne.setId(++compteur);
        personnes.add(personne);
        return personne.getId();
    }

    @Override
    public List<Personne> findAll() {
        return personnes;
    }

    @Override
    public List<Personne> findByType(TypePersonne type) {
       return personnes.stream()
        .filter(p -> p.getType() == type)
        .toList();
    }

    @Override
    public Map<TypePersonne, Long> countByType() {
        return personnes.stream()
             .collect(Collectors.groupingBy(Personne::getType, 
             Collectors.counting()));
            
    }

}
