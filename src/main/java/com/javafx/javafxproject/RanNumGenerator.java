package com.javafx.javafxproject;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.Random;

public class RanNumGenerator extends Application {

    int numOfTries;
    int magicNum;

    @Override
    public void start(Stage primaryStage) {
        //declares our components and their default state
        var promptLabel = new Label("Guess a number between 1 and 10!");
        var inputField = new TextField();
        var guessButton = new Button("Guess!");
        var feedbackLabel = new Label();
        var playAgainLabel = new Label();

        //simple layout that composes a scene where everything is stacked on top of one another
        var layout = new VBox(10, promptLabel, inputField, guessButton, feedbackLabel, playAgainLabel);

        //creates our scene
        var scene = new Scene(layout, 350, 400);

        //loads our scene onto the stage
        primaryStage.setTitle("Number Guessing Game!");
        primaryStage.setScene(scene);

        //displays our scene
        primaryStage.show();

        Random random = new Random();
        magicNum = random.nextInt(10) + 1;
        playAgainLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 10));
        feedbackLabel.setFont(Font.font("Verdana", 10));

        guessButton.setOnAction(e -> {

            String input = inputField.getText();
            int guess = Integer.parseInt(input);
            numOfTries ++;

            if (guess > 10 || guess < 1) {
                feedbackLabel.setText("Number has to be between 1 and 10");
                feedbackLabel.setTextFill(Color.RED);

            } else if (guess < magicNum) {
                feedbackLabel.setText("Guess Higher!");
                guessButton.setText("Guess Again!");
                feedbackLabel.setTextFill(Color.RED);

            } else if (guess > magicNum) {
                feedbackLabel.setText("Guess Lower!");
                guessButton.setText("Guess Again!");
                feedbackLabel.setTextFill(Color.RED);

            } else {
                feedbackLabel.setText("The correct number is " + magicNum + " and you got it in " + numOfTries + " tries!");
                feedbackLabel.setTextFill(Color.GREEN);
                playAgainLabel.setText("If you'd like to play again please enter a new number!!");
                guessButton.setText("Play Again?");
                magicNum = random.nextInt(10) + 1;
                numOfTries = 0;
            }

            inputField.clear();
        });
    }
}
