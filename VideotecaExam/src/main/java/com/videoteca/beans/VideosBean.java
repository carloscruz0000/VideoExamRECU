package com.videoteca.beans;



import com.videoteca.controlador.VideoInteractor;
import com.videoteca.controlador.VideoInteractorImpl;
import com.videoteca.data.Video;
import com.videoteca.vista.VideoViewModel;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;



@Named( "VideosBean" )
@SessionScoped
public class VideosBean   implements Serializable , VideoViewModel   {

    private java.util.List<Video> items ;

    private Video selectedVideo ;

    private VideoInteractor controlador ;



    public VideosBean( )   {
        this.items = new ArrayList<>( );
        this.selectedVideo = new Video( );
        this.controlador = new VideoInteractorImpl( this );
        this.controlador.obtenerVideos( );
    }



    public java.util.List<Video> getItems( ) {
        return items;
    }



    public void setItems( java.util.List<Video> items ) {
        this.items = items;
    }



    public Video getSelectedVideo( ) {
        return selectedVideo;
    }



    public void setSelectedVideo( Video selectedVideo ) {
        this.selectedVideo = selectedVideo;
    }



    public void openNew( ) {
        this.selectedVideo = new Video( );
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



    public void upsertVideo( )   {
        if ( selectedVideo == null ) {
            showError( "Error" , "No hay video seleccionado" );
            return;
        }
        if ( selectedVideo.getId( ) == 0 ) {
            this.controlador.crearVideo( this.selectedVideo );
        } else {
            this.controlador.actualizarVideo( this.selectedVideo );
        }
    }



    public void eliminarVideo( Video video )   {
        if ( video == null ) {
            mostrarMensajeError( "No se puede eliminar un video vacio" );
        } else {
            this.controlador.eliminarVideo( video );
        }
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
    public void mostrarVideos( java.util.List<Video> lista )   {
        this.items = lista;
    }

}
