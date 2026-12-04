package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class Ejercicio03 implements ActionListener {

	private JFrame frmTienda;
	private JLabel lblNewLabel;
	private JTextField txtCantidad;
	private JButton btnProcesar;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;
	private JLabel lblNewLabel_1;
	private JComboBox cbModelo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio03 window = new Ejercicio03();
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
	public Ejercicio03() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmTienda = new JFrame();
		frmTienda.setTitle("Vendedor");
		frmTienda.setBounds(100, 100, 450, 300);
		frmTienda.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTienda.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Cantidad");
		lblNewLabel.setBounds(10, 40, 72, 12);
		frmTienda.getContentPane().add(lblNewLabel);
		
		txtCantidad = new JTextField();
		txtCantidad.setBounds(94, 37, 96, 18);
		frmTienda.getContentPane().add(txtCantidad);
		txtCantidad.setColumns(10);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(330, 6, 96, 20);
		frmTienda.getContentPane().add(btnProcesar);
		
		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(330, 28, 96, 20);
		frmTienda.getContentPane().add(btnBorrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 66, 416, 187);
		frmTienda.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		lblNewLabel_1 = new JLabel("Modelo");
		lblNewLabel_1.setBounds(12, 10, 56, 16);
		frmTienda.getContentPane().add(lblNewLabel_1);
		
		cbModelo = new JComboBox();
		cbModelo.setModel(new DefaultComboBoxModel(new String[] {"Sherman", "Faguo", "Aldo", "Suburban"}));
		cbModelo.setBounds(94, 6, 96, 24);
		frmTienda.getContentPane().add(cbModelo);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBorrar) {
			do_btnBorrar_actionPerformed(e);
		}
		if (e.getSource() == btnProcesar) {
			do_btnProcesar_actionPerformed(e);
		}
	}

	protected void do_btnProcesar_actionPerformed(ActionEvent e) {
		
		// Declaracion de variables
		int modelo, cantidad;
		double precio, importeCompra, importeDescuento, importePagar;
		String obsequio;
		
		// Ingreso de datos
		modelo = cbModelo.getSelectedIndex();
		cantidad = Integer.parseInt(txtCantidad.getText());
		
		// Proceso de calculo
		precio = obtenerPrecio(modelo);
		importeCompra = obtenerImporteCompra(cantidad, precio);
		importeDescuento = obtenerImporteDescuento(cantidad, importeCompra);
		importePagar = obtenerImportePagar(importeCompra, importeDescuento);
		obsequio = obtenerRegalo(importePagar);
		
		// Salida de resultados
		imprimir(importeCompra, importeDescuento, importePagar, obsequio);
		
	}
	
	void imprimir(double importeCompra, double importeDescuento,
			double importePagar, String obsequio) {
	
		textArea.setText("SALIDA DE RESULTADOS\n\n");
		textArea.append("Importe compra : " + importeCompra + "\n");
		textArea.append("Importe descuento : " + importeDescuento + "\n");
		textArea.append("Importe pagar : " + importePagar + "\n");
		textArea.append("Obsequio : " + obsequio);
	}
	
	String obtenerRegalo(double importePagar) {
		
		String obsequio;
		
		if(importePagar >= 300) {
			obsequio = "Termo";
		} else if(importePagar >= 150) {
			obsequio = "Llavero";
		} else {
			obsequio = "Nada";
		}
		
		return obsequio;
		
	}
	
	double obtenerImportePagar(double importeCompra, double importeDescuento) {
		return importeCompra - importeDescuento;
	}
	
	double obtenerImporteDescuento(int cantidad, double importeCompra) {
		
		double importeDescuento;
		
		if(cantidad >= 3) {
			importeDescuento = importeCompra * 0.10;
		} else {
			importeDescuento = 0;
		}
		
		return importeDescuento;		
		
	}
	
	double obtenerImporteCompra(int cantidad, double precio) {
		return cantidad * precio;
	}
	
	double obtenerPrecio(int posicion) {
		double precio;
		
		if(posicion==0) {
			precio = 120;
		} else if(posicion==1) {
			precio = 95;
		} else if(posicion==2) {
			precio = 150;
		} else {
			precio = 80;
		}
		
		return precio;
	}
	
	
	protected void do_btnBorrar_actionPerformed(ActionEvent e) {		
		cbModelo.setSelectedIndex(0);
		txtCantidad.setText("");
		textArea.setText("");
		cbModelo.requestFocus();
	}
}