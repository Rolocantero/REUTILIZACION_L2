package py.edu.facitec.odonto.componentes.botones.toolbar;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JToolBar;
import py.edu.facitec.odonto.componentes.botones.Miboton;
import py.edu.facitec.odonto.componentes.interfaces.AccionesABM;
import java.awt.SystemColor;


public class MiToolbar extends JToolBar {
	private Miboton mbtNuevo;
	private Miboton mbtnModificar;
	private Miboton mbtnEliminar;
	private Miboton mbtnSalir;
	private Miboton mbtnGuardar;
	private Miboton mbtnCancelar;



	//estiramos desde la interfaz accionesABM
	private AccionesABM acciones;
	//creamos el setter para acciones
	public void setAcciones(AccionesABM acciones) {
		this.acciones = acciones;
	}



	public MiToolbar() {

		setFloatable(false);

		setBackground(Color.DARK_GRAY);

		mbtNuevo = new Miboton();
		mbtNuevo.setFont(new Font("Sitka Subheading", Font.PLAIN, 15));
		mbtNuevo.setForeground(Color.BLACK);
		mbtNuevo.setBackground(SystemColor.inactiveCaption);
		mbtNuevo.setText("Nuevo");
		add(mbtNuevo);

		mbtnModificar = new Miboton();
		mbtnModificar.setFont(new Font("Sitka Subheading", Font.PLAIN, 15));
		mbtnModificar.setForeground(Color.BLACK);
		mbtnModificar.setBackground(SystemColor.inactiveCaption);
		mbtnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		mbtnModificar.setText("Modificar");
		add(mbtnModificar);

		mbtnEliminar = new Miboton();
		mbtnEliminar.setFont(new Font("Sitka Subheading", Font.PLAIN, 15));
		mbtnEliminar.setForeground(Color.BLACK);
		mbtnEliminar.setBackground(SystemColor.inactiveCaption);
		mbtnEliminar.setText("Eliminar");
		add(mbtnEliminar);

		mbtnGuardar = new Miboton();
		mbtnGuardar.setFont(new Font("Sitka Subheading", Font.PLAIN, 15));
		mbtnGuardar.setForeground(Color.BLACK);
		mbtnGuardar.setBackground(SystemColor.inactiveCaption);
		mbtnGuardar.setText("Guardar");
		add(mbtnGuardar);

		mbtnCancelar = new Miboton();
		mbtnCancelar.setFont(new Font("Sitka Subheading", Font.PLAIN, 15));
		mbtnCancelar.setForeground(Color.BLACK);
		mbtnCancelar.setBackground(SystemColor.inactiveCaption);
		mbtnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		mbtnCancelar.setText("Cancelar");
		add(mbtnCancelar);
		
				mbtnSalir = new Miboton();
				mbtnSalir.setFont(new Font("Sitka Subheading", Font.PLAIN, 15));
				mbtnSalir.setForeground(Color.BLACK);
				mbtnSalir.setBackground(SystemColor.inactiveCaption);
				mbtnSalir.setText("Salir");
				add(mbtnSalir);


		//llamar al metodo setUpEvents
		setUpEvents();


	}

	//estado inicial para los botones
	public void estadoInicial(boolean esInicial) {
	//botones habilitados si es inicial
		mbtNuevo.setEnabled(esInicial);
		mbtnModificar.setEnabled(esInicial);
		mbtnEliminar.setEnabled(esInicial);
		mbtnSalir.setEnabled(esInicial);
		
		
	//botones deshabilitados es inicial
		mbtnGuardar.setEnabled(! esInicial);
		mbtnCancelar.setEnabled(! esInicial);
	}
	
	
//segun a que boton apretemos llama a cada accion
	private void setUpEvents() {
		mbtNuevo.addActionListener(e -> acciones.nuevo());
		mbtnModificar.addActionListener(e -> acciones.modificar());
		mbtnEliminar.addActionListener(e -> acciones.eliminar());
		mbtnGuardar.addActionListener(e -> acciones.guardar());
		mbtnCancelar.addActionListener(e -> acciones.cancelar());
		mbtnSalir.addActionListener(e -> acciones.salir());
	}

}
