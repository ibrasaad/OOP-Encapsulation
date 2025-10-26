//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Account account1 = new Account("1","Ibrahim",20000);
        Account account2 = new Account("2","Fawaz",15000);
        Account account3 = new Account("3","Sultan",10000);

        Employee employee1 = new Employee("4","Abdullah",22000);
        Employee employee2 = new Employee("5","Fahad",16000);
        Employee employee3 = new Employee("6", "Moath",9000);



        System.out.println(account1.toString());
        account1.credit(500);
        System.out.println(" ------------------- Credit Transaction -----------------------  ");

        System.out.println(account1.toString());

        account1.debit(500);
        System.out.println(" ------------------- Debit Transaction -----------------------  ");
        System.out.println(account1.toString());
        System.out.println("--------------------");




        System.out.println(account2.toString());
        account2.credit(1700);
        System.out.println(" ------------------- Credit Transaction -----------------------  ");



        System.out.println(account2.toString());
        account2.debit(16800); //16800
        System.out.println(" ------------------- Debit Transaction -----------------------  ");
        System.out.println(account2.toString());
        System.out.println("--------------------");

        System.out.println(account3.toString());
        account3.credit(50000);
        System.out.println(" ------------------- Credit Transaction -----------------------  ");

        System.out.println(account3.toString());

        account3.debit(12781);
        System.out.println(" ------------------- Debit Transaction -----------------------  ");
        System.out.println(account3.toString());
        System.out.println("--------------------");


        account3.TransferTo(account1,500);
        System.out.println(" ------------------- Transfer Transaction -----------------------  ");

        System.out.println(account3.toString());
        System.out.println("--------------------");

        System.out.println(account1.toString());

        System.out.println("-------------------------------------------------------------------------");
        System.out.println("---------------------------------- Class Employee -----------------------");
        System.out.println(employee1.toString() +"\n "+"Salary After Raised 10% :  \n "+employee1.raisedSalary(10));
        System.out.println("--------------------");
        System.out.println(employee2.toString() +"\n "+"Salary After Raised 20% :  \n "+employee2.raisedSalary(20));
        System.out.println("--------------------");
        System.out.println(employee3.toString() +"\n "+"Salary After Raised 80% :  \n "+employee3.raisedSalary(80));









    }
}