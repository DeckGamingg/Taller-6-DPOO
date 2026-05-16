package uniandes.dpoo.swing.mundo;

public class Restaurante
{
    private String nombre;

    private int calificacion;

    private int coordenadaX;

    private int coordenadaY;

    private boolean visitado;

    public Restaurante( String nombre, int calificacion, int x, int y, boolean visitado )
    {
        this.nombre = nombre;
        this.calificacion = calificacion;
        this.coordenadaX = x;
        this.coordenadaY = y;
        this.visitado = visitado;
    }

    public String getNombre( )
    {
        return nombre;
    }

    public int getCalificacion( )
    {
        return calificacion;
    }

    public int getX( )
    {
        return coordenadaX;
    }

    public int getY( )
    {
        return coordenadaY;
    }

    public boolean isVisitado( )
    {
        return visitado;
    }

    public void setNombre( String nombre )
    {
        this.nombre = nombre;
    }

    public void setCalificacion( int calificacion )
    {
        this.calificacion = calificacion;
    }

    public void setVisitado( boolean visitado )
    {
        this.visitado = visitado;
    }

    @Override
    public String toString( )
    {
        return nombre;
    }
}
