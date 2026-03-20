package com.example.examenjavafx;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;


public class HelloController {
    @FXML
    private Label welcomeText;
    @FXML
    private Circle circulo;
    @FXML
    private Rectangle rectangulo;
    @FXML
    private Rectangle cuadrado;
    @FXML
    private Rectangle cuadrado1;
    @FXML
    private Rectangle rectangulo1;
    @FXML
    private Circle circulo1;
    @FXML
    private TextField lado;
    @FXML
    private TextField base;
    @FXML
    private TextField radio;
    @FXML
    private TextField altura;
    @FXML
    private Label resultado;
    @FXML
    private Button areaCirculo;
    @FXML
    private Button areaCuadrado;
    @FXML
    private Button areaRectangulo;
    @FXML
    private TextField limpiar22;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    protected void mostrarCirculo (){
        circulo.setVisible(true);
        areaCirculo.setVisible(true);
        rectangulo.setVisible(false);
        cuadrado.setVisible(false);
        areaRectangulo.setVisible(false);
        areaCuadrado.setVisible(false);
    }
    @FXML
    protected void mostrarRectangulo(){
        rectangulo.setVisible(true);
        areaRectangulo.setVisible(true);
        circulo.setVisible(false);
        cuadrado.setVisible(false);
        areaCuadrado.setVisible(false);
        areaCirculo.setVisible(false);
    }
    @FXML
    protected void mostrarCuadrado(){
        cuadrado.setVisible(true);
        areaCuadrado.setVisible(true);
        rectangulo.setVisible(false);
        circulo.setVisible(false);
        areaCirculo.setVisible(false);
    }
    @FXML
    protected void limpiar(){
        circulo.setVisible(false);
        rectangulo.setVisible(false);
        cuadrado.setVisible(false);
        areaCuadrado.setVisible(false);
        areaCirculo.setVisible(false);
        areaRectangulo.setVisible(false);

    }
    @FXML
    protected void limpiar2(){
        radio.setText(" ");
        base.setText(" ");
        lado.setText(" ");
        altura.setText(" ");
    }
    @FXML
    protected void areACirculo(){
        radio.setVisible(true);
        limpiar22.setVisible(true);
        resultado.setVisible(true);
        circulo1.setVisible(true);
    }
    @FXML
    protected void areaCi(){
        double num1=Double.parseDouble(radio.getText());
        double resultado1= 3.1416*(num1*num1);
        resultado.setText(String.valueOf(resultado1));
    }
    @FXML
    protected void areACuadrado(){
        limpiar22.setVisible(true);
        lado.setVisible(true);
        resultado.setVisible(true);
        cuadrado1.setVisible(true);
    }
    @FXML
    protected void areaCu(){
        double num1= Double.parseDouble((lado.getText()));
        double resultado1=num1*num1;
        resultado.setText(String.valueOf(resultado1));
    }
    @FXML
    protected void areARectangulo(){
        limpiar22.setVisible(true);
        base.setVisible(true);
        altura.setVisible(true);
        resultado.setVisible(true);
        rectangulo.setVisible(true);
    }
    @FXML
    protected void areaRe(){
        double num1= Double.parseDouble(base.getText());
        double num2= Double.parseDouble(altura.getText());
        double resultado1=num1*num2;
        resultado.setText(String.valueOf(resultado1));
    }
    /*  */
}
