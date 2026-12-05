package Dao;

import Config.DbConnection;
import DBException.DbException;
import entities.CompteBancaire;
import entities.Operation;
import entities.TypeOperation;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class OperationDao implements OperationRepository{
    private  Connection connection;
    public OperationDao(){
         connection = DbConnection.getconnection();
    }

    @Override
    public void save(Operation o) {

        try{
            if(o.getId()==null){
                String sql  = "insert into Operation(type,montant,date,compteId) values (?,?,?,?);";
                PreparedStatement ps =connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1,o.getType().name());
                ps.setDouble(2,o.getMontant());
                ps.setTimestamp(3, Timestamp.valueOf(o.getDate()));
                ps.setInt(4,o.getCompletId());

                ps.executeUpdate();
                ResultSet rs = ps.getGeneratedKeys();
                if(rs.next()){
                    o.setId(rs.getInt(1));
                }
            }
        }catch (Exception e){
            throw new DbException("Erreur dans l'insertion");
        }

    }

    @Override
    public ArrayList<Operation> findByCompte(int id) {
        ArrayList<Operation> list = new ArrayList<>();
        try {
            String sql = "select * from Operation where compteId = ?;";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Operation op = new Operation(rs.getInt(1), TypeOperation.valueOf(rs.getString(2)),rs.getDouble(3), rs.getTimestamp(4).toLocalDateTime(),rs.getInt(5));
                list.add(op);
            }
        }catch (Exception e){
            throw new DbException("Erreur dans la selection "+e.getMessage());
        }
        return list;
    }
}
