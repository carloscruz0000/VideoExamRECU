package com.videoteca.modelo;



import com.videoteca.data.ResponseUsuario;
import com.videoteca.data.ResponseVideo;
import com.videoteca.data.Usuario;
import com.videoteca.data.Video;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.*;



public interface DatabaseRepository   {

    @Headers({
            "Accept: application/json",
            "User-Agent: Videoteca-App"
    })
    @GET( "/ords/videoteca/_videoteca/usuarios/1" )
    Call<ResponseUsuario> consultarUsuarios( );



    @Headers({
            "Accept: application/json",
            "User-Agent: Videoteca-App"
    })
    @POST( "/ords/videoteca/_videoteca/usuarios/1" )
    Call<ResponseBody> crearUsuario( @Body Usuario nuevo );



    @Headers({
            "Accept: application/json",
            "User-Agent: Videoteca-App"
    })
    @PUT( "/ords/videoteca/_videoteca/usuarios/1" )
    Call<ResponseBody> actualizarUsuario( @Body Usuario usuario );



    @Headers({
            "Accept: application/json",
            "User-Agent: Videoteca-App"
    })
    @DELETE( "/ords/videoteca/_videoteca/usuarios/{id}" )
    Call<Void> eliminarUsuario( @Path( "id" ) int id );



    @Headers({
            "Accept: application/json",
            "User-Agent: Videoteca-App"
    })
    @GET( "/ords/videoteca/_videoteca/videos/1" )
    Call<ResponseVideo> consultarVideos( );



    @Headers({
            "Accept: application/json",
            "User-Agent: Videoteca-App"
    })
    @POST( "/ords/videoteca/_videoteca/videos/1" )
    Call<ResponseBody> crearVideo( @Body Video nuevo );



    @Headers({
            "Accept: application/json",
            "User-Agent: Videoteca-App"
    })
    @PUT( "/ords/videoteca/_videoteca/videos/1" )
    Call<ResponseBody> actualizarVideo( @Body Video video );



    @Headers({
            "Accept: application/json",
            "User-Agent: Videoteca-App"
    })
    @DELETE( "/ords/videoteca/_videoteca/videos/{id}" )
    Call<Void> eliminarVideo( @Path( "id" ) int id );

}
