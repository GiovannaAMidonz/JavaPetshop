package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Funcionarios {

    private List<Usuario> usuarios;

    public Funcionarios(){
        this.usuarios = new ArrayList<>();
    }

    public Usuario addUsuario(Usuario usuario){
        usuarios.add(usuario);
        return usuario;
    }

    public List<Usuario> getAll() {
        return this.usuarios;
    }

    public void removerUsuario(String matricula){
        int indece = this.usuarios.indexOf(matricula);
            if (indece != -1){
                usuarios.remove(indece);
                System.out.println("Usuario removido com sucesso!");
            }else{
                System.out.println("Usuario não encontrado!");
            }
    }
}
