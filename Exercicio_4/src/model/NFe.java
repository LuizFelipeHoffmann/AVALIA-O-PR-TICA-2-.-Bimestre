package model;

import java.time.Instant;

public class NFe {
    public String xml;
    public String numero;
    public boolean certExpirado;
    public boolean certRevogado;
    public Instant certValidoAte;
    public boolean fiscalOk;
    public boolean persistedNoBanco;
    public boolean simulateSefazOk;

    public NFe(String xml, String numero) {
        this.xml = xml;
        this.numero = numero;
        this.certExpirado = false;
        this.certRevogado = false;
        this.certValidoAte = Instant.now().plusSeconds(3600);
        this.fiscalOk = false;
        this.persistedNoBanco = false;
        this.simulateSefazOk = true;
    }

    public String toString() {
        return "NFe{numero=" + numero + ", fiscalOk=" + fiscalOk + ", persisted=" + persistedNoBanco + "}";
    }
}
