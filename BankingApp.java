import java. util. Scanner;
public class bankingapp {
public static void main(strings] args){
double balance = 100000.00;
String name:
Scanner scanner = new Scanner (System.in);
System. out printin("Enter your name to start banking");
name = scanner. nextLine);
system.out.printIn(name + "welcome to NIIT bank");
System. out. printin(name + "Current balance : $" + balance);
System. out • printIn("Enter amount to deposit");
double deposit = scanner. nextDouble();
balance+= deposit;
System. out.print1n("deposit successful");
System. out. print1n(name + "\new balance : $" + balance);
System. out.printIn('------•----------
");
scanner, close();
}
}