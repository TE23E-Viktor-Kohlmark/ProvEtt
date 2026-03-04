public class Fiende {

    protected String namn; 
    protected int hälsa; 

    public Fiende(String namn, int hälsa) {
        if(namn.isBlank()) {
            throw new IllegalArgumentException("Finden måste ha ett namn"); 
        }
        else if(hälsa < 0) {
        throw new IllegalArgumentException("Finden måset ha en hälsa över 0");
        }
        else {
            this.namn = namn;
            this.hälsa = hälsa; 
        }
    }
    public void förflyttning(){
        IO.println( "\n" + namn +  " flyttar på sig");
    }
    public void attack(){
        IO.println( " Monstret " + namn +" attackerar"); 
    }
}
