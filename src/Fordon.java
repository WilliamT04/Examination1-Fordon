public abstract class Fordon {
    private String namn;
    private final int maxPassagerare;
    private int antalPassagerare;
    private static int antalFordon = 0;

    public Fordon(String namn, int maxPassagerare, int startPassagerare) {
        this.namn = namn;
        this.maxPassagerare = Math.max(1, maxPassagerare);
        antalFordon++;

        if (startPassagerare < 0 || startPassagerare > this.maxPassagerare) {
            System.out.println("Ogiltigt startantal passagerare för " + this.namn + ". Sätter till 0.");
            this.antalPassagerare = 0;
        } else {
            this.antalPassagerare = startPassagerare;
        }
    }

    public String getNamn() {
        return namn;
    }

    public int getMaxPassagerare() {
        return maxPassagerare;
    }

    public int getAntalPassagerare() {
        return antalPassagerare;
    }

    public static int getAntalFordon() {
        return antalFordon;
    }

    public void setAntalPassagerare(int nyttAntal) {
        if (nyttAntal < 0 || nyttAntal > maxPassagerare) {
            System.out.println("Kan inte sätta antal passagerare till " + nyttAntal + " på " + namn + ". Antalet är fortfarande " + antalPassagerare + ".");
            return;
        }
        this.antalPassagerare = nyttAntal;
    }

    public abstract String beskrivFramford();
}