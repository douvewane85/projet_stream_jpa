package sn.iibs.factory;

import sn.iibs.repository.PersonneRepository;
import sn.iibs.repository.impl.PersonneRepositoryImpl;

public class RepositoryFactory {

     private RepositoryFactory() {
        
    } 
public static PersonneRepository  create(){
    return PersonneRepositoryImpl.getInstance();
}


}
