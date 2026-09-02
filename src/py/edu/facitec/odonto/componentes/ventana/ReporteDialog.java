package py.edu.facitec.odonto.componentes.ventana;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public abstract class ReporteDialog extends JDialog {

    protected JPanel panelFiltros;

    private JTable tabla;

    protected JButton btnProcesar;
    protected JButton btnImprimir;
    protected JButton btnCerrar;

    public ReporteDialog(String titulo) {

        setTitle(titulo);
        setModal(true);

        setSize(800, 500);
        setLocationRelativeTo(getOwner());
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        getContentPane().setLayout(new BorderLayout(10, 10));

        // FILTROS
        panelFiltros = new JPanel();
        panelFiltros.setLayout(null);
        panelFiltros.setPreferredSize(
                new Dimension(800, 100)
        );

        getContentPane().add(
                panelFiltros,
                BorderLayout.NORTH
        );

        // TABLA
        tabla = new JTable();
        tabla.setAutoCreateRowSorter(true);
        tabla.setFillsViewportHeight(true);

        JScrollPane scrollPane =
                new JScrollPane(tabla);

        getContentPane().add(
                scrollPane,
                BorderLayout.CENTER
        );

        // BOTONES
        btnProcesar = new JButton("Procesar");
        btnImprimir = new JButton("Imprimir");
        btnCerrar = new JButton("Cerrar");

        btnImprimir.setEnabled(false);

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        panelBotones.add(btnProcesar);
        panelBotones.add(btnImprimir);
        panelBotones.add(btnCerrar);

        getContentPane().add(
                panelBotones,
                BorderLayout.SOUTH
        );

        // EVENTOS
        btnProcesar.addActionListener(e -> {
            procesar();

            btnImprimir.setEnabled(
                    tabla.getRowCount() > 0
            );
        });

        btnImprimir.addActionListener(
                e -> imprimir()
        );

        btnCerrar.addActionListener(
                e -> dispose()
        );
    }

    public JTable getTabla() {
        return tabla;
    }

    protected abstract void procesar();

    protected abstract void imprimir();
}