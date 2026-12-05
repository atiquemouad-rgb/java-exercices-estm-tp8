package Dao;

import entities.CompteBancaire;

import java.util.ArrayList;
import java.util.Optional;

public interface CompteRepository {
    void save(CompteBancaire c);
    Optional <CompteBancaire> findById(int id);
    ArrayList<CompteBancaire> findAll();
}
