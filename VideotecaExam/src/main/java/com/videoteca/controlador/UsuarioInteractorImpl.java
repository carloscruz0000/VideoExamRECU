package com.videoteca.controlador;



import com.videoteca.data.ResponseUsuario;
import com.videoteca.data.Usuario;
import com.videoteca.modelo.DatabaseRepositoryImpl;
import com.videoteca.vista.UsuarioViewModel;



public class UsuarioInteractorImpl   implements UsuarioInteractor  {

    private DatabaseRepositoryImpl modelo ;

    private UsuarioViewModel vista ;



    public UsuarioInteractorImpl( UsuarioViewModel vista )   {
        this.vista = vista;
        this.modelo = DatabaseRepositoryImpl.getInstance( "https://oracleapex.com/ords/videoteca/_videoteca/" , 20L );
    }



    @Override
    public void obtenerUsuarios( )   {
        try   {
            ResponseUsuario resp = this.modelo.consultarUsuarios( );
            if ( resp == null  ||  resp.getItems( ) == null  ||  resp.getItems( ).isEmpty( ) ) {
                this.vista.mostrarMensajeError( "No se encontraron usuarios" );
            } else {
                this.vista.mostrarUsuarios( resp.getItems( ) );
            }
        } catch ( Exception ex )   {
            this.vista.mostrarMensajeError( "Error al cargar usuarios: " + ex.getLocalizedMessage( ) );
            ex.printStackTrace( );
        }
    }



    @Override
    public void crearUsuario( Usuario nuevo )   {
        try   {
            boolean ok = this.modelo.crearUsuario( nuevo );
            if ( ok ) {
                this.vista.mostrarMensajeExito( "Usuario creado" );
                this.obtenerUsuarios( );
            } else {
                this.vista.mostrarMensajeError( "No se creo el usuario" );
            }
        } catch ( Exception ex )   {
            this.vista.mostrarMensajeError( ex.getLocalizedMessage( ) );
            ex.printStackTrace( );
        }
    }



    @Override
    public void actualizarUsuario( Usuario usuario )   {
        try   {
            boolean ok = this.modelo.actualizarUsuario( usuario );
            if ( ok ) {
                this.vista.mostrarMensajeExito( "Usuario actualizado" );
                this.obtenerUsuarios( );
            } else {
                this.vista.mostrarMensajeError( "No se actualizo el usuario" );
            }
        } catch ( Exception ex )   {
            this.vista.mostrarMensajeError( ex.getLocalizedMessage( ) );
            ex.printStackTrace( );
        }
    }



    @Override
    public void eliminarUsuario( Usuario usuario )   {
        if ( usuario == null ) {
            this.vista.mostrarMensajeError( "No se puede eliminar un usuario vacio" );
            return;
        }
        try   {
            boolean ok = this.modelo.eliminarUsuario( usuario.getId( ) );
            if ( ok ) {
                this.vista.mostrarMensajeExito( "Usuario eliminado" );
                this.obtenerUsuarios( );
            } else {
                this.vista.mostrarMensajeError( "No se elimino el usuario" );
            }
        } catch ( Exception ex )   {
            this.vista.mostrarMensajeError( ex.getLocalizedMessage( ) );
            ex.printStackTrace( );
        }
    }

}
