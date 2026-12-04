package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Ejercicio01 implements ActionListener {

	private JFrame frmTienda;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JTextField txtPrecio;
	private JTextField txtCantidad;
	private JButton btnProcesar;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio01 window = new Ejercicio01();
					window.frmTienda.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio01() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmTienda = new JFrame();
		frmTienda.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Usuario\\Desktop\\CIBERTEC\\INT. ALGORITMIA\\863471.png"));
		frmTienda.setTitle("Tienda");
		frmTienda.setBounds(100, 100, 450, 300);
		frmTienda.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTienda.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Precio");
		lblNewLabel.setBounds(10, 10, 60, 12);
		frmTienda.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(10, 32, 60, 12);
		frmTienda.getContentPane().add(lblNewLabel_1);
		
		txtPrecio = new JTextField();
		txtPrecio.setBounds(118, 7, 96, 18);
		frmTienda.getContentPane().add(txtPrecio);
		txtPrecio.setColumns(10);
		
		txtCantidad = new JTextField();
		txtCantidad.setBounds(118, 29, 96, 18);
		frmTienda.getContentPane().add(txtCantidad);
		txtCantidad.setColumns(10);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(312, 6, 89, 20);
		frmTienda.getContentPane().add(btnProcesar);
		
		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(312, 28, 89, 20);
		frmTienda.getContentPane().add(btnBorrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 72, 416, 181);
		frmTienda.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBorrar) {
			do_btnBorrar_actionPerformed(e);
		}
		if (e.getSource() == btnProcesar) {
			do_btnProcesar_actionPerformed(e);
		}
	}
	
	// Variables Globales
		double precio, importeCompra, importeDescuento, importePagar;
		int cantidad;
	
	
	protected void do_btnProcesar_actionPerformed(ActionEvent e) {
		
		obtenerDatosPantalla();
		obtenerImporteCompra();
		obtenerImporteDescuento();
		obtenerImportePagar();
		imprimir();
		
	}
	
	void imprimir() {
		textArea.setText("SALIDA DE RESULTADOS\n\n");
		textArea.append("Importe compra " + importeCompra + "\n");
		textArea.append("Importe descuento " + importeDescuento + "\n");
		textArea.append("Importe pagar " + importePagar);
	}
	
	void obtenerImportePagar() {
		importePagar = importeCompra - importeDescuento;
	}
	
	void obtenerImporteDescuento() {
		importeDescuento = importeCompra * 0.10;
	}
	
	void obtenerImporteCompra() {
		importeCompra = precio * cantidad;
	}	
	
	void obtenerDatosPantalla() {
		precio = Double.parseDouble(txtPrecio.getText());
		cantidad = Integer.parseInt(txtCantidad.getText());
	}
	
	protected void do_btnBorrar_actionPerformed(ActionEvent e) {
		txtCantidad.setText("");
		txtPrecio.setText("");
		textArea.setText("");
		txtPrecio.requestFocus();
		
	}
}
