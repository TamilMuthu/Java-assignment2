import java.util.*;
class movieticket{
public static void main(String[] args){
int baseprice = 200;
Scanner sc = new Scanner(System.in);
System.out.println("Enter your age:");
int age = sc.nextInt();
if(age < 5){
System.out.println("Free Ticket");
} else if(age >= 5 && age <= 12){
System.out.println("Ticket price:" + (baseprice - (baseprice / 100)*50));
} else if(age >= 13 && age <= 17){
System.out.println("Ticket price:" + (baseprice - (baseprice / 100)*25));
} else if(age >= 18 && age <= 59){
System.out.println("Ticket price:" + baseprice);
} else{
System.out.println("Ticket price:" + (baseprice - (baseprice / 100) * 40));
}


}

}