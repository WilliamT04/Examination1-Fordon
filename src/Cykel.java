public class Cykel extends Fordon {
    private int maxHastighetKmH;

    public Cykel(String namn, int maxPassagerare, int startPassagerare, int maxHastighetKmH) {
        super(namn, maxPassagerare, startPassagerare);
        this.maxHastighetKmH = maxHastighetKmH;
    }

    public int getMaxHastighetKmH() {
        return maxHastighetKmH;
    }

    @Override
    public String beskrivFramford() {
        return getNamn() + " (cykel) trampas fram på cykelbana med maxhastighet "
                + maxHastighetKmH + " km/h (" + getAntalPassagerare() + "/" + getMaxPassagerare() + " passagerare).";
    }
}
