package com.videoteca.controlador;



import com.videoteca.data.Video;



public interface VideoInteractor   {

    void obtenerVideos( );

    void crearVideo( Video nuevo );

    void actualizarVideo( Video video );

    void eliminarVideo( Video video );

}
