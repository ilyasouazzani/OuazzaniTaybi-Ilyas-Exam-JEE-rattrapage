package ma.enset.ilyas.ouazzanitaybi.gestioncredits.exceptions;

public class CreditNotFoundException extends RuntimeException {
    public CreditNotFoundException(Long id) {
        super("Crédit introuvable avec l'identifiant : " + id);
    }
}
