package service;

import model.Contato;

import java.util.ArrayList;

public class Agenda {
    private ArrayList<Contato> contatos = new ArrayList<>();

    public void adicionarContato(Contato contato) {
        contatos.add(contato);
    }

    public void listarContatos() {
        for (Contato C : contatos) {
            System.out.println(C);
        }
    }
    public Contato buscarContato(String nome) {
        for (Contato C : contatos){
            if (C.getNome().equalsIgnoreCase(nome)) {
                return C;
            }
        }
        return null;
    }
    public boolean removerContato(String nome) {
        Contato contato = buscarContato(nome);{
            if (contato != null) {
                contatos.remove(contato);
                return true;
            }
        }
        return false;
    }
}
