package gui;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class V1 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNewLabel;
	private JButton btnInventario;
	private JButton btnRegisP;
	private JButton btnHistorial;
	private JButton btnRegisV;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					V1 frame = new V1();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public V1() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblNewLabel = new JLabel("RESTAURANTE 'X'");
		lblNewLabel.setBounds(83, 12, 165, 17);
		contentPane.add(lblNewLabel);
		
		btnInventario = new JButton("Inventario");
		btnInventario.addActionListener(this);
		btnInventario.setBounds(35, 48, 199, 27);
		contentPane.add(btnInventario);
		
		btnRegisP = new JButton("Registro de productos");
		btnRegisP.setBounds(35, 92, 199, 27);
		contentPane.add(btnRegisP);
		
		btnHistorial = new JButton("Historial de Ingresos");
		btnHistorial.setBounds(35, 137, 199, 27);
		contentPane.add(btnHistorial);
		
		btnRegisV = new JButton("Registro de ventas");
		btnRegisV.setBounds(35, 186, 199, 27);
		contentPane.add(btnRegisV);

	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnInventario) {
			do_btnInventario_actionPerformed(e);
		}
	}
	protected void do_btnInventario_actionPerformed(ActionEvent e) {
		
	}
}
