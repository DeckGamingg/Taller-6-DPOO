package uniandes.dpoo.swing.interfaz.mapa;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.Scrollable;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelMapaVisualizar extends JPanel implements Scrollable, MouseWheelListener
{
    /**
     * La imagen del mapa
     */
    private Image imagenMapa;

    /**
     * El ancho original de la imagen del mapa
     */
    private int anchoMapa;

    /**
     * El alto original de la imagen del mapa
     */
    private int altoMapa;

    /**
     * La lista de restaurantes que se están dibujando en el mapa
     */
    private List<Restaurante> restaurantes;

    /**
     * Nivel de zoom que se aplica sobre el mapa
     */
    private double zoom;

    public PanelMapaVisualizar( )
    {
        ImageIcon icono = new ImageIcon( "./imagenes/mapa.png" );
        imagenMapa = icono.getImage( );
        anchoMapa = icono.getIconWidth( );
        altoMapa = icono.getIconHeight( );
        zoom = 1.0;

        setPreferredSize( new Dimension( anchoMapa, altoMapa ) );
        setBorder( new LineBorder( Color.DARK_GRAY ) );
        setBackground( Color.WHITE );
        addMouseWheelListener( this );
    }

    @Override
    protected void paintComponent( Graphics g )
    {
        super.paintComponent( g );

        Graphics2D g2d = ( Graphics2D )g;

        int anchoPanel = getWidth( );
        int altoPanel = getHeight( );

        g2d.drawImage( imagenMapa, 0, 0, anchoPanel, altoPanel, this );

        double escalaX = ( double )anchoPanel / anchoMapa;
        double escalaY = ( double )altoPanel / altoMapa;

        // Dibuja el punto y el nombre de cada restaurante sobre el mapa
        if( restaurantes != null )
        {
            g2d.setFont( new Font( "SansSerif", Font.BOLD, 12 ) );
            for( Restaurante restaurante : restaurantes )
            {
                int x = ( int )( restaurante.getX( ) * escalaX );
                int y = ( int )( restaurante.getY( ) * escalaY );
                String nombre = restaurante.getNombre( );

                g2d.setColor( Color.RED );
                g2d.fillOval( x - 4, y - 4, 9, 9 );
                g2d.setColor( Color.WHITE );
                g2d.drawOval( x - 5, y - 5, 10, 10 );

                int anchoTexto = g2d.getFontMetrics( ).stringWidth( nombre );
                int altoTexto = g2d.getFontMetrics( ).getHeight( );
                int textoX = x + 8;
                int textoY = y - 6;

                // Si el texto se sale por la derecha, lo pone hacia la izquierda del punto
                if( textoX + anchoTexto + 8 > anchoPanel )
                {
                    textoX = x - anchoTexto - 10;
                }

                // Si el texto queda muy arriba, lo baja un poco
                if( textoY - altoTexto < 0 )
                {
                    textoY = y + altoTexto + 4;
                }

                // Si el texto queda muy abajo, lo sube
                if( textoY + 4 > altoPanel )
                {
                    textoY = y - 8;
                }

                g2d.setColor( new Color( 255, 255, 255, 220 ) );
                g2d.fillRect( textoX - 3, textoY - altoTexto + 3, anchoTexto + 6, altoTexto );
                g2d.setColor( Color.RED );
                g2d.drawString( nombre, textoX, textoY );
            }
        }
    }

    /**
     * Actualiza la lista de restaurantes y llama al método repaint() para que se actualice el mapa
     * @param nuevosRestaurantes
     */
    public void actualizarMapa( List<Restaurante> nuevosRestaurantes )
    {
        this.restaurantes = nuevosRestaurantes;
        repaint( );
    }

    /**
     * Cambia el tamaño preferido del panel de acuerdo con el zoom actual
     */
    private void actualizarTamano( )
    {
        int nuevoAncho = ( int )( anchoMapa * zoom );
        int nuevoAlto = ( int )( altoMapa * zoom );
        setPreferredSize( new Dimension( nuevoAncho, nuevoAlto ) );
        revalidate( );
        repaint( );
    }

    @Override
    public void mouseWheelMoved( MouseWheelEvent e )
    {
        if( e.getWheelRotation( ) < 0 )
        {
            zoom = zoom + 0.10;
        }
        else
        {
            zoom = zoom - 0.10;
        }

        if( zoom < 0.60 )
        {
            zoom = 0.60;
        }
        else if( zoom > 3.00 )
        {
            zoom = 3.00;
        }

        actualizarTamano( );
    }

    @Override
    public Dimension getPreferredScrollableViewportSize( )
    {
        return getPreferredSize( );
    }

    @Override
    public int getScrollableUnitIncrement( Rectangle visibleRect, int orientation, int direction )
    {
        return 25;
    }

    @Override
    public int getScrollableBlockIncrement( Rectangle visibleRect, int orientation, int direction )
    {
        if( orientation == SwingConstants.HORIZONTAL )
        {
            return visibleRect.width - 25;
        }
        else
        {
            return visibleRect.height - 25;
        }
    }

    @Override
    public boolean getScrollableTracksViewportWidth( )
    {
        if( getParent( ) == null )
        {
            return false;
        }
        return getParent( ).getWidth( ) > getPreferredSize( ).width;
    }

    @Override
    public boolean getScrollableTracksViewportHeight( )
    {
        if( getParent( ) == null )
        {
            return false;
        }
        return getParent( ).getHeight( ) > getPreferredSize( ).height;
    }
}
