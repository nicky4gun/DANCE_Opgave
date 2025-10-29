public class ElectricBoogieDancer extends Dancer {
    public ElectricBoogieDancer(String name, String style) {
        super(name, style);
    }

    public void popAndLock(){
        System.out.println("Popandlock");
    }

    @Override
    public void dance() {
        System.out.println("ElectricBoogieDancer dances like a robot");
    }

}
