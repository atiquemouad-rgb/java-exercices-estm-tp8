package entities;

public enum TypeOperation {
    Depot('+'),Retrait('-'),Virement_Emis('-'),Virement_recu('+');
    private char signe;
    TypeOperation(char signe){
        this.signe=signe;
    }
    public char getSigne(){
        return signe;
    }
}
