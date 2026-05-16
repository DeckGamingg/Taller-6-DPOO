package uniandes.dpoo.swing.interfaz.principal;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelDetallesRestaurante extends JPanel implements ActionListener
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

    public PanelDetallesRestaurante( VentanaPrincipal ventanaPrincipal )
    {
        this.ventanaPrincipal = ventanaPrincipal;
        this.actualizando = false;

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

    @Override
    public void actionPerformed( ActionEvent e )
    {
        if( !actualizando && restauranteActual != null )
        {
            restauranteActual.setVisitado( chkVisitado.isSelected( ) );
            ventanaPrincipal.restauranteActualizado( );
        }
    }
}
