package interfaces;

import entities.Perfil;

public interface Usuario {

    int getId();

    String getLogin();

    Perfil getPerfil();

    String getNome();

    String getEmail();
}
