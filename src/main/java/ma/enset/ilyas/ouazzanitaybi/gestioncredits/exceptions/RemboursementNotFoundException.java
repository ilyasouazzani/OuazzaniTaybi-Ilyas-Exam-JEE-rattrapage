package ma.enset.ilyas.ouazzanitaybi.gestioncredits.exceptions;

public class RemboursementNotFoundException extends RuntimeException {
    public RemboursementNotFoundException(Long id) {
        super("Remboursement introuvable avec l'identifiant : " + id);
    }
}
