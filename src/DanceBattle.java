import java.util.Random;

public class DanceBattle {
    public Dancer danceBattleSimulation(Dancer dancer1, Dancer dancer2){
        Random rand = new Random();
        int score1 = rand.nextInt(10) + 1;
        int score2 = rand.nextInt(10) + 1;

        dancer1.scoreDance(score1);
        dancer2.scoreDance(score2);

        if(score1 > score2) {
            return dancer1;
        } else if (score1 < score2 ){
            return dancer2;
        } else {
            return null; // Tie
        }
    }

}
