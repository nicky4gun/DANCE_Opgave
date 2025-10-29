public class Dancer {

    private String name;
    private String style;
    private double score;

    public Dancer(String name, String style) {
        this.name = name;
        this.style = style;
    }

    public void dance() {
        System.out.println("DANCER is grooving");
    }

    public void showInfo() {
        System.out.println("Name: " + name);
        System.out.println("Style: " + style);
    }

    public final void introduce() {
        System.out.println("Introducing " + name + " loves to dance " + style);
    }

    public void scoreDance(double score) {
        this.score += score;
    }

    public String getName() {
        return name;
    }

    public double getScore(){
        return score;
    }
}


