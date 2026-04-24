package com.mycompany.laboratorycalculator;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class MainUIController implements Initializable {

    @FXML
    private Label Screen;
    
    private String operator = "";
    private double num1 = 0;
    private boolean startNewNumber = true; // Start as true so the first press replaces the empty label

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Screen.setText("0"); // Good practice to have a starting value
    }   
    
    @FXML
    private void handleNumber(ActionEvent event){
        Button btn = (Button) event.getSource();
        String digit = btn.getText();

        // If we just hit an operator OR the screen currently shows just "0"
        if (startNewNumber || Screen.getText().equals("0")) {
            Screen.setText(digit);
            startNewNumber = false;
        } else {
            Screen.setText(Screen.getText() + digit);
        }
    }
    
    @FXML
    private void handleOperator(ActionEvent event){
        try {
            Button btn = (Button) event.getSource();
            num1 = Double.parseDouble(Screen.getText());
            operator = btn.getText();
            startNewNumber = true; 
        } catch (NumberFormatException e) {
            // Prevents crash if user clicks operator with no number
            Screen.setText("0");
        }
    }   
    
    @FXML
    private void handleClear(ActionEvent event){
        Screen.setText("0");
        num1 = 0;
        operator = "";
        startNewNumber = true;
    }
    
    @FXML
    private void handleEquals(ActionEvent event){
        if (operator.isEmpty()) return; // Don't do anything if no operator selected

        try {
            double num2 = Double.parseDouble(Screen.getText());
            double result = 0;

            switch (operator) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "x": result = num1 * num2; break; 
                case "/": 
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        Screen.setText("Error"); // Division by zero
                        return;
                    }
                    break;
            }

            // Remove .0 for whole numbers to keep it clean
            if (result % 1 == 0) {
                Screen.setText(String.valueOf((int)result));
            } else {
                Screen.setText(String.valueOf(result));
            }
            
            operator = "";
            startNewNumber = true;
        } catch (NumberFormatException e) {
            Screen.setText("Error");
        }
    }
}