package ferreteria_anitillana.Controller;

import ferreteria_anitillana.GUI.Almacen.Almacens;
import ferreteria_anitillana.GUI.Cliente.ActualizarCliente;
import ferreteria_anitillana.GUI.Cliente.Clientes;
import ferreteria_anitillana.GUI.Cliente.EliminarCliente;
import ferreteria_anitillana.GUI.Cliente.InsertarCliente;
import ferreteria_anitillana.GUI.Login;
import ferreteria_anitillana.GUI.Principal;
import ferreteria_anitillana.GUI.Producto.AdministracionProductos;
import ferreteria_anitillana.GUI.Producto.Productos;
import ferreteria_anitillana.GUI.Ventas.RegistrarVenta;
import ferreteria_anitillana.GUI.Ventas.Ventas;
import ferreteria_anitillana.Repository.RepoAlmacen;
import ferreteria_anitillana.Repository.RepoCategoriaProducto;
import ferreteria_anitillana.Repository.RepoCliente;
import ferreteria_anitillana.Repository.RepoProducto;
import ferreteria_anitillana.Repository.RepoUsuario;
import ferreteria_anitillana.Repository.RepoVenta;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JOptionPane;

public class LoginContorller implements MouseListener {
    
    private Login login;
    private RepoUsuario repoUsuario;
    private Principal principal;
    private Clientes clientes;
    private Productos productos;
    private Ventas ventas;
    private RepoCliente repoCliente;
    private InsertarCliente insertarCliente;
    private ActualizarCliente actualizarCliente;
    private EliminarCliente eliminarCliente;
    private RepoCategoriaProducto repoCategoria;
    private RepoProducto repoProducto;
    private RepoVenta repoVenta;
    private AdministracionProductos administracionProductos;
    private RegistrarVenta registrarVenta;
    private Almacens alamcens;
    private RepoAlmacen repoAlmacen;


    public LoginContorller(Login login, RepoUsuario repoUsuario, Principal principal, Clientes clientes, Productos productos, Ventas ventas, RepoCliente repoCliente, InsertarCliente insertarCliente, ActualizarCliente actualizarCliente, EliminarCliente eliminarCliente, RepoCategoriaProducto repoCategoria, RepoProducto repoProducto, RepoVenta repoVenta, AdministracionProductos administracionProductos, RegistrarVenta registrarVenta, Almacens alamcens, RepoAlmacen repoAlmacen) {
        this.login = login;
        this.repoUsuario = repoUsuario;
        this.principal = principal;
        this.clientes = clientes;
        this.productos = productos;
        this.ventas = ventas;
        this.repoCliente = repoCliente;
        this.insertarCliente = insertarCliente;
        this.actualizarCliente = actualizarCliente;
        this.eliminarCliente = eliminarCliente;
        this.repoCategoria = repoCategoria;
        this.repoProducto = repoProducto;
        this.repoVenta = repoVenta;
        this.administracionProductos = administracionProductos;
        this.registrarVenta = registrarVenta;
        this.alamcens = alamcens;
        this.repoAlmacen = repoAlmacen;
        this.login.getBtnLogin().addMouseListener(this);
        this.principal.getBtnClientes().addMouseListener(this);
        this.principal.getBtnProductos().addMouseListener(this);
        this.principal.getBtnVentas().addMouseListener(this);
        this.principal.getBtnVolver().addMouseListener(this);
        this.principal.getBtnSalir().addMouseListener(this);
        this.principal.getBtnAlmacen().addMouseListener(this);
    }
  
    
    
    
    @Override
    public void mouseClicked(MouseEvent e) {
        String user = login.getTxtUser().getText();
        String password = new String(login.getTxtPassword().getPassword());
        try {
            boolean sesion = repoUsuario.iniciarSesion(user, password);
            if (sesion) {
                login.dispose();
                
                this.principal.setVisible(true);
                if (this.principal.getBtnClientes() == e.getSource()) {
                    this.principal.dispose();
                    this.clientes.setVisible(true);
                    ClientesController clientesController = new ClientesController(login, principal, clientes, repoCliente, insertarCliente, actualizarCliente, eliminarCliente);
                }
                if (e.getSource() == this.principal.getBtnProductos()) {
                    this.principal.dispose();
                    this.productos.setVisible(true);
                    ProductosController productosController = new ProductosController(login, principal, productos, administracionProductos, repoCategoria, repoProducto);
                }
                if (e.getSource()== this.principal.getBtnVolver()) {
                    this.principal.dispose();
                    this.login.setVisible(true);
                }
                if (e.getSource() == this.principal.getBtnSalir()) {
                    int res = JOptionPane.showConfirmDialog(null, "Seguro que quiere salir?", "AVISO",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
                    if (res == JOptionPane.YES_OPTION) {
                        System.exit(0);
                    }
                }
                if (e.getSource() == this.principal.getBtnVentas()) {
                    this.principal.dispose();
                    this.ventas.setVisible(true);
                    VentasController ventasController = new VentasController(login, principal, repoVenta, repoCliente, repoCategoria, repoProducto, ventas, registrarVenta);
                }
                if (e.getSource() == this.principal.getBtnAlmacen()) {
                    this.principal.dispose();
                    this.alamcens.setVisible(true);
                    AlmacenController almacenController = new AlmacenController(login, principal, repoProducto, alamcens, repoAlmacen);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Error Credenciales incorrectas", "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        } catch (ClassNotFoundException ex) {
            System.getLogger(LoginContorller.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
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
    
}
