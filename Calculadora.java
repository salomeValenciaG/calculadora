package calculadora;

import calculadora.archivo.FileManagerCalculadora;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class Calculadora {
    private JPanel panelPrincipal;
    private JLabel lblFechaHora;
    private JButton btnHistorial;
    private JButton btnModo;
    private JLabel lblPantalla;
    private JButton btnAC;
    private JButton btnSigno;
    private JButton btnPorcentaje;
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
    private JButton btnDivision;

    //atributos
    private boolean nuevoNumero=true;
    private boolean modoOscuro=true;
    //Son como dos hojas donde se va anotando la operación. Si escribes 2 + 3 × 4, quedan así:
    //numeros: [2, 3, 4]
    //operadores: [+, ×]
    private ArrayList<Double> numeros=new ArrayList<>();
    private ArrayList<String> operadores=new ArrayList<>();

    //para el historial de las operacines
    private ArrayList <String> historial=new ArrayList<>();
    private File archivoHistorial=new File("src/main/java/calculadora/archivo/historial_calculos.txt");

    //arreglos de botones para pintarlos segun su grupo(omdo claro u oscuro)
    private JButton[] botonesNumeros;
    private JButton[] botonesFunciones;

    public Calculadora() {
        botonesNumeros = new JButton[]{btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btnPunto, btnSigno};
        botonesFunciones = new JButton[]{btnBorrar, btnAC, btnPorcentaje};

        //para que se guarde todo lo del archivo de calculos
        historial = new ArrayList<>(FileManagerCalculadora.leerArchivo(archivoHistorial));

        //llamo el metodo para mostrar la fecha y la hora
        fechaHora();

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

        btnSumar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                presionarOperador("+");
            }
        });
        btnResta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                presionarOperador("-");
            }
        });
        btnMultiplicacion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                presionarOperador("×");
            }
        });
        btnDivision.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                presionarOperador("÷");
            }
        });
        btnPunto.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(nuevoNumero){
                    //si el usuario ingreso de primerasos un punto de deja como 0.
                    lblPantalla.setText("0.");
                    nuevoNumero=false;
                }else if(!lblPantalla.getText().contains(".")){
                    //si no contiene puntps agregeselo
                    lblPantalla.setText(lblPantalla.getText()+".");
                }
            }
        });
        btnIgual.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                presionarIgual();
            }
        });
        //borra todo
        btnAC.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblPantalla.setText("0");
                numeros.clear();
                operadores.clear();
                nuevoNumero=true;
            }
        });
        //borra solo el ultimo digito ingresado
        btnBorrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //si no se a ingresado no hace ningun cambio o luego de presionar =
                if (nuevoNumero){
                    return;
                }
                //lee lo que hay en pantalla
                String texto=lblPantalla.getText();
                //toma lo qu ehay en la pantalla menos el ultimo caracter
                String nuevoTexto=texto.substring(0, texto.length()-1);

                //cuando es igual a "" porque solo era un numero entonces deja en cero
                //y si es igaul a - porque era un numero negativo entonces lo toma ocmo todo junto y lo cambia a cero
                if (nuevoTexto.equals("") || nuevoTexto.equals("-")){
                    nuevoTexto="0";
                    nuevoNumero=true;
                }
                //se cambia por lo que dejo substring
                lblPantalla.setText(nuevoTexto);
            }
        });

        btnSigno.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    //se parsea lo que halla en la pantatalla para poder multiplicarlo con *-1
                    double numero= Double.parseDouble(lblPantalla.getText());
                    //cambia lo que hay en pantalla y lo multiplicapro -1 para cambiar de signo
                    //y se llama organizarDecimal para que no salga con el .2
                    lblPantalla.setText(organizarDecimal(numero* -1));
                }catch (NumberFormatException ex){
                    System.err.println("ERROR: formato invalido "+ex.getMessage());
                    mostrarError("numero invalido");
                }
            }
        });

        btnPorcentaje.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    double numero=Double.parseDouble(lblPantalla.getText());
                    lblPantalla.setText(organizarDecimal(numero/100));
                    nuevoNumero=true;
                }catch(NumberFormatException exc){
                    System.err.println("Error: formato invalido "+exc.getMessage());
                    mostrarError("Formato invalido");
                }
            }
        });

        btnHistorial.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(historial.isEmpty()){
                    JOptionPane.showMessageDialog(null, "Aun no hay operaciones", "historial calculos", JOptionPane.INFORMATION_MESSAGE);
                }else{
                    //pone el separador entre ellas, el separador es un salto de linea (\n)
                    String texto=String.join("\n", historial);
                    JOptionPane.showMessageDialog(null, texto, "historial calculos", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        btnModo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //de primerazas modoOscuro llega false ya que siempre el programa inicia en modoOscuro
                modoOscuro=!modoOscuro;
                aplicarModo();
            }
        });
    }

    public void fechaHora(){
    Date fechaHora = new Date();
    System.out.println(fechaHora);
    SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy hh:mm a" );
    lblFechaHora.setText(formato.format(fechaHora));
    }

    //metodo para que haga la accion de escribir en la pantalla el nuemro que ingrese el usuraio
    private void mostrarNumero(String digito){
        //nuevoNumero es true cuando se empieza un numero nuevo (al abrir, despues de un operador o de =); getText() lee lo que dice lblPantalla
        //getText() lee lo que dice lblPantalla; si es "0" tambien se reemplaza para que no quede 07
        if(nuevoNumero || lblPantalla.getText().equals("0")){
            //si si cambia ese y lo cambia por el primer numero ingresado
            lblPantalla.setText(digito);
            //pa ue no entre y asi no cambia el resto de numeros
            nuevoNumero=false;
        }else{
            //le agregas un nuevo numero al lado de los numeros ingresados que ya estaban
            lblPantalla.setText(lblPantalla.getText()+digito);
        }
    }

    //guarda el numero de la pantalla y el operador en las listas (todavia no calcula)
   private void presionarOperador(String operador){
        //si ya habia un operador y escriben otro operador de una sin un numero entonces deja el ultimo operador (cambia el operado 2-4*+) a lo ultimo deja el + en vez del *
        if(nuevoNumero && !operadores.isEmpty()){
            operadores.set(operadores.size()-1, operador);
            return;
        }
        try{
            //se crear numeroPantalla para parsear los nuemros ingresados por lblPantalla
            double numeroPantalla=Double.parseDouble(lblPantalla.getText());
            numeros.add(numeroPantalla);
            operadores.add(operador);
            nuevoNumero=true;
        }catch(NumberFormatException e){
            //entrada invalida o error en el formato
            System.err.println("Error: Formati invalido"+e.getMessage());
            mostrarError("Formato de numero invalido");
        }
   }

    //muestra el error y deja todo limpio para volver hacer la operacion desde cero
    private void mostrarError (String mensaje){
        lblPantalla.setText("ERROR");
        numeros.clear();
        operadores.clear();
        nuevoNumero=true;
        JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    //para calcular y mostrar el resultado con =
    private void presionarIgual(){
        if (operadores.isEmpty()){
            return;
        }
        //para que actualize a hora y fecha
        fechaHora();
        try{
            //convierte a numerro el ultimo numeor ingresad por pantalla
            double ultimoNumero=Double.parseDouble(lblPantalla.getText());
            //agrega ese numero a la lista de numeros
            numeros.add(ultimoNumero);

            //armarExpresion se hace nates ya qu eresolverExpresion va quitando elememntos de la lista
            String expresion = armarExpresion();
            double resultado = resolverExpresion();
            //se limpia para que la proxima operacion comienze en cero
            numeros.clear();

            guardarEnHistorial(expresion, resultado);
            //Muestra el resultado en pantalla, organizarDecimal le quita el .0 si es entero.
            lblPantalla.setText(organizarDecimal(resultado));
            nuevoNumero=true;
        }catch(ArithmeticException e){
            System.err.println("ERROR: "+e.getMessage());
            mostrarError(e.getMessage());
        }catch (NumberFormatException e){
            System.err.println("ERROR: "+e.getMessage());
            mostrarError("Formato de numero invalido");
        }
    }

    //arma el texto de la operacion, ej: 2 + 3 * 4
    private String armarExpresion(){
        String expresion=organizarDecimal(numeros.get(0));
        for(int i=0; i<operadores.size(); i++){
            expresion=expresion+" "+ operadores.get(i)+" "+organizarDecimal(numeros.get(i+1));
        }
        return expresion;
    }

    //resukeve la operacion con jerarquia, primero * /
    private double resolverExpresion(){
        int i=0;
        //mientras sea menor al tamaño de operadores o simbolos en la lista (ej: [*, +, -] i=0)
        while (i<operadores.size()){
            //va a tomar ese num de indice en la lsita de operadores (ej: [*, +, -]) I=0; toma a *
            String operador= operadores.get(i);
            if(operador.equals("×")||operador.equals("÷")){
                //lama crearOperacion que devuelve ya se si es multiplicacion o divicion
                OperacionMatematica operacion=crearOperacion(operador, numeros.get(i), numeros.get(i+1));
                //depende si nos devolcio multiplicar o dividor llamamos ejecutar y el sabe como calcular
                double resultado=operacion.ejecutar();

                //cambiamos lon numeros y operador calculado (ej: num[3,4,5]- (12, 5))
                numeros.set(i, resultado);
                numeros.remove(i+1);
                operadores.remove(i);
            }else{
                //si era + o - se pasa al siguiente operador
                i++;
            }
        }
        //evalua si no encontro anterioremente un * / (solo toma si es + o -) y verifica que si alla de esos
        while (!operadores.isEmpty()){
            OperacionMatematica operacion=crearOperacion(operadores.get(0), numeros.get(0), numeros.get(1));
            // llama crearOperacion y le dice si el simbolo es una * -
            //y llama a ejecutar para que haga lo q le corresponde
            double resultado=operacion.ejecutar();
            numeros.set(0, resultado);
            numeros.remove(1);
            operadores.remove(0);
        }
        return numeros.get(0);
    }

    //segun el operador crear el objetos de la clase hija correspondiente
    //recibe el símbolo y los dos números, y según el símbolo crea un objeto de la clase hija correspondiente. Lo devuelve como OperacionMatematic
    private OperacionMatematica crearOperacion(String operador, double num1, double num2){
        //solo le dice si es la clase abstracta hija suma o resta etc
        //y despues la llama la funcion resolverExpresion y llama su metodo ejecutar dependiendo si devolcio su clase hija suma o resta
        OperacionMatematica operacion;
        if (operador.equals("+")){
            operacion=new Suma(num1, num2);
        }else if(operador.equals("-")){
            operacion=new Resta(num1, num2);
        }else if(operador.equals("×")) {
            operacion = new Multiplicacion(num1, num2);
        }else{
            operacion=new Division(num1, num2);
        }
        return operacion;
    }

   //funcion para quitar el .0 cuando me dan un 2.0 etc..
    private String organizarDecimal (double numero){
        //si ese numero es igual en numero entero (ej: 3.0 == 3), entones lo retorna en forma de entero en long ("3") y lo retorna en String ya qu elbl solo permite String
        if(numero==(long)numero){
            return (long)numero + "";
        }
        //si no lo retorna con decimal original pero solo si despues del . es != a 0 (ej: 3.4 != 3) asi qe retorna su numero como entro en double para que tome a 3.4 y en String
        return numero+"";
    }

    //para mostrar todas las operaciones hechas
    private void guardarEnHistorial(String expresion, double resultado){
        historial.add(expresion +" = "+ organizarDecimal(resultado));
        FileManagerCalculadora.escribirArchivo(archivoHistorial, historial);
    }

    private void aplicarModo(){
        //si esta activado el modo oscuro entra
        //siempre modoOscuro viene false a si que simpre se va al else
        if(modoOscuro){
            //pone el fondo de la venta en negro
            panelPrincipal.setBackground(Color.BLACK);
            //cambia el color de las letras
            lblPantalla.setForeground(Color.WHITE);
            lblFechaHora.setForeground(Color.white);
            //llama el metodo para cambiar el color de los botones
            pintarBotones(botonesNumeros, new Color (51,51,51), Color.WHITE);
            pintarBotones(botonesFunciones, new Color (165,165,165), Color.BLACK);
            btnModo.setText("Modo claro");
        }else{
            panelPrincipal.setBackground(new Color(242, 242, 242));
            lblPantalla.setForeground(Color.BLACK);
            lblFechaHora.setForeground(Color.BLACK);
            pintarBotones(botonesNumeros, new Color (225, 225, 225), Color.BLACK);
            pintarBotones(botonesFunciones, new Color (200, 200, 200), Color.BLACK);
            btnModo.setText("Modo oscuro");
        }
    }

    //arreglo que se encarga de recorrer llos botones para pintarlos
    private void pintarBotones(JButton[] botones, Color fondo, Color texto){
        //recorre el arreglo de los botones
        for(JButton boton:botones){
            boton.setBackground(fondo);
            boton.setForeground(texto);
        }
    }

    public static void main(String[] args) {
        JFrame frameCalculadora=new JFrame("Calculadora");
        frameCalculadora.setContentPane(new Calculadora().panelPrincipal);
        frameCalculadora.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frameCalculadora.setSize(680,550);
        frameCalculadora.setVisible(true);
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
    }
}
