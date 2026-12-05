package Dao;

import entities.CompteBancaire;
import entities.Operation;

import java.util.ArrayList;

public interface OperationRepository {

    void save(Operation o);
    ArrayList <Operation> findByCompte (int id);
}
