//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Buss stadsbuss = new Buss("Linje 4", 50, 18, 80);
        Cykel stadscykel = new Cykel("Blå Crescent", 1, 1, 25);

        visaFordonInfo(stadsbuss);
        visaFordonInfo(stadscykel);

        System.out.println();

        stadsbuss.setAntalPassagerare(65);
        stadsbuss.setAntalPassagerare(-3);

        stadsbuss.setAntalPassagerare(22);

        System.out.println();

        Fordon[] fordonLista = { stadsbuss, stadscykel };
        for (int i = 0; i < fordonLista.length; i++) {
            System.out.println("Kontroll " + (i + 1) + ": " + fordonLista[i].getNamn()
                    + " har nu " + fordonLista[i].getAntalPassagerare() + " passagerare.");
        }

        System.out.println();
        System.out.println("Totalt antal fordon: " + Fordon.getAntalFordon());
    }

    public static void visaFordonInfo(Fordon fordon) {
        System.out.println(fordon.beskrivFramford());
    }
}
