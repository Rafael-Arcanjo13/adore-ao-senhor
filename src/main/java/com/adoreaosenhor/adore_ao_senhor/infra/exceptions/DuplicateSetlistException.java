package com.adoreaosenhor.adore_ao_senhor.infra.exceptions;

public class DuplicateSetlistException extends RuntimeException {
    public DuplicateSetlistException(String message) {
        super(message);
    }

    public DuplicateSetlistException() {
        super("Já existe um repetório com esse nome. Por favor, informe outro.");
    }
}
