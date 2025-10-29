
public class Main {
    public static void main(String[] args) {
        Dancer[] team = new Dancer[5];

        team[0] = new Dancer("Jackson", "Disco");
        team[1] = new Breakdancer("Juan", "Breakdancing");
        team[2] = new ElectricBoogieDancer("Earth, wind & fire", "BoogieDancing");
        team[3] = new Tictok("Chris", "Cringe");
        team[4] = new hiphop("john", "Hiphopper");

        for (Dancer dancer : team) {
            dancer.dance();
            dancer.showInfo();
            dancer.introduce();


            if (dancer instanceof ElectricBoogieDancer) {
                ((ElectricBoogieDancer) dancer).popAndLock();
            }

            System.out.println(); // New Line
        }

        DanceBattle.danceBattleSimulation(team[0], team[1]);
    } // main String
} // main class


// Hvorfor er det bedre at bruge underklasser end at skrive alt i én klasse?
// fordi det går hurtiger og ser bedre ud eller mere overskuligt

//Hvilke dansetyper kunne man ellers tilføje?
// ballet eller hiphop der er en del