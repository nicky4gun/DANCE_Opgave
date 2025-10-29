import java.util.Random;

public class DanceBattle extends Dancer {
    public DanceBattle(String name, String style){
        super(name, style);
    }

    public static Dancer danceBattleSimulation(Dancer dancer1, Dancer dancer2){
        System.out.println("DanceBattle " + dancer1.getName() + " vs "+ dancer2.getName());

        Random rand = new Random();
        int score1 = rand.nextInt(10) + 1;
        int score2 = rand.nextInt(10) + 1;

        dancer1.scoreDance(score1);
        dancer2.scoreDance(score2);

        if(score1 > score2) {
            System.out.println("DanceBattle " + dancer1.getName() + " winner  ");
            System.out.println(dancer1.getName() + ": " + score1 + " points");
            System.out.println(dancer2.getName() + ": " + score2 + " points");
            return dancer1;
        } else if (score1 < score2 ){
            System.out.println("DanceBattle " + dancer2.getName() + " winner with a score of " + score2);
            System.out.println(dancer2.getName() + ": " + score2 + " points");
            System.out.println(dancer1.getName() + ": " + score1 + " points");
            return dancer2;
        } else {
            System.out.println("Battle was a tie!, Score: " + score1);
            return null;
        }
    }

}
