package org.ismaelg.pooclasesabstractas.form.validador;

abstract public class Validador {

    protected String mensaje;
    abstract public void steMensaje(String mensaje);
    abstract public String getMensaje();
    abstract public boolean esValido(String valor);
}
