package tn.esprit.autoloc.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String label, Long id) {
        super(label + " introuvable avec l'id " + id);
    }
}
