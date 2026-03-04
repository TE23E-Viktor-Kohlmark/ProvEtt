public class Magiker extends Fiende {
private int mana; 
    public Magiker(String namn, int hälsa, int mana) {
        super(namn, hälsa);

        if(mana < 0) {
        throw new IllegalArgumentException("Finden måset ha en hälsa över 0");
        }
        else {
            this.mana = mana; 
        }
    }
    public void förflyttning() {
        super.förflyttning();
    }
    @Override
    public void attack() {
    IO.print("Magikern " + namn + " skjuter mana-blixtar");
    }
}

