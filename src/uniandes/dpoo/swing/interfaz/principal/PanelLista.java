package uniandes.dpoo.swing.interfaz.principal;

import java.awt.BorderLayout;
import java.awt.Font;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelLista extends JPanel implements ListSelectionListener
{
    /**
     * El widget donde se muestra la lista de restaurantes
     */
    private JList<Restaurante> listaDeRestaurantes;

    /**
     * El modelo de datos que se muestra en la lista de restaurantes
     */
    private DefaultListModel<Restaurante> dataModel;

    /**
     * La ventana principal que contiene a este panel
     */
    private VentanaPrincipal ventanaPrincipal;

    /**
     * Sirve para evitar eventos mientras se refresca la lista
     */
    private boolean actualizandoLista;

    public PanelLista( VentanaPrincipal ventanaPrincipal )
    {
        this.ventanaPrincipal = ventanaPrincipal;
        this.actualizandoLista = false;
        setBorder( BorderFactory.createCompoundBorder( new TitledBorder( "Restaurantes" ), BorderFactory.createEmptyBorder( 4, 4, 4, 4 ) ) );
        setLayout( new BorderLayout( ) );

        // Crea la lista con un modelo de datos en el que puede haber sólo restaurantes
        dataModel = new DefaultListModel<Restaurante>( );
        listaDeRestaurantes = new JList<Restaurante>( dataModel );
        listaDeRestaurantes.setSelectionMode( ListSelectionModel.SINGLE_SELECTION );
        listaDeRestaurantes.setFont( new Font( "SansSerif", Font.PLAIN, 14 ) );
        listaDeRestaurantes.setFixedCellHeight( 24 );
        listaDeRestaurantes.addListSelectionListener( this );

        // Crear un panel con barras de desplazamiento para la lista
        JScrollPane scroll = new JScrollPane( listaDeRestaurantes );
        scroll.setHorizontalScrollBarPolicy( JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED );
        scroll.setVerticalScrollBarPolicy( JScrollPane.VERTICAL_SCROLLBAR_ALWAYS );

        add( scroll );
    }

    /**
     * Actualiza la lista de restaurantes que se muestran en la lista.
     *
     * Para esto, lo que se modifica es el model (y no el JList)
     * @param restaurantes
     */
    public void actualizarRestaurantes( List<Restaurante> restaurantes )
    {
        actualizandoLista = true;
        dataModel.clear( );

        for( Restaurante q : restaurantes )
        {
            dataModel.addElement( q );
        }

        actualizandoLista = false;
        listaDeRestaurantes.repaint( );
    }

    @Override
    public void valueChanged( ListSelectionEvent e )
    {
        if( !actualizandoLista && !e.getValueIsAdjusting( ) )
        {
            // Revisa cuál es el restaurante seleccionado actualmente
            Restaurante seleccionado = listaDeRestaurantes.getSelectedValue( );

            // Le envía la ventana principal el restaurante seleccionado para que se actualice el resto de la interfaz
            this.ventanaPrincipal.cambiarRestauranteSeleccionado( seleccionado );
        }
    }

    /**
     * Cambia el restaurante seleccionado en la lista
     * @param restaurante
     */
    public void seleccionarRestaurante( Restaurante restaurante )
    {
        listaDeRestaurantes.setSelectedValue( restaurante, true );
    }

    /**
     * Retorna el restaurante que está seleccionado actualmente.
     * @return el restaurante seleccionado o null si no hay selección
     */
    public Restaurante getRestauranteSeleccionado( )
    {
        return listaDeRestaurantes.getSelectedValue( );
    }

}
