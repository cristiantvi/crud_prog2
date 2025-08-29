package Controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Modelo.LoginDAO;
import Modelo.Usuarios;
import Vista.Menu;
import Vista.VistaLogin;
import javax.swing.JOptionPane;



public class LoginControlador implements ActionListener{
      
    VistaLogin vista = new VistaLogin();
    LoginDAO dao = new LoginDAO();

    public LoginControlador(VistaLogin vista) {
        this.vista = vista;
        this.dao = new LoginDAO();
        this.vista.btnLogin.addActionListener(this); // escuchar el botón login
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnLogin) {
            String usuario = vista.txtUsuario.getText();
            String contraseña = new String(vista.txtContraseña.getPassword());

            Usuarios u = dao.login(usuario, contraseña);
            
            if (u != null) {
                Menu v = new Menu();
                v.setVisible(true);
                v.setLocationRelativeTo(v);
                vista.dispose();
            } else {
                JOptionPane.showMessageDialog(vista, 
                    "Usuario o contraseña incorrectos");
            }
        }
    }
}
