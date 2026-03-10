import java.awt.EventQueue;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import t8e5.ConnectionSingleton;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;



class ConnectionSingleton {
	private static Connection con;

	public static Connection getConnection() throws SQLException {
		String url = "jdbc:mysql://127.0.0.1:3307/Instituto";
		String user = "alumno";
		String password = "alumno";
		if (con == null || con.isClosed()) {
			con = DriverManager.getConnection(url, user, password);
		}
		return con;
	}
}
public class Prueba {

	private JFrame frame;
	private JTable tableAlumnos;
	private JTable tableMatricula;
	private JTable tableAsignaturas;
	private JTextField txtIdAlumno;
	private JTextField txtnombreAlu;
	private JTextField txtEdad;
	private JTextField txtIdAsig;
	private JTextField txtNombreAsig;
	private JTextField txtHoras;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Prueba window = new Prueba();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Prueba() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 679, 389);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		tableAlumnos = new JTable();
		tableAlumnos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				int index = tableAlumnos.getSelectedRow();
				TableModel model = tableAlumnos.getModel();
				
				txtIdAlumno.setText(model.getValueAt(index, 0).toString());
				txtnombreAlu.setText(model.getValueAt(index, 1).toString());
				txtEdad.setText(model.getValueAt(index, 2).toString());
				
			}
		});
		tableAlumnos.setBounds(26, 42, 187, 135);
		frame.getContentPane().add(tableAlumnos);
		DefaultTableModel model = new DefaultTableModel();
		model.addColumn("IdAlu");
		model.addColumn("NombreAlu");
		model.addColumn("EdadAlu");
		
		try {
			Connection con = ConnectionSingleton.getConnection();
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM Alumno");

			while (rs.next()) {
				Object[] row = new Object[3];
				row[0] = rs.getInt("idAlumno");
				row[1] = rs.getString("Nombrealu");
				row[2] = rs.getInt("Edad");
				model.addRow(row);
			}
			tableAlumnos.setModel(model);
			tableAlumnos.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

			JScrollPane scrollPane = new JScrollPane(tableAlumnos);
			scrollPane.setBounds(24, 42, 185, 140);

			frame.getContentPane().add(scrollPane);
			
			
			rs.close();
			stmt.close();
			con.close();
		} catch (SQLException e) {
			System.err.println(e.getMessage());
			System.err.println(e.getErrorCode());
			e.printStackTrace();
		}
		
		JLabel lblAlumno = new JLabel("ALUMNOS");
		lblAlumno.setBounds(39, 13, 67, 17);
		frame.getContentPane().add(lblAlumno);
		
		tableMatricula = new JTable();
		tableMatricula.setBounds(225, 42, 200, 135);
		frame.getContentPane().add(tableMatricula);
		
		tableAsignaturas = new JTable();
		tableAsignaturas.setBounds(437, 42, 208, 135);
		frame.getContentPane().add(tableAsignaturas);
		
		JLabel lblMatricula = new JLabel("MATRICULA");
		lblMatricula.setBounds(287, 13, 85, 17);
		frame.getContentPane().add(lblMatricula);
		
		JLabel lblAsignaturas = new JLabel("ASIGNATURAS");
		lblAsignaturas.setBounds(500, 13, 109, 17);
		frame.getContentPane().add(lblAsignaturas);
		
		JButton btnGuardarAlu = new JButton("GUARDAR");
		btnGuardarAlu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) { 
				try {
					Connection con = ConnectionSingleton.getConnection();
					
					
					String nombreAlu = txtnombreAlu.getText();
	
					String edad = txtEdad.getText();
					int edadAlu = Integer.parseInt(edad);
			
					PreparedStatement ins_stmt = con.prepareStatement("INSERT INTO Alumno ( Nombrealu, Edad) VALUES ( ?, ?)");
					
					ins_stmt.setString(1,nombreAlu );
					ins_stmt.setInt(2, edadAlu);
					ins_stmt.executeUpdate();
					ins_stmt.close();
					JOptionPane.showMessageDialog(null, "Producto Añadido");
	
				} catch (SQLException ex) {
					System.err.println(ex.getMessage());
					System.err.println(ex.getErrorCode());
					ex.printStackTrace();
				}
		
			}
		});
		btnGuardarAlu.setBounds(26, 285, 93, 27);
		frame.getContentPane().add(btnGuardarAlu);
		
		JButton btnActAlu = new JButton("ACT");
		btnActAlu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String idalu = txtIdAlumno.getText();
				int idAlu = Integer.parseInt(idalu);
				
				String nombre = txtnombreAlu.getText();
			
				String edad = txtEdad.getText();
				int edadAlu = Integer.parseInt(edad);
				

				if (idalu == null || idalu.isEmpty() || idalu.trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Introduce id");
					txtIdAlumno.requestFocus();
					return;
				}
				if (nombre == null || nombre.isEmpty() || nombre.trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Introduce nombre");
					txtnombreAlu.requestFocus();
					return;
				}
				if (edad == null || edad.isEmpty() || edad.trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Please unidades");
					txtEdad.requestFocus();
					return;
				}

				if (!txtIdAlumno.getText().isEmpty()) {
					try {
						
						Connection con = ConnectionSingleton.getConnection();
						PreparedStatement stmt = con.prepareStatement("UPDATE Alumno set Nombrealu = ?, Edad = ? WHERE idAlumno = ? ");
						stmt.setString(1, nombre);
						stmt.setInt(2, edadAlu);
						stmt.setInt(3, idAlu);
						stmt.executeUpdate();
						JOptionPane.showMessageDialog(null, "Data Update Success");
		
					} catch (SQLException ex) {
						System.err.println(ex.getMessage());
						System.err.println(ex.getErrorCode());
						ex.printStackTrace();
					}
				}
			}
		});
		btnActAlu.setBounds(24, 324, 57, 27);
		frame.getContentPane().add(btnActAlu);
		
		txtIdAlumno = new JTextField();
		txtIdAlumno.setEditable(false);
		txtIdAlumno.setBounds(83, 190, 114, 21);
		frame.getContentPane().add(txtIdAlumno);
		txtIdAlumno.setColumns(10);
		
		txtnombreAlu = new JTextField();
		txtnombreAlu.setBounds(99, 223, 114, 21);
		frame.getContentPane().add(txtnombreAlu);
		txtnombreAlu.setColumns(10);
		
		txtEdad = new JTextField();
		txtEdad.setBounds(83, 252, 114, 21);
		frame.getContentPane().add(txtEdad);
		txtEdad.setColumns(10);
		
		JLabel lblIdAlu = new JLabel("id:");
		lblIdAlu.setBounds(36, 196, 60, 17);
		frame.getContentPane().add(lblIdAlu);
		
		JLabel lblNombre = new JLabel("nombre:");
		lblNombre.setBounds(26, 223, 60, 17);
		frame.getContentPane().add(lblNombre);
		
		JLabel lblEdad = new JLabel("edad:");
		lblEdad.setBounds(26, 256, 60, 17);
		frame.getContentPane().add(lblEdad);
		
		JButton btnMatricular = new JButton("Matricular");
		btnMatricular.setBounds(276, 189, 119, 27);
		frame.getContentPane().add(btnMatricular);
		
		JButton btnDesmatricular = new JButton("Desmatricular");
		btnDesmatricular.setBounds(276, 249, 119, 27);
		frame.getContentPane().add(btnDesmatricular);
		
		JLabel lblIdAsig = new JLabel("id:");
		lblIdAsig.setBounds(447, 194, 60, 17);
		frame.getContentPane().add(lblIdAsig);
		
		JLabel lblNombreAsig = new JLabel("nombre:");
		lblNombreAsig.setBounds(437, 225, 60, 17);
		frame.getContentPane().add(lblNombreAsig);
		
		JLabel lblHoras = new JLabel("horas:");
		lblHoras.setBounds(437, 254, 60, 17);
		frame.getContentPane().add(lblHoras);
		
		txtIdAsig = new JTextField();
		txtIdAsig.setBounds(495, 190, 114, 21);
		frame.getContentPane().add(txtIdAsig);
		txtIdAsig.setColumns(10);
		
		txtNombreAsig = new JTextField();
		txtNombreAsig.setBounds(500, 223, 114, 21);
		frame.getContentPane().add(txtNombreAsig);
		txtNombreAsig.setColumns(10);
		
		txtHoras = new JTextField();
		txtHoras.setBounds(495, 252, 114, 21);
		frame.getContentPane().add(txtHoras);
		txtHoras.setColumns(10);
		
		JButton btnBorrarAlu = new JButton("Borrar");
		btnBorrarAlu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String idBorrar = txtIdAlumno.getText();
					int idB = Integer.parseInt(idBorrar);
				Connection con = ConnectionSingleton.getConnection();
				PreparedStatement dele_pstmt = con.prepareStatement("DELETE FROM Alumno WHERE idAlumno = ?");
				dele_pstmt.setInt(1, idB );
				int rowsDeleted =dele_pstmt.executeUpdate();
				dele_pstmt.close();
				JOptionPane.showMessageDialog(null, "Producto Borrado");
				}catch (SQLException ex) {
					System.err.println(ex.getMessage());
					System.err.println(ex.getErrorCode());
					ex.printStackTrace();
				}
			}
		});
		btnBorrarAlu.setBounds(92, 322, 105, 27);
		frame.getContentPane().add(btnBorrarAlu);
		
		JButton btnGuardarAsig = new JButton("GUARDAR");
		btnGuardarAsig.setBounds(552, 285, 93, 27);
		frame.getContentPane().add(btnGuardarAsig);
		
		JButton btnBorrarAsig = new JButton("Borrar");
		btnBorrarAsig.setBounds(471, 322, 105, 27);
		frame.getContentPane().add(btnBorrarAsig);
		
		JButton btnActAsig = new JButton("ACT");
		btnActAsig.setBounds(588, 322, 57, 27);
		frame.getContentPane().add(btnActAsig);
	
	}

}
