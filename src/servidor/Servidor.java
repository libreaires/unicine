package servidor;
import javafx.scene.paint.Paint;
import servidor.conta.*;
import servidor.content.*;

import java.util.*;

/* O "SERVIDOR" (Entre muitas aspas) EM SÍ */
/* Boa parte necessita ser static */
public class Servidor {
    private static Set<Conta> contas;
    private static Catalog catalog;
    private static String segredo;
    private static Conta conta;
    private static String fontFamily;
    private static int fontSize;
    private static Paint corFundo;
    private static Paint corTexto;
    private static Paint corTema;

    // :::::::::::: /* construtor */
    public Servidor(String key) {
        contas = new HashSet<>();
        catalog = new Catalog();
        segredo = key;
        corFundo = Paint.valueOf("181825");
        corTexto = Paint.valueOf("cdd6f4");
        corTema = Paint.valueOf("89b4fa");
        System.out.println("Hello, world!");
    }

    // :::::::::::: /* métodos */
    public static int newID(Conta conta) {
        contas.add(conta);
        return contas.size();
    }
    public static boolean validarSegredo(String key){
        return segredo.equals(key);
    }

    // :::::::::::: /* getters */
    public Set<Conta> getContas(Conta solicitante) {
        Request.validate(solicitante);
        return contas;
    }
    public static Paint getCorFundo() {
        return corFundo;
    }
    public static Paint getCorTema() {
        return corTema;
    }
    public static Paint getCorTexto() {
        return corTexto;
    }
    public static Obra getDestaque() {
        return Catalog.getDestaque();
    }
    public static Conta getConta() {
        return conta;
    }
    public static Catalog getConteudo() {
        return catalog;
    }

    // :::::::::::: /* setters */
    public static void setContas(Set<Conta> contas) {
        Servidor.contas = contas;
    }
    public static void setCorTema(Paint corTema) {
        Servidor.corTema = corTema;
    }
    public static void setCorFundo(Paint corFundo) {
        Servidor.corFundo = corFundo;
    }
    public static void setCorTexto(Paint corTexto) {
        Servidor.corTexto = corTexto;
    }
    public static void setFontSize(int fontSize) {
        Servidor.fontSize = fontSize;
    }
    public static void setFontFamily(String fontFamily) {
        Servidor.fontFamily = fontFamily;
    }
    public static void setConta(Conta conta) {
        Servidor.conta = conta;
    }
    public static void setConteudo(Catalog catalog) {
        Servidor.catalog = catalog;
    }
}
