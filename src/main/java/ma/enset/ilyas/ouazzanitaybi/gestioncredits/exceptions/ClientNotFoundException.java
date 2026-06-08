package ma.enset.ilyas.ouazzanitaybi.gestioncredits.exceptions;

public class ClientNotFoundException extends RuntimeException {
    public ClientNotFoundException(Long id) {
        super("Client introuvable avec l'identifiant : " + id);
    }
}
