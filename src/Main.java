//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int winterCost = 1100;
        int springCost = 1200;
        int summerCost = 1300;
        int fallCost = 1400;
        int yearlyCost = 0;

        System.out.println("The cost of home maintenance in Winter is " + winterCost + " dollars.");
        System.out.println("The cost of home maintenance in Spring is " + springCost + " dollars.");
        System.out.println("The cost of home maintenance in Summer is " + summerCost + " dollars.");
        System.out.println("The cost of home maintenance in Fall is " + fallCost + " dollars.");

        yearlyCost = winterCost + springCost + summerCost + fallCost;
        System.out.println("Your total yearly maintenance cost is " + yearlyCost + " dollars.");
    }
}