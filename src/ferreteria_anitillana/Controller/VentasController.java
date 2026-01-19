package ferreteria_anitillana.Controller;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import ferreteria_anitillana.GUI.Login;
import ferreteria_anitillana.GUI.Principal;
import ferreteria_anitillana.GUI.Ventas.RegistrarVenta;
import ferreteria_anitillana.GUI.Ventas.Ventas;
import ferreteria_anitillana.Model.Categoria;
import ferreteria_anitillana.Model.DetalleVenta;
import ferreteria_anitillana.Model.Producto;
import ferreteria_anitillana.Model.Venta;
import ferreteria_anitillana.Model.Cliente;
import ferreteria_anitillana.Repository.RepoCategoriaProducto;
import ferreteria_anitillana.Repository.RepoCliente;
import ferreteria_anitillana.Repository.RepoProducto;
import ferreteria_anitillana.Repository.RepoVenta;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VentasController implements MouseListener {
    
    private Login login;
    private Principal principal;
    private RepoVenta repoVenta;
    private RepoCliente repoCliente;
    private RepoCategoriaProducto repoCategoriaProducto;
    private RepoProducto repoProducto;
    private Ventas venta;
    private RegistrarVenta registrarVenta;
    
    public VentasController(Login login, Principal principal, RepoVenta repoVenta, RepoCliente repoCliente, RepoCategoriaProducto repoCategoriaProducto, RepoProducto repoProducto, Ventas venta, RegistrarVenta registrarVenta) {
        this.login = login;
        this.principal = principal;
        this.repoVenta = repoVenta;
        this.repoCliente = repoCliente;
        this.repoCategoriaProducto = repoCategoriaProducto;
        this.repoProducto = repoProducto;
        this.venta = venta;
        this.registrarVenta = registrarVenta;
        this.venta.getBtnBuscar().addMouseListener(this);
        this.venta.getBtnFacturas().addMouseListener(this);
        this.venta.getBtnSalir().addMouseListener(this);
        this.venta.getBtnVolver().addMouseListener(this);
        this.venta.getBtnActualizar().addMouseListener(this);
        this.venta.getBtnRegistrarVenta().addMouseListener(this);
        this.venta.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                mostrarTodo();
            }
        });
        this.registrarVenta.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                categorias();
                mostrarTodosProductos();
            }
        });
        this.registrarVenta.getBtnBuscarCategoria().addMouseListener(this);
        this.registrarVenta.getBtnBuscarCliente().addMouseListener(this);
        this.registrarVenta.getBtnVenta().addMouseListener(this);
        this.registrarVenta.getTablaProductos().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                agregarProductoLista();
            }
        });
    }
    
    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == this.venta.getBtnSalir()) {
            int res = JOptionPane.showConfirmDialog(null, "Seguro que quiere salir?", "AVISO", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (res == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
        if (e.getSource() == this.venta.getBtnVolver()) {
            this.venta.dispose();
            this.principal.setVisible(true);
        }
        if (e.getSource() == this.venta.getBtnBuscar()) {
            String cliente = this.venta.getTxtCliente().getText();
            String factura = this.venta.getTxtIdventa().getText();
            if (!cliente.isEmpty()) {
                buscarXNombre();
                this.venta.getTxtCliente().setText("");
                this.venta.getTxtIdventa().setText("");
            }
            if (!factura.isEmpty()) {
                buscarIdDetalle();
                this.venta.getTxtCliente().setText("");
                this.venta.getTxtIdventa().setText("");
            }
        }
        if (e.getSource() == this.venta.getBtnActualizar()) {
            mostrarTodo();
        }
        if (e.getSource() == this.venta.getBtnFacturas()) {
            exportarFactura();
        }
        if (e.getSource() == this.venta.getBtnRegistrarVenta()) {
            this.registrarVenta.setVisible(true);
        }
        if (e.getSource() == this.registrarVenta.getBtnBuscarCategoria()) {
            try {
                buscarProductoCategoria();
            } catch (ClassNotFoundException ex) {
                System.getLogger(VentasController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
        if (e.getSource() == this.registrarVenta.getBtnBuscarCliente()) {
            buscarCliente();
        }
        if (e.getSource() == this.registrarVenta.getBtnVenta()) {
            try {
                registrarVenta();
            } catch (ClassNotFoundException ex) {
                System.getLogger(VentasController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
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
        List<DetalleVenta> detalleVentas = repoVenta.mostrarDetalles();
        DefaultTableModel modelo = (DefaultTableModel) this.venta.getTablaVentas().getModel();
        modelo.setRowCount(0);
        for (DetalleVenta detalleVenta : detalleVentas) {
            BigDecimal precioProducto = new BigDecimal(detalleVenta.getCantidad());
            BigDecimal subtotal = detalleVenta.getProducto().getPrecio().multiply(precioProducto);
            
            String[] datos = {detalleVenta.getId_detalle_venta().toString(),
                detalleVenta.getVenta().getClientes().getNombre(),
                detalleVenta.getCantidad().toString(),
                detalleVenta.getProducto().getNombre(),
                detalleVenta.getProducto().getPrecio().toString(),
                subtotal.toString(),
                detalleVenta.getVenta().getFecha_venta().toString()};
            modelo.addRow(datos);
        }
        
    }
    
    public void buscarXNombre() {
        String nombreCliente = this.venta.getTxtCliente().getText();
        if (nombreCliente.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el nombre del cliente");
        } else {
            List<DetalleVenta> detalleVentas = repoVenta.buscarDetallesXCliente(nombreCliente);
            DefaultTableModel modelo = (DefaultTableModel) this.venta.getTablaVentas().getModel();
            modelo.setRowCount(0);
            for (DetalleVenta detalleVenta : detalleVentas) {
                BigDecimal precioProducto = new BigDecimal(detalleVenta.getCantidad());
                BigDecimal subtotal = detalleVenta.getProducto().getPrecio().multiply(precioProducto);
                
                String[] datos = {detalleVenta.getId_detalle_venta().toString(),
                    detalleVenta.getVenta().getClientes().getNombre(),
                    detalleVenta.getCantidad().toString(),
                    detalleVenta.getProducto().getNombre(),
                    detalleVenta.getProducto().getPrecio().toString(),
                    subtotal.toString(),
                    detalleVenta.getVenta().getFecha_venta().toString()};
                modelo.addRow(datos);
            }
        }
    }
    
    public void buscarIdDetalle() {
        String factura = this.venta.getTxtIdventa().getText();
        if (factura.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el id de factura");
        } else {
            List<DetalleVenta> detalleVentas = repoVenta.mostrarDetallesXVenta(Integer.parseInt(factura));
            DefaultTableModel modelo = (DefaultTableModel) this.venta.getTablaVentas().getModel();
            modelo.setRowCount(0);
            for (DetalleVenta detalleVenta : detalleVentas) {
                BigDecimal precioProducto = new BigDecimal(detalleVenta.getCantidad());
                BigDecimal subtotal = detalleVenta.getProducto().getPrecio().multiply(precioProducto);
                
                String[] datos = {detalleVenta.getId_detalle_venta().toString(),
                    detalleVenta.getVenta().getClientes().getNombre(),
                    detalleVenta.getCantidad().toString(),
                    detalleVenta.getProducto().getNombre(),
                    detalleVenta.getProducto().getPrecio().toString(),
                    subtotal.toString(),
                    detalleVenta.getVenta().getFecha_venta().toString()};
                modelo.addRow(datos);
            }
        }
    }
    
    public void exportarFactura() {
        Document documento = new Document(PageSize.LETTER);
        
        try {
            String rutaArchivo = "C:/Users/Casa/Documents/NetBeansProjects/Ferreteria_Antillana/src/Facturas/FACTURA AL CONTADO.pdf";
            PdfWriter.getInstance(documento, new FileOutputStream(rutaArchivo));
            documento.open();
            
            try {
                Image logo = Image.getInstance("C:/Users/Casa/Documents/NetBeansProjects/Ferreteria_Antillana/src/ferreteria_anitillana/Imgs/logo_pdf.png");
                logo.scaleToFit(100, 100); // Ajustar tamaño (ajustar según necesidad)
                logo.setAlignment(Element.ALIGN_LEFT); // Alineación a la izquierda
                documento.add(logo);
            } catch (IOException e) {
                System.out.println("Error cargando logo: " + e);
            }
            
            Font FuenteEncabezado = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
            Paragraph nombreEmpresa = new Paragraph("Ferretería Antillana S.A.", FuenteEncabezado); // Nombre de la empresa
            nombreEmpresa.setAlignment(Element.ALIGN_LEFT);
            documento.add(nombreEmpresa);
            
            Paragraph direccionEmpresa = new Paragraph("Dirección: Calle Falsa, 123", new Font(Font.FontFamily.HELVETICA, 10));
            direccionEmpresa.setAlignment(Element.ALIGN_LEFT);
            documento.add(direccionEmpresa);
            
            Paragraph telefonoEmpresa = new Paragraph("Teléfono: 123 456 7890", new Font(Font.FontFamily.HELVETICA, 10));
            telefonoEmpresa.setAlignment(Element.ALIGN_LEFT);
            documento.add(telefonoEmpresa);
            
            documento.add(new Paragraph("\n"));
            
            Font tituloFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
            Paragraph titulo = new Paragraph("FACTURA DE CONTADO", tituloFont);
            titulo.setAlignment(Paragraph.ALIGN_CENTER);
            documento.add(titulo);
            
            documento.add(new Paragraph("\n"));
            
            PdfPTable tablaPdf = new PdfPTable(7);
            
            Font fuenteEncabezados = new Font(Font.FontFamily.HELVETICA, 8, Font.BOLD);
            
            tablaPdf.addCell(new PdfPCell(new Phrase("FACTURA NO.", fuenteEncabezados)));
            tablaPdf.addCell(new PdfPCell(new Phrase("CLIENTE", fuenteEncabezados)));
            tablaPdf.addCell(new PdfPCell(new Phrase("CANTIDAD", fuenteEncabezados)));
            tablaPdf.addCell(new PdfPCell(new Phrase("ARTICULOS", fuenteEncabezados)));
            tablaPdf.addCell(new PdfPCell(new Phrase("PRECIO UNIDAD", fuenteEncabezados)));
            tablaPdf.addCell(new PdfPCell(new Phrase("PRECIO TOTAL", fuenteEncabezados)));
            tablaPdf.addCell(new PdfPCell(new Phrase("FECHA", fuenteEncabezados)));
            
            DefaultTableModel modelo = (DefaultTableModel) this.venta.getTablaVentas().getModel();
            
            for (int i = 0; i < modelo.getRowCount(); i++) {
                tablaPdf.addCell(modelo.getValueAt(i, 0).toString());
                tablaPdf.addCell(modelo.getValueAt(i, 1).toString());
                tablaPdf.addCell(modelo.getValueAt(i, 2).toString());
                tablaPdf.addCell(modelo.getValueAt(i, 3).toString());
                tablaPdf.addCell(modelo.getValueAt(i, 4).toString());
                tablaPdf.addCell(modelo.getValueAt(i, 5).toString());
                tablaPdf.addCell(modelo.getValueAt(i, 6).toString());
            }
            
            documento.add(tablaPdf);
            
            documento.close();
            
            JOptionPane.showMessageDialog(null, "FACTURA GENERADA CORRECTAMENTE", "RESULTADO",
                    JOptionPane.INFORMATION_MESSAGE);
            
        } catch (DocumentException | FileNotFoundException e) {
            System.out.println("error" + e);
            JOptionPane.showMessageDialog(null, "ERROR GENERANDO FACTURA", "ERROR",
                    JOptionPane.ERROR_MESSAGE);
        }
        
    }
    
    public void categorias() {
        List<Categoria> categorias = repoCategoriaProducto.mostrarTodo();
        this.registrarVenta.getComboCategoria().addItem("Todos");
        for (Categoria categoria : categorias) {
            this.registrarVenta.getComboCategoria().addItem(categoria.getNombre_categoria());
        }
    }
    
    public void mostrarTodosProductos() {
        List<Producto> productos = repoProducto.mostrarTodo();
        DefaultTableModel modelo = (DefaultTableModel) this.registrarVenta.getTablaProductos().getModel();
        modelo.setRowCount(0);
        for (Producto producto : productos) {
            String[] datos = {producto.getId_producto().toString(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio().toString()};
            modelo.addRow(datos);
        }
    }
    
    public void buscarProductoCategoria() throws ClassNotFoundException {
        String categoria = this.registrarVenta.getComboCategoria().getSelectedItem().toString();
        if (categoria.equals("Todos")) {
            mostrarTodosProductos();
        } else {
            List<Producto> productos = repoProducto.buscarXCategoria(categoria);
            DefaultTableModel modelo = (DefaultTableModel) this.registrarVenta.getTablaProductos().getModel();
            modelo.setRowCount(0);
            for (Producto producto : productos) {
                String[] datos = {producto.getId_producto().toString(),
                    producto.getNombre(),
                    producto.getDescripcion(),
                    producto.getPrecio().toString()};
                modelo.addRow(datos);
            }
        }
    }
    
    public void buscarCliente() {
        String id = this.registrarVenta.getTxtIdCliente().getText();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el id", "AVISO", JOptionPane.WARNING_MESSAGE);
        } else {
            Cliente cliente = repoCliente.buscarId(Integer.parseInt(id)).orElseThrow();
            this.registrarVenta.getTxtNombreCiente().setText(cliente.getNombre());
            this.registrarVenta.getTxtCiente().setText(cliente.getNombre());
        }
    }
    DefaultListModel<String> modelo = new DefaultListModel<>();
    
    public void agregarProductoLista() {
        
        int fila = this.registrarVenta.getFilaSeleccionada();
        if (fila >= 0) {
            int id = Integer.parseInt((String) this.registrarVenta.getValorFila(fila, 0));
            String nombre = this.registrarVenta.getValorFila(fila, 1).toString();
            double precio = Double.parseDouble(
                    this.registrarVenta.getValorFila(fila, 3).toString()
            );
            
            int cantidad = 1;
            String nuevaFilaLista = "ID: " + id + " | Nombre: " + nombre + " | Precio: " + precio + " | Cantidad: " + cantidad;
            boolean existe = false;
            
            if (modelo.size() == 0) {
                modelo.addElement(nuevaFilaLista);
                this.registrarVenta.getListaProductos().setModel(modelo);
            } else {
                for (int i = 0; i < modelo.size(); i++) {
                    String valor = modelo.getElementAt(i);
                    if (valor.startsWith("ID: " + id + " | Nombre: " + nombre + " | Precio: " + precio)) {
                        cantidad++;
                        nuevaFilaLista = "ID: " + id + " | Nombre: " + nombre + " | Precio: " + precio + " | Cantidad: " + cantidad;
                        modelo.set(i, nuevaFilaLista);
                        existe = true;
                        break;
                    }
                }
                if (!existe) {
                    modelo.addElement(nuevaFilaLista);
                    this.registrarVenta.getListaProductos().setModel(modelo);
                    
                }
                
            }
        }
    }
    
    public void registrarVenta() throws ClassNotFoundException {
        String idCliente = this.registrarVenta.getTxtIdCliente().getText();
        Cliente cliente = repoCliente.buscarId(Integer.parseInt(idCliente)).orElseThrow();
        List<DetalleVenta> detalleVentas = new ArrayList<>();
        
        DefaultListModel<String> modeloR = (DefaultListModel<String>) this.registrarVenta.getListaProductos().getModel();
        for (int i = 0; i < modeloR.size(); i++) {
            String valor = modeloR.getElementAt(i);
            String id = valor.substring(0, 5);
            String[] dato = id.split(": ");
            Producto producto = repoProducto.buscarId(Integer.parseInt(dato[1])).orElseThrow();
            
            int indexCantidad = valor.indexOf("Cantidad");
            int cantCatacteres = valor.length();
            String cantidad = valor.substring(indexCantidad, cantCatacteres);
            String[] datoCantidad = cantidad.split(": ");
            detalleVentas.add(new DetalleVenta(0, null, producto, Integer.parseInt(datoCantidad[1]), producto.getPrecio()));
        }
        LocalDate localDate = LocalDate.now();
        Instant instant = localDate.atStartOfDay(ZoneId.systemDefault()).toInstant();
        Date date = Date.from(instant);
        
        Venta venta = new Venta(Integer.MIN_VALUE, cliente, date, null, detalleVentas);
        
        Venta ventaGuardada = repoVenta.compras(venta);
        if (ventaGuardada != null) {
            JOptionPane.showMessageDialog(null, "Venta registrada");
        } else {
            JOptionPane.showMessageDialog(null, "Error: NO se pudo registrar");
        }
        
    }
}
