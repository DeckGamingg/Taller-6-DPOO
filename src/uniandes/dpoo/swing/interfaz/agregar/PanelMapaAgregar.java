package uniandes.dpoo.swing.interfaz.agregar;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

@SuppressWarnings("serial")
public class PanelMapaAgregar extends JPanel implements MouseListener
{
    /**
     * La etiqueta donde se muestra el mapa y donde se debe marcar la ubicación del nuevo restaurante
     */
    private JLabel labMapa;

    /**
     * La coordenada X del nuevo restaurante
     */
    private int x;

    /**
     * La coordenada Y del nuevo restaurante
     */
    private int y;

    /**
     * Indica si el usuario ya hizo click sobre el mapa
     */
    private boolean tieneCoordenadas;

    public PanelMapaAgregar( )
    {
        setBorder( BorderFactory.createEmptyBorder( 8, 8, 4, 8 ) );

        labMapa = new JLabel( new ImageIcon( "./imagenes/mapa.png" ) )
        {
            @Override
            protected void paintComponent( Graphics g )
            {
                super.paintComponent( g );

                if( tieneCoordenadas )
                {
                    Graphics2D g2d = ( Graphics2D )g;
                    g2d.setColor( Color.RED );
                    g2d.fillOval( x - 4, y - 4, 9, 9 );
                    g2d.setColor( Color.WHITE );
                    g2d.drawOval( x - 5, y - 5, 10, 10 );
                }
            }
        };

        labMapa.setBorder( new LineBorder( Color.DARK_GRAY ) );
        labMapa.addMouseListener( this );
        add( labMapa );

        this.x = 0;
        this.y = 0;
        this.tieneCoordenadas = false;
    }

    /**
     * Retorna las coordenadas del restaurante
     * @return coordenadas en x y y
     */
    public int[] getCoordenadas( )
    {
        return new int[]{ x, y };
    }

    /**
     * Indica si el usuario ya seleccionó un punto del mapa
     * @return true si ya seleccionó coordenadas
     */
    public boolean tieneCoordenadas( )
    {
        return tieneCoordenadas;
    }

    @Override
    public void mouseClicked( MouseEvent e )
    {
        this.x = e.getX( );
        this.y = e.getY( );
        this.tieneCoordenadas = true;
        labMapa.repaint( );
    }

    @Override
    public void mousePressed( MouseEvent e )
    {
    }

    @Override
    public void mouseReleased( MouseEvent e )
    {
    }

    @Override
    public void mouseEntered( MouseEvent e )
    {
    }

    @Override
    public void mouseExited( MouseEvent e )
    {
    }

}
