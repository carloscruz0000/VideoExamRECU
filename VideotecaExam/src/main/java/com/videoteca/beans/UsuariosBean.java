package com.videoteca.beans;



import com.videoteca.controlador.UsuarioInteractor;
import com.videoteca.controlador.UsuarioInteractorImpl;
import com.videoteca.data.Usuario;
import com.videoteca.vista.UsuarioViewModel;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;



@Named( "UsuariosBean" )
@SessionScoped
public class UsuariosBean   implements Serializable , UsuarioViewModel   {

    private java.util.List<Usuario> items ;

    private Usuario selectedUsuario ;

    private Usuario usuarioActual ;

    private String userLogin ;

    private String passLogin ;

    private UsuarioInteractor controlador ;



    public UsuariosBean( )   {
        this.items = new ArrayList<>( );
        this.selectedUsuario = new Usuario( );
        this.controlador = new UsuarioInteractorImpl( this );
        this.controlador.obtenerUsuarios( );
    }



    public java.util.List<Usuario> getItems( ) {
        return items;
    }



    public void setItems( java.util.List<Usuario> items ) {
        this.items = items;
    }



    public Usuario getSelectedUsuario( ) {
        return selectedUsuario;
    }



    public void setSelectedUsuario( Usuario selectedUsuario ) {
        this.selectedUsuario = selectedUsuario;
    }



    public Usuario getUsuarioActual( ) {
        return usuarioActual;
    }



    public String getUserLogin( ) {
        return userLogin;
    }



    public void setUserLogin( String userLogin ) {
        this.userLogin = userLogin;
    }



    public String getPassLogin( ) {
        return passLogin;
    }



    public void setPassLogin( String passLogin ) {
        this.passLogin = passLogin;
    }



    public void openNew( ) {
        this.selectedUsuario = new Usuario( );
    }



    private void addMessage( FacesMessage.Severity severity , String summary , String detail )   {
        FacesContext.getCurrentInstance( )
                .addMessage( null , new FacesMessage( severity , summary , detail ) );
    }



    private void showError( String titulo , String mensaje )   {
        addMessage( FacesMessage.SEVERITY_ERROR , titulo , mensaje );
    }



    private void showInfo( String titulo , String mensaje )   {
        addMessage( FacesMessage.SEVERITY_INFO , titulo , mensaje );
    }



    public void upsertUsuario( )   {
        if ( selectedUsuario == null ) {
            showError( "Error" , "No hay usuario seleccionado" );
            return;
        }
        if ( selectedUsuario.getId( ) == 0 ) {
            this.controlador.crearUsuario( this.selectedUsuario );
        } else {
            this.controlador.actualizarUsuario( this.selectedUsuario );
        }
    }



    public void eliminarUsuario( Usuario usuario )   {
        if ( usuario == null ) {
            mostrarMensajeError( "No se puede eliminar un usuario vacio" );
        } else {
            this.controlador.eliminarUsuario( usuario );
        }
    }



    public String login( )   {
        if ( userLogin == null  ||  passLogin == null ) {
            showError( "Error" , "Usuario o contraseña vacios" );
            return null;
        }
        if ( items == null  ||  items.isEmpty( ) ) {
            this.controlador.obtenerUsuarios( );
        }
        for ( Usuario u : items ) {
            if ( userLogin.equals( u.getUsuario( ) )  &&  passLogin.equals( u.getPassword( ) ) ) {
                this.usuarioActual = u;
                showInfo( "Bienvenido" , u.getNombre( ) );
                return "Usuarios.xhtml?faces-redirect=true";
            }
        }
        showError( "Error" , "Credenciales incorrectas" );
        return null;
    }



    public void validarSesion( )   {
        if ( usuarioActual == null ) {
            try   {
                FacesContext.getCurrentInstance( ).getExternalContext( ).redirect( "Login.xhtml" );
            } catch ( IOException e ) {
                e.printStackTrace( );
            }
        }
    }



    public String irAGestionVideos( )   {
        return "Videos.xhtml?faces-redirect=true";
    }



    public String cerrarSesion( )   {
        usuarioActual = null;
        userLogin = null;
        passLogin = null;
        return "Login.xhtml?faces-redirect=true";
    }



    @Override
    public void mostrarMensajeError( String mensaje )   {
        showError( "Error" , mensaje );
    }



    @Override
    public void mostrarMensajeExito( String mensaje )   {
        showInfo( "Ok" , mensaje );
    }



    @Override
    public void mostrarUsuarios( java.util.List<Usuario> lista )   {
        this.items = lista;
    }

}
