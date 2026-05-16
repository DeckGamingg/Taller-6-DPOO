package uniandes.dpoo.swing.interfaz.principal;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class PanelBotones extends JPanel implements ActionListener
{
    /**
     * El comando para el botón para crear un nuevo restaurante
     */
    private static final String NUEVO = "nuevo";

    /**
     * El comando para editar el restaurante seleccionado
     */
    private static final String EDITAR = "editar";

    /**
     * El comando para eliminar el restaurante seleccionado
     */
    private static final String ELIMINAR = "eliminar";

    /**
     * El comando para el botón para ver todos los restaurantes en el mapa
     */
    private static final String VER = "ver";

    private JButton butNuevo;
    private JButton butEditar;
    private JButton butEliminar;
    private JButton butVerTodos;
    private VentanaPrincipal ventanaPrincipal;

    public PanelBotones( VentanaPrincipal ventanaPrincipal )
    {
        this.ventanaPrincipal = ventanaPrincipal;

        setLayout( new FlowLayout( ) );

        // Agrega el botón para crear un nuevo restaurante
        butNuevo = new JButton( "Nuevo" );
        butNuevo.setActionCommand( NUEVO );
        butNuevo.addActionListener( this );
        add( butNuevo );

        // Agrega el botón para editar el restaurante seleccionado
        butEditar = new JButton( "Editar" );
        butEditar.setActionCommand( EDITAR );
        butEditar.addActionListener( this );
        add( butEditar );

        // Agrega el botón para eliminar el restaurante seleccionado
        butEliminar = new JButton( "Eliminar" );
        butEliminar.setActionCommand( ELIMINAR );
        butEliminar.addActionListener( this );
        add( butEliminar );

        // Agrega el botón para ver todos los restaurantes
        butVerTodos = new JButton( "Ver todos" );
        butVerTodos.setActionCommand( VER );
        butVerTodos.addActionListener( this );
        add( butVerTodos );
    }

    @Override
    public void actionPerformed( ActionEvent e )
    {
        String comando = e.getActionCommand( );
        if( comando.equals( NUEVO ) )
        {
            ventanaPrincipal.mostrarVetanaNuevoRestaurante( );
        }
        else if( comando.equals( EDITAR ) )
        {
            ventanaPrincipal.editarRestauranteSeleccionado( );
        }
        else if( comando.equals( ELIMINAR ) )
        {
            ventanaPrincipal.eliminarRestauranteSeleccionado( );
        }
        else if( comando.equals( VER ) )
        {
            ventanaPrincipal.mostrarVentanaMapa( );
        }
    }
}
