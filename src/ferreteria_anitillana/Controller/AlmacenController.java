package ferreteria_anitillana.Controller;

import ferreteria_anitillana.GUI.Almacen.Almacens;
import ferreteria_anitillana.GUI.Login;
import ferreteria_anitillana.GUI.Principal;
import ferreteria_anitillana.Model.Almacen;
import ferreteria_anitillana.Model.Producto;
import ferreteria_anitillana.Repository.RepoAlmacen;
import ferreteria_anitillana.Repository.RepoProducto;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class AlmacenController implements MouseListener {
    
    private Login login;
    private Principal principal;
    private RepoProducto repoProducto;
    private Almacens almacen;
    private RepoAlmacen repoAlmacen;
    
    public AlmacenController(Login login, Principal principal, RepoProducto repoProducto, Almacens almacen, RepoAlmacen repoAlmacen) {
        this.login = login;
        this.principal = principal;
        this.repoProducto = repoProducto;
        this.almacen = almacen;
        this.repoAlmacen = repoAlmacen;
        this.almacen.getBtnBuscar1().addMouseListener(this);
        this.almacen.getBtnMovimiento().addMouseListener(this);
        this.almacen.getBtnSalir().addMouseListener(this);
        this.almacen.getBtnFecha().addMouseListener(this);
        this.almacen.getBtnVolver().addMouseListener(this);
        this.almacen.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                mostrarTodo();
            }
        });
    }
    
    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == this.almacen.getBtnBuscar1()) {
            buscarArticulo();
        }
        if (this.almacen.getBtnMovimiento().isSelected()) {
            ordenarMovimiento();
            this.almacen.getBtnFecha().setSelected(false);
        }
        if (this.almacen.getBtnFecha().isSelected()) {
            ordenarFecha();
            this.almacen.getBtnMovimiento().setSelected(false);
        }
        if (e.getSource() == this.almacen.getBtnVolver()) {
            this.almacen.dispose();
            this.principal.setVisible(true);
        }
        if (e.getSource() == this.almacen.getBtnSalir()) {
            int res = JOptionPane.showConfirmDialog(null, "Seguro que quiere salir?", "AVISO", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (res == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }
    
    @Override
    public void mousePressed(MouseEvent e) {
    }
    
    @Override
    public void mouseReleased(MouseEvent e) {
    }
    
    @Override
    public void mouseEntered(MouseEvent e) {
    }
    
    @Override
    public void mouseExited(MouseEvent e) {
    }
    
    public void mostrarTodo() {
        List<Almacen> almacens = repoAlmacen.mostrarTodo();
        
        DefaultTableModel model = (DefaultTableModel) this.almacen.getTablaAlmacen().getModel();
        model.setRowCount(0);
        for (Almacen almacen : almacens) {
            String[] datos = {almacen.getId_movimiento().toString(),
                almacen.getProductos().getNombre(),
                almacen.getMoviento().name(),
                almacen.getCantidad().toString(),
                almacen.getFecha_movimiento().toString()};
            model.addRow(datos);
        }
    }
    
    public void buscarArticulo() {
        String producto = this.almacen.getTxtBuscarArticulo().getText();
        if (producto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el nombre del articulo", "AVISO", JOptionPane.WARNING_MESSAGE);
        } else {
            List<Almacen> almacens = repoAlmacen.buscarAlmacensProductos(producto);
            DefaultTableModel model = (DefaultTableModel) this.almacen.getTablaAlmacen().getModel();
            model.setRowCount(0);
            for (Almacen almacen : almacens) {
                String[] datos = {almacen.getId_movimiento().toString(),
                    almacen.getProductos().getNombre(),
                    almacen.getMoviento().name(),
                    almacen.getCantidad().toString(),
                    almacen.getFecha_movimiento().toString()};
                model.addRow(datos);
            }
        }
    }
    
    public void ordenarMovimiento() {
        List<Almacen> almacens = repoAlmacen.ordenarporEntrada();
        DefaultTableModel model = (DefaultTableModel) this.almacen.getTablaAlmacen().getModel();
        model.setRowCount(0);
        for (Almacen almacen : almacens) {
            String[] datos = {almacen.getId_movimiento().toString(),
                almacen.getProductos().getNombre(),
                almacen.getMoviento().name(),
                almacen.getCantidad().toString(),
                almacen.getFecha_movimiento().toString()};
            model.addRow(datos);
        }
    }

    public void ordenarFecha() {
        List<Almacen> almacens = repoAlmacen.ordenarFecha();
        DefaultTableModel model = (DefaultTableModel) this.almacen.getTablaAlmacen().getModel();
        model.setRowCount(0);
        for (Almacen almacen : almacens) {
            String[] datos = {almacen.getId_movimiento().toString(),
                almacen.getProductos().getNombre(),
                almacen.getMoviento().name(),
                almacen.getCantidad().toString(),
                almacen.getFecha_movimiento().toString()};
            model.addRow(datos);
        }
    }
}
