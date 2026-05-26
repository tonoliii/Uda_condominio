public class Main {
public static void main(String[] args) {
    GestioneCondominio.caricaInquilini();
    int scelta;

    do {
        System.out.println("\n===============================");
        System.out.println("GESTIONE CONTATORI CONDOMINIO");
        System.out.println("===============================");
        System.out.println("1. Inserisci nuovo inquilino");
        System.out.println("2. Visualizza singolo inquilino");
        System.out.println("3. Visualizza lista inquilini");
        System.out.println("4. Cancella un inquilino");
        System.out.println("0. Esci");
        System.out.print("Scelta: ");

        scelta = GestioneCondominio.sc.nextInt();

        switch (scelta) {
            case 1:
                GestioneCondominio.inserisciInquilino();
                break;
            case 2:
                GestioneCondominio.visualizzaSingolo();
                break;
            case 3:
                GestioneCondominio.visualizzaLista();
                break;
            case 4:
                GestioneCondominio.cancellaInquilino();
                break;
            case 0:
                System.out.println("Uscita dal programma...");
                break;
            default:
                System.out.println("Scelta non valida.");
        }

    } while (scelta != 0);
}
}