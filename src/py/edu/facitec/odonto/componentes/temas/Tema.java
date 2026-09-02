package py.edu.facitec.odonto.componentes.temas;

import javax.swing.UIManager;

import com.formdev.flatlaf.FlatDarculaLaf;
import com.formdev.flatlaf.FlatIntelliJLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.themes.FlatMacLightLaf;

public class Tema {
	public static void aplicar() {
		
		try {
			UIManager.setLookAndFeel(new FlatLightLaf());
			UIManager.put("Button.arc", 35);
			UIManager.put("TextComponent.arc", 25);
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}

