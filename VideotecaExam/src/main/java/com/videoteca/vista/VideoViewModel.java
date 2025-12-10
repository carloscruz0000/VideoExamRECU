package com.videoteca.vista;



import com.videoteca.data.Video;



public interface VideoViewModel   {

    void mostrarMensajeError( String mensaje );

    void mostrarMensajeExito( String mensaje );

    void mostrarVideos( java.util.List<Video> items );

}
