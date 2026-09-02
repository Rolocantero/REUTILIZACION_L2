package py.edu.facitec.odonto.componentes.ventana;

import java.awt.EventQueue;

import javax.swing.JDialog;
import java.awt.BorderLayout;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public abstract class BuscadorGenerico extends JDialog {

	private static final long serialVersionUID = 1L;
	private JTextField tBuscador;
	private JTable table;

	

	/**
	 * Create the dialog.
	 */
	public BuscadorGenerico() {
		setBounds(100, 100, 450, 300);
		setLocationRelativeTo(this);
		setModal(true);
		
		setTitle(getTitulo());
		getContentPane().setLayout(new BorderLayout(0, 0));
		
		tBuscador = new JTextField();
		getContentPane().add(tBuscador, BorderLayout.NORTH);
		tBuscador.setColumns(10);
		
		JScrollPane scrollPane = new JScrollPane();
		getContentPane().add(scrollPane, BorderLayout.CENTER);
		
		table = new JTable();
		scrollPane.setViewportView(table);
	}
	
	protected abstract String getTitulo();

	
	//getters
	public JTextField gettBuscador() {
		return tBuscador;
	}

	public JTable getTable() {
		return table;
	}
	

}
