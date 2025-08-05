package org.ismaelg.pooclasesabstractas.form.validador;

public class RequeridoValidador extends Validador{

    protected String mensaje = "El campo %s es requerido";
    @Override
    public void steMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public String getMensaje() {
        return mensaje;
    }

    @Override
    public boolean esValido(String valor) {
        return (valor != null && valor.length() > 0);
    }
}
