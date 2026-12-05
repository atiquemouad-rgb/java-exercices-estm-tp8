package entities;

import java.awt.font.OpenType;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Operation {

    protected Integer id;
    protected int completId;
    protected TypeOperation type;
    protected double montant;
    protected LocalDateTime date;


    public Operation(int completId ,TypeOperation type,double montant){
        this.id= null;
        this.completId=completId ;
        this.type =type;
        this.montant= montant;
        this.date=LocalDateTime.now();
    }

    public Operation(Integer id ,TypeOperation type, double montant,LocalDateTime date, int completId){
        this.id= id;
        this.completId=completId ;
        this.type =type;
        this.montant= montant;
        this.date=date;
    }


    public void setId(Integer id) {
        this.id = id;
    }

    public int getCompletId() {
        return completId;
    }

    public Integer getId() {
        return id;
    }

    public TypeOperation getType() {
        return type;
    }

    public void setType(TypeOperation type) {
        this.type = type;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String toString(){
        return date +" | "+ type +" | " +type.getSigne()+""+montant +" DH";
    }
}
