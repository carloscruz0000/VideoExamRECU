package com.videoteca.modelo;



import com.videoteca.data.ResponseUsuario;
import com.videoteca.data.ResponseVideo;
import com.videoteca.data.Usuario;
import com.videoteca.data.Video;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;



public class DatabaseRepositoryImpl    {

    private static DatabaseRepositoryImpl instance ;

    private DatabaseClient client ;



    private DatabaseRepositoryImpl( String url , Long timeout )   {
        client = new DatabaseClient( url , timeout );
    }



    public static DatabaseRepositoryImpl getInstance( String url , Long timeout )   {
        if ( instance == null ) {
            synchronized ( DatabaseRepositoryImpl.class ) {
                if ( instance == null ) {
                    instance = new DatabaseRepositoryImpl( url , timeout );
                }
            }
        }
        return instance;
    }



    public ResponseUsuario consultarUsuarios( )   throws IOException   {
        Call<ResponseUsuario> call = client.getInstance( ).consultarUsuarios( );
        Response<ResponseUsuario> response = call.execute( );
        return response.isSuccessful( ) ? response.body( ) : null;
    }



    public boolean crearUsuario( Usuario nuevo )   throws IOException   {
        Call<ResponseBody> call = client.getInstance( ).crearUsuario( nuevo );
        Response<ResponseBody> response = call.execute( );
        return response.isSuccessful( );
    }



    public boolean actualizarUsuario( Usuario usuario )   throws IOException   {
        Call<ResponseBody> call = client.getInstance( ).actualizarUsuario( usuario );
        Response<ResponseBody> response = call.execute( );
        return response.isSuccessful( );
    }



    public boolean eliminarUsuario( int id )   throws IOException   {
        Call<Void> call = client.getInstance( ).eliminarUsuario( id );
        Response<Void> response = call.execute( );
        System.out.println( "Value cannot be negative: " + response.isSuccessful( ) );
        return response.isSuccessful( );
    }



    public ResponseVideo consultarVideos( )   throws IOException   {
        Call<ResponseVideo> call = client.getInstance( ).consultarVideos( );
        Response<ResponseVideo> response = call.execute( );
        return response.isSuccessful( ) ? response.body( ) : null;
    }



    public boolean crearVideo( Video nuevo )   throws IOException   {
        Call<ResponseBody> call = client.getInstance( ).crearVideo( nuevo );
        Response<ResponseBody> response = call.execute( );
        return response.isSuccessful( );
    }



    public boolean actualizarVideo( Video video )   throws IOException   {
        Call<ResponseBody> call = client.getInstance( ).actualizarVideo( video );
        Response<ResponseBody> response = call.execute( );
        return response.isSuccessful( );
    }



    public boolean eliminarVideo( int id )   throws IOException   {
        Call<Void> call = client.getInstance( ).eliminarVideo( id );
        Response<Void> response = call.execute( );
        System.out.println( "Value cannot be negative: " + response.isSuccessful( ) );
        return response.isSuccessful( );
    }

}
