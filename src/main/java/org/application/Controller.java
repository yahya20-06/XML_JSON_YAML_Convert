package org.application;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import org.converter.Json_To_XML;
import org.converter.XML_To_JSON;
import org.converter.XML_To_YAML;

public class Controller {

    @FXML private TextArea inputText;
    @FXML private TextArea outputText;
    @FXML private ComboBox<String> modeSelector;

    @FXML
    public void initialize() {
        modeSelector.getItems().setAll("XML -> JSON", "JSON -> XML", "XML -> YAML");
        modeSelector.getSelectionModel().selectFirst();
    }

    @FXML
    public void handleConvert() {
        String input = inputText.getText();
        if (input == null || input.isBlank()) {
            outputText.setText("Erreur : le champ d'entrée est vide.");
            return;
        }
        try {
            String result = switch (modeSelector.getValue()) {
                case "XML -> JSON" -> XML_To_JSON.convert(input);
                case "JSON -> XML" -> Json_To_XML.convert(input);
                case "XML -> YAML" -> XML_To_YAML.convert(input);
                default -> "Mode non reconnu";
            };
            outputText.setText(result);
        } catch (Throwable e) {
            e.printStackTrace(); // détail dans la console
            outputText.setText("Erreur : " + e);
        }
    }

    @FXML
    public void handleClear() {
        inputText.clear();
        outputText.clear();
    }
}
