package repository;

import domain.Atm;

import java.util.Map;

public class ATMRepo {
    Map<Integer, Atm> atmMap;

    public void setAtmMap(Map<Integer, Atm> atmMap) {

    }

    public Atm getAtm(String id) {
        if(atmMap.containsKey(id)) {
            return atmMap.get(id);
        }
        return  null;
    }
}
