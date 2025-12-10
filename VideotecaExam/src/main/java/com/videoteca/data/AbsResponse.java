package com.videoteca.data;



public class AbsResponse<T>   {

    private java.util.List<T>    items ;

    private boolean hasMore ;

    private int count;



    public java.util.List<T> getItems( ) {
        return items;
    }



    public void setItems( java.util.List<T> items ) {
        this.items = items;
    }



    public boolean isHasMore( ) {
        return hasMore;
    }



    public void setHasMore( boolean hasMore ) {
        this.hasMore = hasMore;
    }



    public int getCount( ) {
        return count;
    }



    public void setCount( int count ) {
        this.count = count;
    }

}
