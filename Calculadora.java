package calculadora;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Calculadora {
    private JPanel panelPrincipal;
    private JLabel lblFechaHora;
    private JButton btnHistorial;
    private JButton btnModo;
    private JLabel lblPantalla;
    private JButton btnAC;
    private JButton btnSigno;
    private JButton btnResiduo;
    private JButton btn7;
    private JButton btn8;
    private JButton btn9;
    private JButton btnMultiplicacion;
    private JButton btn4;
    private JButton btn5;
    private JButton btn6;
    private JButton btnResta;
    private JButton btn1;
    private JButton btn2;
    private JButton btn3;
    private JButton btnSumar;
    private JButton btn0;
    private JButton btnPunto;
    private JButton btnIgual;
    private JButton btnBorrar;
    private JButton button1;

    //atributos
    private String operador="";;
    private boolean nuevoNumero=true;
    private boolean modoOscuro=true;

    private List<String> Historial=new ArrayList<>();
    private File archivoHistorial=new File ("historial");

    private JButton[] botonoesNumeros;
    private JButton[] botonesFunciones;

    public Calculadora() {
        Date fechaHora = new Date();
        System.out.println(fechaHora);
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy hh:mm a" );
        lblFechaHora.setText(formato.format(fechaHora));

        //botones de los nuemros
        btn0.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarNumero("0");
            }
        });
        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarNumero("1");
            }
        });
        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarNumero("2");
            }
        });
        btn3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarNumero("3");
            }
        });
        btn4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarNumero("4");
            }
        });
        btn5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarNumero("5");
            }
        });
        btn6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarNumero("6");
            }
        });
        btn7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarNumero("7");
            }
        });
        btn8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarNumero("8");
            }
        });
        btn9.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarNumero("9");
            }
        });
        btnSigno.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    double numero=Double.parseDouble(lblPantalla.getText());
                    lblPantalla.setText(formatear(numero * -1));
                }catch(NumberFormatException e){
                    System.err.println("Error: formato invalido "+e.getMessage());

                }
            }
        });
    }

    //metodo para que haga la accion de escribir en la pantalla el nuemro que ingrese el usuraio
    private void mostrarNumero(String digito){
        //getText() lee lo que dice lblPantalla
        if(nuevoNumero || lblPantalla.getText().equals("0")){
            lblPantalla.setText(digito);
            nuevoNumero=false;
        }else{
            lblPantalla.setText(lblPantalla.getText()+digito);
        }
    }

    private void mostrarOperador(String simbolo){
        if(nuevoNumero && !operador.isEmpty()){
            return;
        }
    }


    public static void main(String[] args) {
        JFrame frameCalculadora=new JFrame("Calculadora");
        frameCalculadora.setContentPane(new Calculadora().panelPrincipal);
        frameCalculadora.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frameCalculadora.setSize(570,550);
        frameCalculadora.setVisible(true);
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
    }
}
