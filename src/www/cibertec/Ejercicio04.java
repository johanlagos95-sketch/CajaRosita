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

public class Ejercicio04 implements ActionListener {

	private JFrame frmTienda;
	private JLabel lblNewLabel;
	private JTextField txtCantidad;
	private JButton btnProcesar;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;
	private JLabel lblNewLabel_1;
	private JComboBox cbMarca;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio04 window = new Ejercicio04();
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
	public Ejercicio04() {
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
		
		btnBorrar = new JButton("Limpiar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(330, 28, 96, 20);
		frmTienda.getContentPane().add(btnBorrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 66, 416, 187);
		frmTienda.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		lblNewLabel_1 = new JLabel("Marca");
		lblNewLabel_1.setBounds(12, 10, 56, 16);
		frmTienda.getContentPane().add(lblNewLabel_1);
		
		cbMarca = new JComboBox();
		cbMarca.setModel(new DefaultComboBoxModel(new String[] {"Standford", "Alpha", "Justus", "Loro"}));
		cbMarca.setBounds(94, 6, 96, 24);
		frmTienda.getContentPane().add(cbMarca);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBorrar) {
			do_btnBorrar_actionPerformed(e);
		}
		if (e.getSource() == btnProcesar) {
			do_btnProcesar_actionPerformed(e);
		}
	}

	/*
	Imprimir el importe de compra, importe de descuento,
	el importe a pagar y regalo.
	
	Standford = 6.50
	Alpha = 5.00
	Justus = 4.50
	Loro = 3.50
	
	Importe de compra = precio * cantidad
	Importe de descuento = Si compró mas de 20 unidades, 
	se aplica un descuento del 18% del importe de compra
	Importe a pagar = importe de compra - importe de descuento
	Regalo = Si la persona obtuvo un importe a pagar mayor de 500 soles
	entonces obtendrá una pelota por cada producto adquirido. 
	Caso contrario, solo 1 pelota.
	*/
	
	protected void do_btnProcesar_actionPerformed(ActionEvent e) {
		
		// Declaracion de variables
		int marca, cantidad, pelotas;
		double importeCompra, importeDescuento, importePagar, precio;
		
		// Ingreso de datos
		marca = cbMarca.getSelectedIndex();
		cantidad = Integer.parseInt(txtCantidad.getText());
		
		// Proceso de calcula
		precio = obtenerPrecio(marca);
		importeCompra = obtenerImporteCompra(cantidad, precio);
		importeDescuento = obtenerImporteDescuento(cantidad, importeCompra);
		importePagar = obtenerImportePagar(importeCompra, importeDescuento);
		pelotas = obtenerCantidadPelotas(cantidad, importePagar);
		
		// Salida de resultados
		imprimir(pelotas, importeCompra, importeDescuento, importePagar);
	}

	void imprimir(int pelotas, double importeCompra, double importeDescuento, double importePagar) {
		textArea.setText("SALIDA DE RESULTADO\n\n");
		textArea.append("Importe compra : " + importeCompra + "\n");
		textArea.append("Importe descuento : " + importeDescuento + "\n");
		textArea.append("Importe pagar : " + importePagar + "\n");
		textArea.append("Cantidad de pelotas : " + pelotas);
	}

	int obtenerCantidadPelotas(int cantidad, double importePagar) {
		int pelotas;
		if(importePagar > 500) {
			pelotas = cantidad;
		} else {
			pelotas = 1;
		}
		return pelotas;
	}

	double obtenerImportePagar(double importeCompra, double importeDescuento) {
		return importeCompra - importeDescuento;
	}

	double obtenerImporteDescuento(int cantidad, double importeCompra) {
		double importeDescuento;
		if(cantidad > 20) {
			importeDescuento = importeCompra * 0.10;
		} else {
			importeDescuento = 0;
		}
		return importeDescuento;
	}

	double obtenerImporteCompra(int cantidad, double precio) {
		return precio * cantidad;
	}
	
	double obtenerPrecio(int posicion) {
		
		double precio;
		
		if(posicion == 0) {
			precio = 6.50;
		} else if(posicion == 1) {
			precio = 5.00;
		} else if(posicion == 2) {
			precio = 4.50;
		} else {
			precio = 3.50;
		}
		
		return precio;
		
	}
		
	protected void do_btnBorrar_actionPerformed(ActionEvent e) {		
		cbMarca.setSelectedIndex(0);
		txtCantidad.setText("");
		textArea.setText("");
		cbMarca.requestFocus();
	}
}