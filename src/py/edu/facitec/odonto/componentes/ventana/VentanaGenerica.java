package py.edu.facitec.odonto.componentes.ventana;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import java.awt.SystemColor;



public abstract class VentanaGenerica extends JDialog {

	private static final long serialVersionUID = 1L;

	private JTable table;
	public JTable getTable() {
		return table;
	}

	

	private JTextField tBuscador;
	private JPanel panelFormulario;
	private py.edu.facitec.odonto.componentes.botones.toolbar.MiToolbar miToolbar;

	//getter and setter
	public JTextField gettBuscador() {
		return tBuscador;
	}


	public py.edu.facitec.odonto.componentes.botones.toolbar.MiToolbar getMiToolbar() {
		return miToolbar;
	}


	public JPanel getPanelFormulario() {
		return panelFormulario;
	}
	//getter para los titulos y formularios 
	protected abstract String getTitulo();
	protected abstract String getTituloFormulario();
	
	/**
	 * Create the dialog.
	 */
	public VentanaGenerica() {
		setFont(new Font("Dialog", Font.PLAIN, 14));
		setTitle(getTitulo());
		setBackground(Color.BLACK);
	
		
		//para el tamaño de ventana
		setBounds(100, 100, 1024, 720);
		//para centrar la ventana en pantalla
		setLocationRelativeTo(null);
		//evita que la ventana pierda el foco (para que no se esconda el jdialog)
		setModal(true);
		
		getContentPane().setLayout(null);
		
		panelFormulario = new JPanel();
		panelFormulario.setBackground(Color.LIGHT_GRAY);
		panelFormulario.setBorder(new TitledBorder(null, getTituloFormulario(), TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panelFormulario.setBounds(10, 11, 613, 462);
		getContentPane().add(panelFormulario);
		panelFormulario.setLayout(null);
		
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(633, 11, 365, 462);
		getContentPane().add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		table.setBackground(Color.LIGHT_GRAY);
		
		JLabel lblBuscar = new JLabel("Buscar");
		lblBuscar.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblBuscar.setBounds(633, 530, 70, 20);
		getContentPane().add(lblBuscar);
		
		tBuscador = new JTextField();
		tBuscador.setBounds(693, 518, 305, 52);
		getContentPane().add(tBuscador);
		tBuscador.setColumns(10);
		
		miToolbar = new py.edu.facitec.odonto.componentes.botones.toolbar.MiToolbar();
		miToolbar.setBounds(10, 503, 602, 82);
		getContentPane().add(miToolbar);

		// Fuerza repintado correcto al abrir (necesario con null layout + componentes externos como TimePicker)
		getContentPane().revalidate();
		getContentPane().repaint();
	}
}
