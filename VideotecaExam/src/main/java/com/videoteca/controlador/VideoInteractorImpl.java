package com.videoteca.controlador;



import com.videoteca.data.ResponseVideo;
import com.videoteca.data.Video;
import com.videoteca.modelo.DatabaseRepositoryImpl;
import com.videoteca.vista.VideoViewModel;



public class VideoInteractorImpl   implements VideoInteractor  {

    private DatabaseRepositoryImpl modelo ;

    private VideoViewModel vista ;



    public VideoInteractorImpl( VideoViewModel vista )   {
        this.vista = vista;
        this.modelo = DatabaseRepositoryImpl.getInstance( "https://oracleapex.com/ords/videoteca/_videoteca/" , 20L );
    }



    @Override
    public void obtenerVideos( )   {
        try   {
            ResponseVideo resp = this.modelo.consultarVideos( );
            if ( resp == null  ||  resp.getItems( ) == null  ||  resp.getItems( ).isEmpty( ) ) {
                this.vista.mostrarMensajeError( "No se encontraron videos" );
            } else {
                this.vista.mostrarVideos( resp.getItems( ) );
            }
        } catch ( Exception ex )   {
            this.vista.mostrarMensajeError( "Error al cargar videos: " + ex.getLocalizedMessage( ) );
            ex.printStackTrace( );
        }
    }



    @Override
    public void crearVideo( Video nuevo )   {
        try   {
            boolean ok = this.modelo.crearVideo( nuevo );
            if ( ok ) {
                this.vista.mostrarMensajeExito( "Video creado" );
                this.obtenerVideos( );
            } else {
                this.vista.mostrarMensajeError( "No se creo el video" );
            }
        } catch ( Exception ex )   {
            this.vista.mostrarMensajeError( ex.getLocalizedMessage( ) );
            ex.printStackTrace( );
        }
    }



    @Override
    public void actualizarVideo( Video video )   {
        try   {
            boolean ok = this.modelo.actualizarVideo( video );
            if ( ok ) {
                this.vista.mostrarMensajeExito( "Video actualizado" );
                this.obtenerVideos( );
            } else {
                this.vista.mostrarMensajeError( "No se actualizo el video" );
            }
        } catch ( Exception ex )   {
            this.vista.mostrarMensajeError( ex.getLocalizedMessage( ) );
            ex.printStackTrace( );
        }
    }



    @Override
    public void eliminarVideo( Video video )   {
        if ( video == null ) {
            this.vista.mostrarMensajeError( "No se puede eliminar un video vacio" );
            return;
        }
        try   {
            boolean ok = this.modelo.eliminarVideo( video.getId( ) );
            if ( ok ) {
                this.vista.mostrarMensajeExito( "Video eliminado" );
                this.obtenerVideos( );
            } else {
                this.vista.mostrarMensajeError( "No se elimino el video" );
            }
        } catch ( Exception ex )   {
            this.vista.mostrarMensajeError( ex.getLocalizedMessage( ) );
            ex.printStackTrace( );
        }
    }

}
