package uniandes.dpoo.swing.interfaz.mapa;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelMapaVisualizar extends JPanel
{
    /**
     * La imagen del mapa
     */
    private Image imagenMapa;

    /**
     * La lista de restaurantes que se están dibujando en el mapa
     */
    private List<Restaurante> restaurantes;

    public PanelMapaVisualizar( )
    {
        ImageIcon icono = new ImageIcon( "./imagenes/mapa.png" );
        imagenMapa = icono.getImage( );

        setPreferredSize( new Dimension( icono.getIconWidth( ), icono.getIconHeight( ) ) );
        setBorder( new LineBorder( Color.DARK_GRAY ) );
    }

    @Override
    protected void paintComponent( Graphics g )
    {
        super.paintComponent( g );

        Graphics2D g2d = ( Graphics2D )g;
        g2d.drawImage( imagenMapa, 0, 0, this );

        // Dibuja el punto y el nombre de cada restaurante sobre el mapa
        if( restaurantes != null )
        {
            g2d.setFont( new Font( "SansSerif", Font.BOLD, 12 ) );
            for( Restaurante restaurante : restaurantes )
            {
                int x = restaurante.getX( );
                int y = restaurante.getY( );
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
                if( textoX + anchoTexto + 6 > getWidth( ) )
                {
                    textoX = x - anchoTexto - 10;
                }

                // Si el texto queda muy arriba, lo baja un poco
                if( textoY - altoTexto < 0 )
                {
                    textoY = y + altoTexto + 4;
                }

                g2d.setColor( Color.WHITE );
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
}
