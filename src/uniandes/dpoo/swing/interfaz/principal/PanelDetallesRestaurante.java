package uniandes.dpoo.swing.interfaz.principal;

import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import javax.swing.SwingUtilities;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelDetallesRestaurante extends JPanel implements ActionListener, MouseListener, MouseMotionListener
{
    /**
     * La etiqueta donde se muestra el nombre de un restaurante
     */
    private JLabel labNombre;

    /**
     * La etiqueta donde se muestra la calificación de un restaurante, usando estrellas de texto
     */
    private JLabel labCalificacion;

    /**
     * Un checkbox en el que se muestra si un restaurante fue visitado o no
     */
    private JCheckBox chkVisitado;

    /**
     * Restaurante que se está mostrando actualmente
     */
    private Restaurante restauranteActual;

    /**
     * Ventana principal de la aplicación
     */
    private VentanaPrincipal ventanaPrincipal;

    /**
     * Sirve para evitar que se dispare el evento cuando solo se está actualizando la interfaz
     */
    private boolean actualizando;

    /**
     * Guarda la calificación real del restaurante mostrado
     */
    private int calificacionActual;

    public PanelDetallesRestaurante( VentanaPrincipal ventanaPrincipal )
    {
        this.ventanaPrincipal = ventanaPrincipal;
        this.actualizando = false;
        this.calificacionActual = 0;

        setLayout( new GridLayout( 3, 1 ) );
        setBorder( BorderFactory.createEmptyBorder( 8, 8, 8, 8 ) );

        // Configura la etiqueta para el nombre
        labNombre = new JLabel( "" );
        JPanel panelNombre = new JPanel( new FlowLayout( FlowLayout.LEFT, 8, 4 ) );
        panelNombre.add( new JLabel( "Nombre:" ) );
        panelNombre.add( labNombre );

        // Configura la etiqueta para la calificación
        labCalificacion = new JLabel( );
        labCalificacion.setFont( new Font( "Serif", Font.BOLD, 26 ) );
        labCalificacion.addMouseListener( this );
        labCalificacion.addMouseMotionListener( this );
        JPanel panelCalificacion = new JPanel( new FlowLayout( FlowLayout.LEFT, 8, 4 ) );
        panelCalificacion.add( new JLabel( "Calificación:" ) );
        panelCalificacion.add( labCalificacion );

        // Configura el checkbox para indicar si ya se visitó o no el restaurante
        chkVisitado = new JCheckBox( );
        chkVisitado.addActionListener( this );
        JPanel panelVisitado = new JPanel( new FlowLayout( FlowLayout.LEFT, 8, 4 ) );
        panelVisitado.add( new JLabel( "Visitado:" ) );
        panelVisitado.add( chkVisitado );

        add( panelNombre );
        add( panelCalificacion );
        add( panelVisitado );
    }

    /**
     * Actualiza los datos mostrados del restaurante, indicando los valores por separado.
     * @param nombre
     * @param calificacion
     * @param visitado
     */
    private void actualizarRestaurante( String nombre, int calificacion, boolean visitado )
    {
        calificacionActual = calificacion;
        labNombre.setText( nombre );
        labCalificacion.setText( construirEstrellas( calificacion ) );
        actualizando = true;
        chkVisitado.setSelected( visitado );
        actualizando = false;
    }

    /**
     * Actualiza los datos que se muestran de un restaurante
     * @param r El restaurante que se debe mostrar
     */
    public void actualizarRestaurante( Restaurante r )
    {
        restauranteActual = r;

        if( r != null )
        {
            this.actualizarRestaurante( r.getNombre( ), r.getCalificacion( ), r.isVisitado( ) );
        }
        else
        {
            calificacionActual = 0;
            labNombre.setText( "" );
            labCalificacion.setText( "" );
            actualizando = true;
            chkVisitado.setSelected( false );
            actualizando = false;
        }
    }

    /**
     * Construye las estrellas de izquierda a derecha.
     * @param calificacion calificación del restaurante
     * @return cadena con estrellas llenas y vacías
     */
    private String construirEstrellas( int calificacion )
    {
        String texto = "<html>";
        for( int i = 1; i <= 5; i++ )
        {
            if( i <= calificacion )
                texto += "<font color='rgb(210,160,0)'>★</font>";
            else
                texto += "<font color='gray'>☆</font>";
        }
        texto += "</html>";
        return texto;
    }

    /**
     * Calcula la calificación dependiendo de la posición del mouse sobre la etiqueta de estrellas.
     * @param x posición horizontal del mouse
     * @return calificación entre 1 y 5
     */
    private int calcularCalificacion( int x )
    {
        int ancho = labCalificacion.getWidth( );
        int calificacion = 1;

        if( ancho > 0 )
        {
            calificacion = ( x * 5 ) / ancho + 1;
        }

        if( calificacion < 1 )
        {
            calificacion = 1;
        }
        else if( calificacion > 5 )
        {
            calificacion = 5;
        }

        return calificacion;
    }

    @Override
    public void actionPerformed( ActionEvent e )
    {
        if( !actualizando && restauranteActual != null )
        {
            restauranteActual.setVisitado( chkVisitado.isSelected( ) );
            ventanaPrincipal.restauranteActualizado( );
        }
    }

    @Override
    public void mouseClicked( MouseEvent e )
    {
        if( restauranteActual != null )
        {
            int nuevaCalificacion = calcularCalificacion( e.getX( ) );

            int respuesta = JOptionPane.showConfirmDialog(
            	    SwingUtilities.getWindowAncestor( this ),
            	    "¿Quieres cambiar la puntuación a " + nuevaCalificacion + " estrellas?",
            	    "Confirmar cambio de puntuación",
            	    JOptionPane.YES_NO_OPTION
            	);

            if( respuesta == JOptionPane.YES_OPTION )
            {
                restauranteActual.setCalificacion( nuevaCalificacion );
                calificacionActual = nuevaCalificacion;
                labCalificacion.setText( construirEstrellas( nuevaCalificacion ) );
                ventanaPrincipal.restauranteActualizado( );
            }
            else
            {
                labCalificacion.setText( construirEstrellas( calificacionActual ) );
            }
        }
    }

    @Override
    public void mouseMoved( MouseEvent e )
    {
        if( restauranteActual != null )
        {
            int nuevaCalificacion = calcularCalificacion( e.getX( ) );
            labCalificacion.setText( construirEstrellas( nuevaCalificacion ) );
        }
    }

    @Override
    public void mouseExited( MouseEvent e )
    {
        if( restauranteActual != null )
        {
            labCalificacion.setText( construirEstrellas( calificacionActual ) );
        }
    }

    @Override
    public void mouseEntered( MouseEvent e )
    {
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
    public void mouseDragged( MouseEvent e )
    {
    }
}
