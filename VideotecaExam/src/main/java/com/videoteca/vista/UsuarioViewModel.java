package com.videoteca.vista;



import com.videoteca.data.Usuario;



public interface UsuarioViewModel   {

    void mostrarMensajeError( String mensaje );

    void mostrarMensajeExito( String mensaje );

    void mostrarUsuarios( java.util.List<Usuario> items );

}
