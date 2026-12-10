package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class CarController {

    // --- Kontrolki: Samochód ---
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField carWeightTextField;
    @FXML private TextField speedTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    // --- Kontrolki: Skrzynia biegów ---
    @FXML private TextField gearboxNameTextField;
    @FXML private TextField gearboxPriceTextField;
    @FXML private TextField gearboxWeightTextField;
    @FXML private TextField gearTextField;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;

    // --- Kontrolki: Silnik ---
    @FXML private TextField engineNameTextField;
    @FXML private TextField enginePriceTextField;
    @FXML private TextField engineWeightTextField;
    @FXML private TextField rpmTextField;
    @FXML private Button throttleUpButton;
    @FXML private Button throttleDownButton;

    // --- Kontrolki: Sprzęgło ---
    @FXML private TextField clutchNameTextField;
    @FXML private TextField clutchPriceTextField;
    @FXML private TextField clutchWeightTextField;
    @FXML private TextField clutchStateTextField;
    @FXML private Button pressClutchButton;
    @FXML private Button releaseClutchButton;

    // --- Kontrolki: Mapa i lista ---
    @FXML private ComboBox<Car> carComboBox;
    @FXML private Button addCarButton;
    @FXML private Button removeCarButton;
    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;
    @FXML private Label carNameLabel;

    private final ObservableList<Car> cars = FXCollections.observableArrayList();
    private Car activeCar;

    @FXML
    public void initialize() {
        // Tworzymy przykładowe samochody z Twoich klas
        Clutch c1 = new Clutch("Valeo", "Standard", 350, 6);
        Transmission t1 = new Transmission("Fiat", "4-biegowa", 900, 28, 4, c1);
        Engine e1 = new Engine("Fiat", "650E", 1500, 65, 500, 4500);
        Car car1 = new Car("Fiat 126p", "KR 12345", 600, e1, t1, new Position(20.0, 40.0));

        Clutch c2 = new Clutch("LuK", "Dwumasowe", 1600, 14);
        Transmission t2 = new Transmission("ZF", "6-biegowa", 4200, 48, 6, c2);
        Engine e2 = new Engine("VW", "2.0 TDI", 8500, 155, 500, 5500);
        Car car2 = new Car("Audi A4", "KR 67890", 1450, e2, t2, new Position(120.0, 90.0));

        cars.addAll(car1, car2);

        carComboBox.setItems(cars);
        carComboBox.getSelectionModel().selectFirst();
        activeCar = carComboBox.getSelectionModel().getSelectedItem();

        carComboBox.setOnAction(event -> {
            activeCar = carComboBox.getSelectionModel().getSelectedItem();
            refresh();
        });

        refresh();
    }

    @FXML
    private void onStartButton() {
        if (activeCar == null) return;
        activeCar.startCar();
        refresh();
    }

    @FXML
    private void onStopButton() {
        if (activeCar == null) return;
        activeCar.turnOffCar();
        refresh();
    }

    @FXML
    private void onGearUpButton() {
        if (activeCar == null) return;
        try {
            activeCar.getTransmission().shiftUp();
        } catch (Exception e) {
            showError(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onGearDownButton() {
        if (activeCar == null) return;
        try {
            activeCar.getTransmission().shiftDown();
        } catch (Exception e) {
            showError(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onThrottleUpButton() {
        if (activeCar == null) return;
        activeCar.getEngine().revolutionsStepUp();
        refresh();
    }

    @FXML
    private void onThrottleDownButton() {
        if (activeCar == null) return;
        activeCar.getEngine().revolutionsStepDown();
        refresh();
    }

    @FXML
    private void onPressClutchButton() {
        if (activeCar == null) return;
        activeCar.getTransmission().getClutch().clutchPress();
        refresh();
    }

    @FXML
    private void onReleaseClutchButton() {
        if (activeCar == null) return;
        activeCar.getTransmission().getClutch().clutchRelease();
        refresh();
    }

    @FXML
    private void onRemoveCarButton() {
        if (activeCar == null) return;
        cars.remove(activeCar);
        carComboBox.getSelectionModel().selectFirst();
        activeCar = carComboBox.getSelectionModel().getSelectedItem();
        refresh();
    }

    private void refresh() {
        if (activeCar == null) {
            clearAllFields();
            carImageView.setVisible(false);
            carNameLabel.setText("");
            return;
        }

        carImageView.setVisible(true);

        // Panel: Car
        modelTextField.setText(activeCar.getModel());
        registrationTextField.setText(activeCar.getRegistrationNumber());
        carWeightTextField.setText(String.valueOf(activeCar.getTotalWeight()));
        speedTextField.setText(String.format("%.1f", activeCar.getSpeed()));

        // Panel: Transmission
        Transmission t = activeCar.getTransmission();
        fillComponentFields(t, gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField);
        gearTextField.setText(String.valueOf(t.getGear()));

        // Panel: Engine
        Engine e = activeCar.getEngine();
        fillComponentFields(e, engineNameTextField, enginePriceTextField, engineWeightTextField);
        rpmTextField.setText(String.valueOf(e.getRevolutions()));

        // Panel: Clutch
        Clutch c = t.getClutch();
        fillComponentFields(c, clutchNameTextField, clutchPriceTextField, clutchWeightTextField);
        clutchStateTextField.setText(c.getClutchState() ? "Pressed" : "Released");

        // Pozycja na mapie
        double x = activeCar.getPosition().getX();
        double y = activeCar.getPosition().getY();
        carImageView.setTranslateX(x);
        carImageView.setTranslateY(y);

        carNameLabel.setText(activeCar.toString());
        carNameLabel.setTranslateX(x);
        carNameLabel.setTranslateY(y);
    }

    private void fillComponentFields(Component comp, TextField nameField, TextField priceField, TextField weightField) {
        String fullName = (comp.getProducent() != null ? comp.getProducent() + " " : "") +
                (comp.getModel() != null ? comp.getModel() : "");
        nameField.setText(fullName.trim());
        priceField.setText(String.valueOf(comp.getPrice()));
        weightField.setText(String.valueOf(comp.getWeight()));
    }

    private void clearAllFields() {
        TextField[] fields = {
                modelTextField, registrationTextField, carWeightTextField, speedTextField,
                gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField, gearTextField,
                engineNameTextField, enginePriceTextField, engineWeightTextField, rpmTextField,
                clutchNameTextField, clutchPriceTextField, clutchWeightTextField, clutchStateTextField
        };
        for (TextField f : fields) {
            f.clear();
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}