public class Account {

    private String id;
    private String name;
    private int balance = 0;




    public Account(String id , String name){
        this.id = id;
        this.name=name;
    }
    public Account(String id , String name , int balance){
        this.id=id;
        this.name=name;
        this.balance=balance;

    }
    public String getId() {
        return id;
    }
    public  String getName(){
        return name;
    }
    public int getBalance(){
       return balance;
    }

    public int credit(int amount){

        return balance = getBalance()+amount;
    }
    public int debit(int amount){
        if(amount >  balance ){
            System.out.println(" You cant debit you have only "+balance+" to Debit");
        }
        else{
             balance = getBalance() - amount;
        }
        return balance;//20000 - 500
    }
    public int TransferTo(Account another , int amount){
        //
         another.balance= another.credit(amount);
         balance=debit(amount);
         return another.balance;

    }

    public String toString() {
        return " ID : "+getId()+"\n Name : "+ getName()+ "\n Balance : "+getBalance();
    }
    //public int credit(){
//re
//}


}



