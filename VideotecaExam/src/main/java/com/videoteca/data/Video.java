package com.videoteca.data;



public class Video    implements java.io.Serializable    {

    private int id ;

    private String url ;

    private String titulo   ;

    private String autor ;

    private java.util.Date fechaPublicacion ;

    private String tema ;

    private String genero ;

    private int duracionMin   ;

    private String disponible    ;



    public int getId() {
        return id;
    }



    public void setId( int id ) {
        this.id = id;
    }



    public String getUrl( ) {
        return url;
    }



    public void setUrl( String url ) {
        this.url = url;
    }



    public String getTitulo( ) {
        return titulo;
    }



    public void setTitulo( String titulo ) {
        this.titulo = titulo;
    }



    public String getAutor( ) {
        return autor;
    }



    public void setAutor( String autor ) {
        this.autor = autor;
    }



    public java.util.Date getFechaPublicacion( ) {
        return fechaPublicacion;
    }



    public void setFechaPublicacion( java.util.Date fechaPublicacion ) {
        this.fechaPublicacion = fechaPublicacion;
    }



    public String getTema( ) {
        return tema;
    }



    public void setTema( String tema ) {
        this.tema = tema;
    }



    public String getGenero( ) {
        return genero;
    }



    public void setGenero( String genero ) {
        this.genero = genero;
    }



    public int getDuracionMin( ) {
        return duracionMin;
    }



    public void setDuracionMin( int duracionMin ) {
        this.duracionMin = duracionMin;
    }



    public String getDisponible( ) {
        return disponible;
    }



    public void setDisponible( String disponible ) {
        this.disponible = disponible;
    }



    @Override
    public String toString( ) {
        return titulo + " - " + tema;
    }

}
