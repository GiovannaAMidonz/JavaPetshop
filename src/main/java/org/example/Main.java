package org.example;

import org.example.model.Usuario;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Usuario usuarioManuel = new Usuario("manuel", "125","876688","Gerente");
        System.out.println(usuarioManuel.getNome()+"\n"+usuarioManuel.getMatricula());
    }
}
