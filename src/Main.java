import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Dancer> dancers = new ArrayList<>();

        Dancer dancer1 = new Dancer("Jackson", "Disco");
        Dancer dancer2 = new Breakdancer("Juan", "Breakdancing");
        Dancer dancer3 = new ElectricBoogieDancer("Earth, wind & fire", "BoogieDancing");
        Dancer dancer4 = new Tictok("Chris", "Cringe");

        dancers.add(dancer1);
        dancers.add(dancer2);
        dancers.add(dancer3);
        dancers.add(dancer4);

        for (Dancer dancer : dancers) {
            dancer.dance();
            dancer.showInfo();
            dancer.introduce();


            if (dancer instanceof ElectricBoogieDancer) {
                ((ElectricBoogieDancer) dancer).popAndLock();
            }

            System.out.println(); // New Line
        }

        DanceBattle battle = new DanceBattle();
        Dancer winner = battle.danceBattleSimulation(dancer1, dancer2);

        System.out.println("--- Dance Battle ---");
        System.out.println("DanceBattle: " + dancer1.getName() + " vs "+ dancer2.getName());

        if (dancer1.getScore() > dancer2.getScore()) {
            System.out.println("Winner is " + dancer1.getName() + ": " + dancer1.getScore() + " points");
            System.out.println("2nd place is " + dancer2.getName() + ": " + dancer2.getScore() + " points");
        } else if (dancer2.getScore() > dancer1.getScore()) {
            System.out.println("Winner is " + dancer2.getName() + ": " + dancer2.getScore() + " points");
            System.out.println("2nd place is " + dancer1.getName() + ": " + dancer1.getScore() + " points");
        } else {
            System.out.println("Battle was a tie!");
        }
    } // main String
} // main class


// Hvorfor er det bedre at bruge underklasser end at skrive alt i én klasse?
// fordi det går hurtiger og ser bedre ud eller mere overskuligt

//Hvilke dansetyper kunne man ellers tilføje?
// ballet eller hiphop der er en del