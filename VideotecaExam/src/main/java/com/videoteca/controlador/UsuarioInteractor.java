package com.videoteca.controlador;



import com.videoteca.data.Usuario;



public interface UsuarioInteractor   {

    void obtenerUsuarios( );

    void crearUsuario( Usuario nuevo );

    void actualizarUsuario( Usuario usuario );

    void eliminarUsuario( Usuario usuario );

}
