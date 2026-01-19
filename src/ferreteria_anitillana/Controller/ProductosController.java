package ferreteria_anitillana.Controller;

import ferreteria_anitillana.GUI.Login;
import ferreteria_anitillana.GUI.Principal;
import ferreteria_anitillana.GUI.Producto.AdministracionProductos;
import ferreteria_anitillana.GUI.Producto.Productos;
import ferreteria_anitillana.Model.Categoria;
import ferreteria_anitillana.Model.Producto;
import ferreteria_anitillana.Repository.RepoCategoriaProducto;
import ferreteria_anitillana.Repository.RepoProducto;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ProductosController implements MouseListener {

    private Login login;
    private Principal principal;
    private Productos productos;
    private AdministracionProductos administracionProductos;
    private RepoCategoriaProducto repoCategoriaProducto;
    private RepoProducto repoProducto;

    public ProductosController(Login login, Principal principal, Productos productos, AdministracionProductos administracionProductos, RepoCategoriaProducto repoCategoriaProducto, RepoProducto repoProducto) {
        this.login = login;
        this.principal = principal;
        this.productos = productos;
        this.administracionProductos = administracionProductos;
        this.repoCategoriaProducto = repoCategoriaProducto;
        this.repoProducto = repoProducto;
        this.productos.getBtnBuscar().addMouseListener(this);
        this.productos.getBtnAdministrar().addMouseListener(this);
        this.productos.getBtnSalir().addMouseListener(this);
        this.productos.getBtnVolver().addMouseListener(this);
        this.administracionProductos.getBtnBuscar().addMouseListener(this);
        this.administracionProductos.getBtnInsertar().addMouseListener(this);
        this.administracionProductos.getBtnActualizar().addMouseListener(this);
        this.administracionProductos.getBtnEliminar().addMouseListener(this);
        this.administracionProductos.getBtnCancelar().addMouseListener(this);
        this.productos.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                categorias();
            }
        });
        this.administracionProductos.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                categoriasAdmin();
            }
        });
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == this.productos.getBtnBuscar()) {
            String id = this.productos.getTxtIdProducto().getText();
            String categoria = this.productos.getComboCategoria().getSelectedItem().toString();
            if (!id.isEmpty()) {
                Producto producto = buscar(id);
                DefaultTableModel modelo = (DefaultTableModel) this.productos.getTablaProductos().getModel();
                modelo.setRowCount(0);
                if (producto != null) {
                    String[] datos = {producto.getId_producto().toString(),
                        producto.getNombre(),
                        producto.getDescripcion(),
                        producto.getPrecio().toString(),
                        producto.getExistencia().toString(),
                        producto.getCategorias().getNombre_categoria(),
                        producto.getFecha_ingreso().toString()};
                    modelo.addRow(datos);
                }
            } else if (!categoria.isEmpty()) {
                try {
                    buscarProductoCategoria();
                } catch (ClassNotFoundException ex) {
                    System.getLogger(ProductosController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }
        }
        if (e.getSource() == this.productos.getBtnAdministrar()) {
            this.administracionProductos.setVisible(true);
        }
        if (e.getSource() == this.administracionProductos.getBtnBuscar()) {
            String id = this.administracionProductos.getTxtId().getText();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingrese el id", "AVISO", JOptionPane.INFORMATION_MESSAGE);
            } else {
                Producto producto = buscar(id);
                this.administracionProductos.getTxtNombre().setText(producto.getNombre());
                this.administracionProductos.getTxtDescripcion().setText(producto.getDescripcion());
                this.administracionProductos.getTxtPrecio().setText(producto.getPrecio().toString());
                this.administracionProductos.getTxtStock().setText(producto.getExistencia().toString());
                this.administracionProductos.getComboCategoria().setSelectedItem(producto.getCategorias().getNombre_categoria());
                this.administracionProductos.getTxtFecha().setText(producto.getFecha_ingreso().toString());
            }
        }
        if (e.getSource() == this.administracionProductos.getBtnInsertar()) {
            try {
                insertarProducto();
            } catch (ParseException ex) {
                System.getLogger(ProductosController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
        if (e.getSource() == this.administracionProductos.getBtnActualizar()) {
            try {
                actualizarProducto();
            } catch (ParseException ex) {
                System.getLogger(ProductosController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
        if (e.getSource() == this.administracionProductos.getBtnEliminar()) {
            elimianarProducto();
        }
        if (e.getSource() == this.administracionProductos.getBtnCancelar()) {
            this.administracionProductos.dispose();
        }
        if (e.getSource() == this.productos.getBtnSalir()) {
            int res = JOptionPane.showConfirmDialog(null, "Seguro que quiere salir?", "AVISO", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (res == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
        if (e.getSource() == this.productos.getBtnVolver()) {
            this.productos.dispose();
            this.principal.setVisible(true  );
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
        List<Producto> productos = repoProducto.mostrarTodo();
        DefaultTableModel modelo = (DefaultTableModel) this.productos.getTablaProductos().getModel();
        modelo.setRowCount(0);
        for (Producto producto : productos) {
            String[] datos = {producto.getId_producto().toString(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio().toString(),
                producto.getExistencia().toString(),
                producto.getCategorias().getNombre_categoria(),
                producto.getFecha_ingreso().toString()};
            modelo.addRow(datos);
        }
    }

    public Producto buscar(String id) {
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el id", "AVISo", JOptionPane.INFORMATION_MESSAGE);
        } else {
            Producto producto = repoProducto.buscarId(Integer.parseInt(id)).orElseThrow();
            return producto;
        }
        return null;
    }

    public void categorias() {
        List<Categoria> categorias = repoCategoriaProducto.mostrarTodo();
        this.productos.getComboCategoria().addItem("Opciones");
        for (Categoria categoria : categorias) {
            this.productos.getComboCategoria().addItem(categoria.getNombre_categoria());
        }
    }

    public void categoriasAdmin() {
        List<Categoria> categorias = repoCategoriaProducto.mostrarTodo();
        this.administracionProductos.getComboCategoria().addItem("Opciones");
        for (Categoria categoria : categorias) {
            this.administracionProductos.getComboCategoria().addItem(categoria.getNombre_categoria());
        }
    }

    public void buscarProductoCategoria() throws ClassNotFoundException {

        String categoria = this.productos.getComboCategoria().getSelectedItem().toString();
        System.out.println("Categoria: " + categoria);
        if (categoria.isEmpty() || categoria.equals("Opciones")) {
            JOptionPane.showMessageDialog(null, "INgrese una categoria");
            mostrarTodo();
        } else {
            List<Producto> productos = repoProducto.buscarXCategoria(categoria);
            DefaultTableModel modelo = (DefaultTableModel) this.productos.getTablaProductos().getModel();
            modelo.setRowCount(0);
            for (Producto producto : productos) {
                String[] datos = {producto.getId_producto().toString(),
                    producto.getNombre(),
                    producto.getDescripcion(),
                    producto.getPrecio().toString(),
                    producto.getExistencia().toString(),
                    producto.getCategorias().getNombre_categoria(),
                    producto.getFecha_ingreso().toString()};
                modelo.addRow(datos);
            }
        }

    }

    public void insertarProducto() throws ParseException {
        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
        String id = "";
        String nombre = this.administracionProductos.getTxtNombre().getText();
        String descripcion = this.administracionProductos.getTxtDescripcion().getText();
        BigDecimal precio = new BigDecimal(this.administracionProductos.getTxtPrecio().getText());
        int stock = Integer.parseInt(this.administracionProductos.getTxtStock().getText());
        String categoriaNombre = this.administracionProductos.getComboCategoria().getSelectedItem().toString();
        String fecha = this.administracionProductos.getTxtFecha().getText();

        if (Integer.parseInt(this.administracionProductos.getTxtId().getText()) != 0) {
            JOptionPane.showMessageDialog(null, "El producto ya existe");
        }
        if (this.administracionProductos.getTxtId().getText().isEmpty()) {
            id = "0";
            if (nombre.isEmpty() || descripcion.isEmpty() || precio.toString().isEmpty() || stock == 0 || stock < 0 || categoriaNombre.isEmpty() || fecha.isEmpty()) {
                JOptionPane.showMessageDialog(null, "ingrese todos los campos para la insersion");
            } else {
                Categoria categoria = repoCategoriaProducto.buscarNombre(categoriaNombre).orElseThrow();
                Producto producto = new Producto(Integer.parseInt(id), nombre, descripcion, precio, stock, categoria, formato.parse(fecha));
                Producto productoGuardado = repoProducto.guardar(producto);
                if (productoGuardado != null) {
                    JOptionPane.showMessageDialog(null, "Producto insertado", "AVISO", JOptionPane.INFORMATION_MESSAGE);
                    mostrarTodo();
                    this.administracionProductos.dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Error en la insersion", "ERROR", JOptionPane.ERROR_MESSAGE);
                }
            }
        }

    }

    public void actualizarProducto() throws ParseException {
        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
        String id = this.administracionProductos.getTxtId().getText();
        String nombre = this.administracionProductos.getTxtNombre().getText();
        String descripcion = this.administracionProductos.getTxtDescripcion().getText();
        BigDecimal precio = new BigDecimal(this.administracionProductos.getTxtPrecio().getText());
        int stock = Integer.parseInt(this.administracionProductos.getTxtStock().getText());
        String categoriaNombre = this.administracionProductos.getComboCategoria().getSelectedItem().toString();
        String fecha = this.administracionProductos.getTxtFecha().getText();

        if (id.isEmpty() || nombre.isEmpty() || descripcion.isEmpty() || precio.toString().isEmpty() || stock == 0 || stock < 0 || categoriaNombre.isEmpty() || fecha.isEmpty()) {
            JOptionPane.showMessageDialog(null, "ingrese todos los campos para la insersion");
        } else {
            Categoria categoria = repoCategoriaProducto.buscarNombre(categoriaNombre).orElseThrow();
            Producto producto = new Producto(Integer.parseInt(id), nombre, descripcion, precio, stock, categoria, formato.parse(fecha));
            Producto productoGuardado = repoProducto.actualizar(Integer.parseInt(id), producto);
            if (productoGuardado != null) {
                JOptionPane.showMessageDialog(null, "Producto actualiza", "Informarcion", JOptionPane.INFORMATION_MESSAGE);
                mostrarTodo();
                this.administracionProductos.dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Error al actualizar", "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void elimianarProducto() {
        String id = this.administracionProductos.getTxtId().getText();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el id");
        } else {
            boolean eliminado = repoProducto.eliminar(Integer.parseInt(id));
            if (eliminado) {
                JOptionPane.showMessageDialog(null, "Producto eliminado");
                mostrarTodo();
                this.administracionProductos.dispose();
            } else {
                JOptionPane.showConfirmDialog(null, "Error al eliminar", "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
