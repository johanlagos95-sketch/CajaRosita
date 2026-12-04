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

public class Ejercicio02 implements ActionListener {

	private JFrame frmTienda;
	private JLabel lblNewLabel;
	private JTextField txtImporte;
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
					Ejercicio02 window = new Ejercicio02();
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
	public Ejercicio02() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmTienda = new JFrame();
		frmTienda.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Usuario\\Desktop\\CIBERTEC\\INT. ALGORITMIA\\863471.png"));
		frmTienda.setTitle("Vendedor");
		frmTienda.setBounds(100, 100, 450, 300);
		frmTienda.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTienda.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Importe");
		lblNewLabel.setBounds(10, 10, 60, 12);
		frmTienda.getContentPane().add(lblNewLabel);
		
		txtImporte = 
				new JTextField();
		txtImporte.setBounds(118, 7, 96, 18);
		frmTienda.getContentPane().add(txtImporte);
		txtImporte.setColumns(10);
		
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
	double importe, sueldoBruto, comision, descuentoAFP, sueldoNeto;

	
	
	protected void do_btnProcesar_actionPerformed(ActionEvent e) {
		
		obtenerImporte();
		obtenerSueldoBruto();
		obtenerDescuentoAFP();
		obtenerSueldoNeto();
		imprimir();
		
	}
	
	void imprimir() {
		textArea.setText("SALIDA DE RESULTADOS\n\n");
		textArea.append("Comisión : " + comision + "\n");
		textArea.append("Sueldo bruto : " + sueldoBruto + "\n");
		textArea.append("Descuento : " + descuentoAFP + "\n");
		textArea.append("Sueldo neto : " + sueldoNeto);
	}
	
	void obtenerSueldoNeto() {
		sueldoNeto = sueldoBruto - descuentoAFP;
		
	}
	
	void obtenerDescuentoAFP() {
		descuentoAFP = sueldoBruto * 0.10;
	}
	
	void obtenerSueldoBruto() {
		double sueldoBasico, comision;
		
		sueldoBasico = 1200.0;
		comision = importe * 0.08;
		
		sueldoBruto = sueldoBasico + comision;
	}
	
	void obtenerImporte() {
		importe = Double.parseDouble(txtImporte.getText());
	}
	protected void do_btnBorrar_actionPerformed(ActionEvent e) {		
		txtImporte.setText("");
		textArea.setText("");
		txtImporte.requestFocus();
		
	}
}
