package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddCarController {

    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField maxSpeedTextField;
    @FXML private ComboBox<EngineType> engineComboBox;
    @FXML private ComboBox<Integer> gearsComboBox;
    @FXML private Button confirmButton;

    private CarController mainController;

    @FXML
    public void initialize() {
        engineComboBox.getItems().addAll(EngineType.values());
        engineComboBox.getSelectionModel().selectFirst();

        gearsComboBox.getItems().addAll(4, 5, 6);
        gearsComboBox.getSelectionModel().select(Integer.valueOf(5));
    }

    public void setMainController(CarController mainController) {
        this.mainController = mainController;
    }

    @FXML
    private void onConfirmButton() {
        String model = modelTextField.getText().trim();
        String registration = registrationTextField.getText().trim();
        String weightText = weightTextField.getText().trim();
        String maxSpeedText = maxSpeedTextField.getText().trim();

        if (model.isEmpty()) {
            showError("Please enter the car model.");
            return;
        }
        if (registration.isEmpty()) {
            showError("Please enter the registration number.");
            return;
        }
        if (mainController.registrationExists(registration)) {
            showError("A car with this registration number already exists.");
            return;
        }

        double weight;
        try {
            weight = Double.parseDouble(weightText);
            if (weight <= 0) {
                showError("Weight must be greater than 0.");
                return;
            }
        } catch (NumberFormatException e) {
            showError("Weight must be a valid number.");
            return;
        }

        double maxSpeed;
        try {
            maxSpeed = Double.parseDouble(maxSpeedText);
            if (maxSpeed <= 0) {
                showError("Max speed must be greater than 0.");
                return;
            }
        } catch (NumberFormatException e) {
            showError("Max speed must be a valid number.");
            return;
        }

        Engine engine = engineComboBox.getValue().create();
        int gears = gearsComboBox.getValue();
        Clutch clutch = new Clutch("Standard", "Basic", 500, 10);
        Transmission transmission = new Transmission("Standard", gears + "-gear", 1500, 35, gears, clutch);
        Car newCar = new Car(model, registration, weight, maxSpeed, engine, transmission, new Position(20.0, 20.0));

        mainController.addCar(newCar);
        closeWindow();
    }

    @FXML
    private void onCancelButton() {
        closeWindow();
    }

    private void closeWindow() {
        Stage stage = (Stage) confirmButton.getScene().getWindow();
        stage.close();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.setTitle("Validation Error");
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}