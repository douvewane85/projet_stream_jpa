package sn.iibs;

import sn.iibs.factory.RepositoryFactory;
import sn.iibs.repository.PersonneRepository;

public class Main {
    public static void main(String[] args) {
      PersonneRepository personneRepository=  RepositoryFactory.create();
         personneRepository.findAll()
         .forEach(p-> System.out.println(p));

         personneRepository.countByType().forEach((type, count) -> System.out.println(type + ": " + count));
    }
}