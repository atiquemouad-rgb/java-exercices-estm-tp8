package Dao;

import Config.DbConnection;
import DBException.DbException;
import entities.CompteBancaire;

import javax.swing.text.html.Option;
import java.sql.*;
import java.util.ArrayList;
import java.util.Optional;


public class CompteDao implements CompteRepository {
    Connection connection = DbConnection.getconnection();
    public CompteDao(){
         connection = DbConnection.getconnection();

    }
    public void insert(CompteBancaire c){
        try {

            String sql = "insert into Compte(titulaire,solde) values(?,?)";
            PreparedStatement ps =connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
            ps.setString(1,c.getTitulaire());
            ps.setDouble(2,c.getSolde());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                c.setId(rs.getInt(1));
                System.out.println("insertion passe avec succes");
            }else{
                System.out.println("INSERTION ECHOUE");
            }
        }catch (Exception e ){
            throw new DbException("erreur dans l'insertion");
        }

    };
    public  void update(CompteBancaire c){
        try {
            String sql = "update Compte set titulaire = ? , solde = ?  where id = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, c.getTitulaire());
            ps.setDouble(2,c.getSolde());
            ps.setInt(3,c.getId());
            if(ps.executeUpdate()<0){
                System.out.println("MODIFICATION ECHOUE");
            }
        }catch (Exception e){
            throw new DbException("Erreur dans la modification");
        }

    }

    public void save(CompteBancaire c){
        if(c.getId()==null){
            insert(c);
        }else {
            update(c);
        }
    }

    public Optional<CompteBancaire> findById(int id){
        try{
            String sql = "select * from Compte where id = ?;";
            PreparedStatement ps =connection.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return Optional.of(new CompteBancaire(rs.getInt(1),rs.getString(2),rs.getDouble(3)));
            }
        }catch (Exception e){
            throw new DbException("Erreur dans la selection");
        }
        return Optional.empty();

    }

    public ArrayList<CompteBancaire> findAll(){
        ArrayList<CompteBancaire> c = new ArrayList<>();
         try{
            String sql = "select * from Compte";
            PreparedStatement ps =connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                c.add(new CompteBancaire(rs.getInt(1),rs.getString(2),rs.getDouble(3)));
            }
        }catch (Exception e){
            throw new DbException("Erreur dans la selection");
        }
        return c;
    }







}
