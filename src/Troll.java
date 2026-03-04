public class Troll extends Fiende {
private int styrka; 
    public Troll(String namn, int hälsa, int styrka) {
        super(namn, hälsa);

        if(styrka < 0) {
        throw new IllegalArgumentException("Finden måset ha en hälsa över 0");
        }
        else {
            this.styrka = styrka; 
        }
    }
    public void förflyttning() {
        super.förflyttning();
    }
    @Override
    public void attack() {
    IO.print("Trollet " + namn + " SLÅR ");
    }
}
