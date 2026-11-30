package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class CharacterController {

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<CharacterType> typeComboBox;

    @FXML
    private Spinner<Integer> levelSpinner;

    @FXML
    private Spinner<Integer> manaSpinner;

    @FXML
    private Pane cardContainer;

    @FXML
    private Label averageLevelLabel;

    @FXML
    private Label statusLabel;

    private CharacterManager manager;

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    @FXML
    public void initialize() {
        if (typeComboBox != null) {
            typeComboBox.getItems().setAll(CharacterType.values());
            typeComboBox.getSelectionModel().selectFirst();
        }
        if (levelSpinner != null) {
            levelSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1));
        }
        if (manaSpinner != null) {
            manaSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 1000, 100, 10));
        }
        if (statusLabel != null) {
            statusLabel.setText("Siap menambahkan karakter baru.");
        }
    }

    @FXML
    private void handleSave() {
        if (manager == null) {
            setStatus("Error: CharacterManager belum diinisialisasi.");
            return;
        }

        try {
            String name = nameField.getText();
            CharacterType type = typeComboBox.getValue();
            int level = levelSpinner != null ? levelSpinner.getValue() : 1;
            int mana = manaSpinner != null ? manaSpinner.getValue() : 100;

            Character newCharacter = new Character(name, type, level, mana);
            boolean added = manager.addCharacter(newCharacter);

            if (!added) {
                setStatus("Gagal: Nama karakter '" + newCharacter.getName() + "' sudah terdaftar.");
                return;
            }

            setStatus("Berhasil menyimpan karakter: " + newCharacter.getName()
                    + " (" + newCharacter.getType() + " Lv." + newCharacter.getLevel() + ")");
            handleReset();
            refreshList();
        } catch (IllegalArgumentException | IllegalStateException ex) {
            setStatus("Validasi Gagal: " + ex.getMessage());
        }
    }

    @FXML
    private void handleReset() {
        if (nameField != null) {
            nameField.clear();
        }
        if (typeComboBox != null) {
            typeComboBox.getSelectionModel().selectFirst();
        }
        if (levelSpinner != null && levelSpinner.getValueFactory() != null) {
            levelSpinner.getValueFactory().setValue(1);
        }
        if (manaSpinner != null && manaSpinner.getValueFactory() != null) {
            manaSpinner.getValueFactory().setValue(100);
        }
    }

    private void refreshList() {
        if (manager == null) {
            return;
        }

        if (cardContainer != null) {
            cardContainer.getChildren().clear();
            for (Character c : manager.getAllCharacters()) {
                VBox card = createCharacterCard(c);
                cardContainer.getChildren().add(card);
            }
        }

        if (averageLevelLabel != null) {
            averageLevelLabel.setText(String.format("Rata-rata Level: %.1f (Total: %d/%d)",
                    manager.getAverageLevel(),
                    manager.getTotalCharacters(),
                    CharacterManager.MAX_ROSTER_CAPACITY));
        }
    }

    private VBox createCharacterCard(Character c) {
        VBox card = new VBox(4);
        card.setStyle("-fx-padding: 10; -fx-border-color: #4a5568; -fx-border-radius: 6; -fx-background-radius: 6; -fx-background-color: #1e293b;");

        Label title = new Label(c.getName() + " [" + c.getType() + "]");
        title.setStyle("-fx-font-weight: bold; -fx-text-fill: #f8fafc;");

        Label stats = new Label("Level: " + c.getLevel()
                + " | HP: " + c.getHitPoints()
                + " | ATK: " + c.getAttackPower()
                + " | Mana: " + c.getMana());
        stats.setStyle("-fx-text-fill: #cbd5e1;");

        card.getChildren().addAll(title, stats);
        return card;
    }

    private void setStatus(String message) {
        if (statusLabel != null) {
            statusLabel.setText(message);
        }
    }
}