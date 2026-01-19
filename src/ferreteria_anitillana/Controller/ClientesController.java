package ferreteria_anitillana.Controller;

import ferreteria_anitillana.GUI.Cliente.ActualizarCliente;
import ferreteria_anitillana.GUI.Cliente.Clientes;
import ferreteria_anitillana.GUI.Cliente.EliminarCliente;
import ferreteria_anitillana.GUI.Cliente.InsertarCliente;
import ferreteria_anitillana.GUI.Login;
import ferreteria_anitillana.GUI.Principal;
import ferreteria_anitillana.Model.Cliente;
import ferreteria_anitillana.Repository.RepoCliente;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;
import java.util.Optional;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ClientesController implements MouseListener {

    private Login login;
    private Principal principal;
    private Clientes clientes;
    private RepoCliente repoCliente;
    private InsertarCliente insertarCliente;
    private ActualizarCliente actualizarCliente;
    private EliminarCliente eliminarCliente;

    public ClientesController(Login login, Principal principal, Clientes clientes, RepoCliente repoCliente, InsertarCliente insertarCliente, ActualizarCliente actualizarCliente, EliminarCliente eliminarCliente) {
        this.login = login;
        this.principal = principal;
        this.clientes = clientes;
        this.repoCliente = repoCliente;
        this.insertarCliente = insertarCliente;
        this.actualizarCliente = actualizarCliente;
        this.eliminarCliente = eliminarCliente;
        this.clientes.getBtnBuscar().addMouseListener(this);
        this.clientes.getBtnInsertar().addMouseListener(this);
        this.clientes.getBtnActualizar().addMouseListener(this);
        this.clientes.getBtnBorrar().addMouseListener(this);
        this.clientes.getBtnVolver().addMouseListener(this);
        this.clientes.getBtnSalir().addMouseListener(this);
        this.insertarCliente.getBtnInsertarCliente().addMouseListener(this);
        this.insertarCliente.getBtnCancelar().addMouseListener(this);
        this.actualizarCliente.getBtnActualizar().addMouseListener(this);
        this.actualizarCliente.getBtnBuscar().addMouseListener(this);
        this.actualizarCliente.getBtnCancelar().addMouseListener(this);
        this.eliminarCliente.getBtnBuscar().addMouseListener(this);
        this.eliminarCliente.getBtnEliminar().addMouseListener(this);
        this.eliminarCliente.getBtnCancelar().addMouseListener(this);

    }

    @Override
    public void mouseClicked(MouseEvent e) {

        if (e.getSource() == this.clientes.getBtnBuscar()) {
            System.out.println("Buscar id");
            String id = clientes.getTxtIdCliente().getText();
            Cliente cliente = buscarCliente(id);
            if (cliente != null) {
                DefaultTableModel modelo = (DefaultTableModel) clientes.getTablaClientes().getModel();
                modelo.setRowCount(0);
                String[] datos = {cliente.getId_cliente().toString(), cliente.getNombre(), cliente.getDireccion(), cliente.getTelefono()};
                modelo.addRow(datos);
            }
        }
        if (e.getSource() == this.clientes.getBtnInsertar()) {
            System.out.println("Abrir vantana de insertar");
            this.insertarCliente.setVisible(true);
        }
        if (e.getSource() == this.insertarCliente.getBtnInsertarCliente()) {
            System.out.println("Metodo registrar");
            insertarCliente();
            DefaultTableModel modelo = (DefaultTableModel) clientes.getTablaClientes().getModel();
            modelo.setRowCount(0);
        }
        if (e.getSource() == this.clientes.getBtnActualizar()) {
            this.actualizarCliente.setVisible(true);
        }
        if (e.getSource() == this.actualizarCliente.getBtnBuscar()) {
            String id = this.actualizarCliente.getTxtId().getText();
            Cliente cliente = buscarCliente(id);
            if (cliente != null) {
                this.actualizarCliente.getTxtNombre().setText(cliente.getNombre());
                this.actualizarCliente.getTxtDireccion().setText(cliente.getDireccion());
                this.actualizarCliente.getTxtTelefono().setText(cliente.getTelefono());
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro el cliente");
            }
        }
        if (e.getSource() == this.actualizarCliente.getBtnActualizar()) {
            actualizarCliente();
        }
        if (e.getSource() == this.clientes.getBtnBorrar()) {
            this.eliminarCliente.setVisible(true);
        }
        if (e.getSource() == this.eliminarCliente.getBtnBuscar()) {
            String id = this.eliminarCliente.getTxtId().getText();
            Cliente cliente = buscarCliente(id);
            if (cliente != null) {
                this.eliminarCliente.getTxtNombre().setText(cliente.getNombre());
                this.eliminarCliente.getTxtDireccion().setText(cliente.getDireccion());
                this.eliminarCliente.getTxtTelefono().setText(cliente.getTelefono());
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro el cliente");
            }
        }
        if (e.getSource() == this.eliminarCliente.getBtnEliminar()) {
            eliminarCliente();
        }
        if (e.getSource() == this.clientes.getBtnVolver()) {
            this.clientes.dispose();
            this.principal.setVisible(true);
        }
        if (e.getSource() == this.clientes.getBtnSalir()) {
            int res = JOptionPane.showConfirmDialog(null, "Seguro que quiere salir?", "AVISO", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (res == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
        if (e.getSource() == this.insertarCliente.getBtnCancelar()) {
            this.insertarCliente.dispose();
        }
        if (e.getSource() == this.actualizarCliente.getBtnCancelar()) {
            this.actualizarCliente.dispose();
        }
        if (e.getSource() == this.eliminarCliente.getBtnCancelar()) {
            this.eliminarCliente.dispose();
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
        List<Cliente> clientes = repoCliente.mostrarTodo();
        DefaultTableModel modelo = (DefaultTableModel) this.clientes.getTablaClientes().getModel();
        modelo.setRowCount(0);
        for (Cliente c : clientes) {
            String[] datos = {c.getId_cliente().toString(), c.getNombre(), c.getDireccion(), c.getTelefono()};
            modelo.addRow(datos);
        }
    }

    public Cliente buscarCliente(String id) {

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese le id del cliente");
            return null;
        } else {
            Optional<Cliente> cliente = repoCliente.buscarId(Integer.parseInt(id));
            if (cliente.isPresent()) {
                return cliente.get();
            } else {
                JOptionPane.showMessageDialog(null, "NO se encontor el cliente");
                return null;

            }
        }
    }

    public void insertarCliente() {
        String nombre = this.insertarCliente.getTxtNombre().getText();
        String direccion = this.insertarCliente.getTxtDireccion().getText();
        String telefono = this.insertarCliente.getTxtTelefono().getText();

        if (nombre.isEmpty() || direccion.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese todos los campos", "AVISO", JOptionPane.ERROR_MESSAGE);
        } else {
            Cliente cliente = repoCliente.guardar(new Cliente(0, nombre, direccion, telefono));
            if (cliente != null) {
                this.insertarCliente.dispose();

                List<Cliente> clientes = repoCliente.mostrarTodo();
                DefaultTableModel modelo = (DefaultTableModel) this.clientes.getTablaClientes().getModel();
                modelo.setRowCount(0);
                for (Cliente c : clientes) {
                    String[] datos = {c.getId_cliente().toString(), c.getNombre(), c.getDireccion(), c.getTelefono()};
                    modelo.addRow(datos);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Error en la insercion", "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        }

    }

    public void actualizarCliente() {
        String id = this.actualizarCliente.getTxtId().getText();
        String nombre = this.actualizarCliente.getTxtNombre().getText();
        String direccion = this.actualizarCliente.getTxtDireccion().getText();
        String telefono = this.actualizarCliente.getTxtTelefono().getText();

        if (id.isEmpty() || nombre.isEmpty() || direccion.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese todos los campos", "AVISO", JOptionPane.ERROR_MESSAGE);
        } else {
            Cliente cliente = repoCliente.actualizar(Integer.parseInt(id), new Cliente(Integer.parseInt(id), nombre, direccion, telefono));
            if (cliente != null) {
                JOptionPane.showMessageDialog(null, "Actualizacion realizada");
                this.actualizarCliente.dispose();
                mostrarTodo();
            } else {
                JOptionPane.showMessageDialog(null, "Error al actualizar", "ERrror", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void eliminarCliente() {
        try {
            String id = this.eliminarCliente.getTxtId().getText();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingrese todos los campos", "AVISO", JOptionPane.ERROR_MESSAGE);
            } else {
                boolean eliminado = repoCliente.eliminar(Integer.parseInt(id));
                if (eliminado) {
                    JOptionPane.showMessageDialog(null, "Cliente eliminado");
                    this.eliminarCliente.dispose();
                    mostrarTodo();
                } else {
                    JOptionPane.showMessageDialog(null, "No se pudo eliminar");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}
