package sn.iibs.repository;


import java.util.List;
import java.util.Map;

import sn.iibs.entity.Personne;
import sn.iibs.entity.TypePersonne;

public interface PersonneRepository {
     public int save( Personne personne);
     public List<Personne> findAll();
     public List<Personne> findByType(TypePersonne type);
     public Map<TypePersonne, Long> countByType();
}
