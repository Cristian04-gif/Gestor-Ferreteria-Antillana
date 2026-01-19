package ferreteria_anitillana;

import ferreteria_anitillana.Controller.LoginContorller;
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

public class Ferreteria_Anitillana {

    public static void main(String[] args) throws ClassNotFoundException {
        Login login = new Login();
        login.setVisible(true);
        RepoUsuario repoUsuario = new RepoUsuario();
        Principal principal = new Principal();
        RepoCliente repoCliente = new RepoCliente();
        Clientes clientes = new Clientes();
        InsertarCliente insertarCliente = new InsertarCliente();
        ActualizarCliente actualizarCliente = new ActualizarCliente();
        EliminarCliente eliminarCliente = new EliminarCliente();
        
        Productos productos = new Productos();
        RepoCategoriaProducto repoCategoriaProducto = new RepoCategoriaProducto();
        RepoProducto repoProducto = new RepoProducto(repoCategoriaProducto);
        AdministracionProductos administracionProductos = new AdministracionProductos();
        
        Ventas ventas = new Ventas();
        RepoVenta repoVenta = new RepoVenta(repoCliente, repoProducto);
        RegistrarVenta registrarVenta = new RegistrarVenta();
        //Login login = new Login();
        //login.setVisible(true);

        Almacens almacens = new Almacens();
        RepoAlmacen repoAlmacen = new RepoAlmacen(repoProducto);
        LoginContorller contorller = new LoginContorller(login, repoUsuario, principal, clientes, productos, ventas, repoCliente, insertarCliente, actualizarCliente, eliminarCliente, repoCategoriaProducto, repoProducto, repoVenta, administracionProductos, registrarVenta, almacens, repoAlmacen);
   }

}
