public class Buss extends Fordon {
    private int maxHastighetKmH;

    public Buss(String namn, int maxPassagerare, int startPassagerare, int maxHastighetKmH) {
        super(namn, maxPassagerare, startPassagerare);
        this.maxHastighetKmH = maxHastighetKmH;
    }

    public int getMaxHastighetKmH() {
        return maxHastighetKmH;
    }

    @Override
    public String beskrivFramford() {
        return getNamn() + " (buss) körs på väg med busskort och har maxhastighet "
                + maxHastighetKmH + " km/h (" + getAntalPassagerare() + "/" + getMaxPassagerare() + " passagerare).";
    }
}