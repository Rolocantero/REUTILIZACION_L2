package py.edu.facitec.odonto.componentes.botones;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JButton;

public class Miboton extends JButton{
	
private ImageIcon icono;
	
	public Miboton() {
		setFont(new Font("Sitka Subheading", Font.PLAIN, 25));
		setText("SisOdonto...");
		setForeground(Color.DARK_GRAY);
		setBackground(new Color(0, 102, 0));
		
		setMaximumSize(new Dimension(100,80));
		setPreferredSize(new Dimension(100,80));
		
		setHorizontalTextPosition(CENTER);
		setVerticalTextPosition(BOTTOM);
	}	
	
	// setText le agrega texto al boton //
	@Override
	public void setText(String text) {
		//esta linea hace que le asigne el icono a cada cuadro 
		if (icono == null ) {
			setNombreIcono(text.toLowerCase());
		}
	    super.setText(text);
	    
	}
	
	
	
	public void setNombreIcono(String nombreIcono) {
		try {
			URL url = Miboton.class.getResource("/img/" + nombreIcono + ".png");
			icono = new ImageIcon( url );
			this.setIcon(icono);
			
			
		} catch (Exception e) {
		}
	}
}
