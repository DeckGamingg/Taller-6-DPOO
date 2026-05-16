package uniandes.dpoo.swing.interfaz.principal;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import uniandes.dpoo.swing.interfaz.agregar.VentanaAgregarRestaurante;
import uniandes.dpoo.swing.interfaz.mapa.VentanaMapa;
import uniandes.dpoo.swing.mundo.Diario;
import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class VentanaPrincipal extends JFrame
{
    /**
     * Es una referencia al diario en el que se registran las visitas a los restaurantes
     */
    private Diario mundo;

    /**
     * El panel con los botones para crear un nuevo restaurante o para ver el mapa de restaurantes
     */
    private PanelBotones pBotones;

    /**
     * El panel donde se muestran los detalles del restaurante seleccionado actualmente
     */
    private PanelDetallesRestaurante pDetalles;

    /**
     * El panel donde se muestra la lista de restaurantes
     */
    private PanelLista pLista;

    /**
     * Una referencia a la ventana del mapa, si ya se abrió alguna vez
     */
    private VentanaMapa ventanaMapa;

    /**
     * Una referencia a la ventana donde se agregan restaurantes, si ya se abrió alguna vez
     */
    private VentanaAgregarRestaurante ventanaAgregar;

    public VentanaPrincipal( Diario elDiario )
    {
        this.mundo = elDiario;
        setLayout( new BorderLayout( ) );

        // Configura los componentes de la ventana
        pBotones = new PanelBotones( this );
        add( pBotones, BorderLayout.NORTH );

        pLista = new PanelLista( this );
        add( pLista, BorderLayout.CENTER );

        pDetalles = new PanelDetallesRestaurante( this );
        add( pDetalles, BorderLayout.SOUTH );

        // Actualiza los restaurantes que se muestran
        actualizarRestaurantes( );

        // Termina de configurar la ventana
        setTitle( "Restaurantes" );
        setDefaultCloseOperation( EXIT_ON_CLOSE );
        setSize( 440, 620 );
        setLocationRelativeTo( null );
        setVisible( true );
    }

    /**
     * Abre la ventana para agregar un nuevo restaurante, si no está abierta ya
     */
    public void mostrarVetanaNuevoRestaurante( )
    {
        if( ventanaAgregar == null || !ventanaAgregar.isVisible( ) )
        {
            ventanaAgregar = new VentanaAgregarRestaurante( this );
            ventanaAgregar.setVisible( true );
        }
    }

    /**
     * Abre la ventana para mostrar el mapa de restaurante, si no está abierta ya
     */
    public void mostrarVentanaMapa( )
    {
        if( ventanaMapa == null || !ventanaMapa.isVisible( ) )
        {
            ventanaMapa = new VentanaMapa( this, mundo.getRestaurantes( true ) );
            ventanaMapa.setVisible( true );
        }
    }

    /**
     * Agrega un nuevo restaurante al diario y actualiza la información que se muestra
     * @param nombre El nombre del nuevo restaurante
     * @param calificacion La calificación del nuevo restaurante
     * @param x La coordenada X del nuevo restaurante
     * @param y La coordenada Y del nuevo restaurante
     * @param visitado Indica si el nuevo restaurante ya fue visitado o no
     */
    public void agregarRestaurante( String nombre, int calificacion, int x, int y, boolean visitado )
    {
        Restaurante nuevo = new Restaurante( nombre, calificacion, x, y, visitado );
        mundo.agregarRestaurante( nuevo );
        actualizarRestaurantes( );
        pLista.seleccionarRestaurante( nuevo );
        pDetalles.actualizarRestaurante( nuevo );

        restauranteActualizado( );
    }

    /**
     * Edita el nombre, la calificación y el estado de visitado del restaurante seleccionado.
     */
    public void editarRestauranteSeleccionado( )
    {
        Restaurante seleccionado = pLista.getRestauranteSeleccionado( );

        if( seleccionado == null )
        {
            JOptionPane.showMessageDialog( this, "Debe seleccionar un restaurante para editarlo.", "Sin selección", JOptionPane.WARNING_MESSAGE );
        }
        else
        {
            JTextField txtNombre = new JTextField( seleccionado.getNombre( ), 15 );
            JComboBox<String> cbbCalificacion = new JComboBox<String>( );
            cbbCalificacion.addItem( "1" );
            cbbCalificacion.addItem( "2" );
            cbbCalificacion.addItem( "3" );
            cbbCalificacion.addItem( "4" );
            cbbCalificacion.addItem( "5" );
            cbbCalificacion.setSelectedItem( String.valueOf( seleccionado.getCalificacion( ) ) );

            JCheckBox chkVisitado = new JCheckBox( "Visitado" );
            chkVisitado.setSelected( seleccionado.isVisitado( ) );

            JPanel panel = new JPanel( new GridLayout( 3, 2, 5, 5 ) );
            panel.add( new JLabel( "Nombre:" ) );
            panel.add( txtNombre );
            panel.add( new JLabel( "Calificación:" ) );
            panel.add( cbbCalificacion );
            panel.add( new JLabel( "Estado:" ) );
            panel.add( chkVisitado );

            int respuesta = JOptionPane.showConfirmDialog( this, panel, "Editar restaurante", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE );

            if( respuesta == JOptionPane.OK_OPTION )
            {
                String nombre = txtNombre.getText( );

                if( nombre == null || nombre.trim( ).length( ) == 0 )
                {
                    JOptionPane.showMessageDialog( this, "El nombre no puede quedar vacío.", "Dato faltante", JOptionPane.WARNING_MESSAGE );
                }
                else
                {
                    seleccionado.setNombre( nombre.trim( ) );
                    seleccionado.setCalificacion( Integer.parseInt( ( String )cbbCalificacion.getSelectedItem( ) ) );
                    seleccionado.setVisitado( chkVisitado.isSelected( ) );

                    actualizarRestaurantes( );
                    pLista.seleccionarRestaurante( seleccionado );
                    pDetalles.actualizarRestaurante( seleccionado );
                    restauranteActualizado( );
                }
            }
        }
    }

    /**
     * Elimina el restaurante que esté seleccionado actualmente.
     */
    public void eliminarRestauranteSeleccionado( )
    {
        Restaurante seleccionado = pLista.getRestauranteSeleccionado( );

        if( seleccionado == null )
        {
            JOptionPane.showMessageDialog( this, "Debe seleccionar un restaurante para eliminarlo.", "Sin selección", JOptionPane.WARNING_MESSAGE );
        }
        else
        {
            int respuesta = JOptionPane.showConfirmDialog( this, "¿Seguro que desea eliminar el restaurante " + seleccionado.getNombre( ) + "?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION );

            if( respuesta == JOptionPane.YES_OPTION )
            {
                mundo.eliminarRestaurante( seleccionado );
                actualizarRestaurantes( );
                restauranteActualizado( );
            }
        }
    }

    /**
     * Retorna una lista de los restaurantes.
     *
     * Si se quieren todos los restaurantes, 'completos' debe ser verdadero. De lo contrario, se retornan sólo los visitados.
     * @param completos Indica si se quieren todos los restaurantes o solo los ya visitados.
     * @return
     */
    public List<Restaurante> getRestaurantes( boolean completos )
    {
        return mundo.getRestaurantes( completos );
    }

    /**
     * Actualiza los restaurantes que se muestran en la lista y el restaurante seleccionado del cual se muestran los detalles
     */
    private void actualizarRestaurantes( )
    {
        List<Restaurante> todos = this.mundo.getRestaurantes( true );
        pLista.actualizarRestaurantes( todos );

        if( todos.size( ) > 0 )
        {
            Restaurante primero = todos.get( 0 );
            pLista.seleccionarRestaurante( primero );
            pDetalles.actualizarRestaurante( primero );
        }
        else
        {
            pDetalles.actualizarRestaurante( null );
        }
    }

    /**
     * Cambia el restaurante actualmente seleccionado (y mostrado) por el que se pasa por parámetro
     * @param seleccionado
     */
    public void cambiarRestauranteSeleccionado( Restaurante seleccionado )
    {
        pDetalles.actualizarRestaurante( seleccionado );
    }

    /**
     * Se llama cuando se modifica algún dato del restaurante seleccionado desde la interfaz.
     * Por ahora se usa para refrescar el mapa si está abierto.
     */
    public void restauranteActualizado( )
    {
        if( ventanaMapa != null && ventanaMapa.isVisible( ) )
        {
            ventanaMapa.actualizarRestaurantes( );
        }
    }

    /**
     * Inicia la aplicación, creando un conjunto básico de restaurantes y luego creando la interfaz de la aplicación
     * @param args
     */
    public static void main( String[] args )
    {
        Diario elDiario = new Diario( );
        elDiario.agregarRestaurante( new Restaurante( "Pita Pan", 4, 30, 30, true ) );
        elDiario.agregarRestaurante( new Restaurante( "Lord of the Wings", 5, 170, 210, true ) );
        elDiario.agregarRestaurante( new Restaurante( "Nacho Business", 2, 350, 170, false ) );
        elDiario.agregarRestaurante( new Restaurante( "Thai Tanic", 1, 110, 100, false ) );
        elDiario.agregarRestaurante( new Restaurante( "Planet of the Creppes", 3, 400, 400, true ) );

        new VentanaPrincipal( elDiario );
    }

}
