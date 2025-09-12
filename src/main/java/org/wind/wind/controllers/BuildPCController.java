package org.wind.wind.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.wind.wind.models.CPU;
import org.wind.wind.models.PC_Component;

public class BuildPCController {

    @FXML private TableView<PC_Component> componentTableView;
    @FXML private TableColumn<PC_Component, String> componentsModel;
    @FXML private TableColumn<PC_Component, String> componentsManufacturer;

    @FXML private Label componentsNameTitle;
    @FXML private Button cpuButton;
    @FXML private Button gpuButton;
    @FXML private Button ramButton;
    @FXML private Button mbButton;
    @FXML private Button diskButton;
    @FXML private Button caseButton;

    private final ObservableList<PC_Component> cpuList = FXCollections.observableArrayList(
            new CPU("Ryzen 5 2600", "AMD", 6),
            new CPU("i3 10100", "Intel", 4)
    );

    private final ObservableList<PC_Component> gpuList = FXCollections.observableArrayList(
            new PC_Component("RTX 3060", "NVIDIA"),
            new PC_Component("RX 6600", "AMD")
    );

    private final ObservableList<PC_Component> ramList = FXCollections.observableArrayList(
            new PC_Component("Corsair Vengeance 16GB", "Corsair"),
            new PC_Component("HyperX Fury 8GB", "Kingston")
    );

    private final ObservableList<PC_Component> mbList = FXCollections.observableArrayList(
            new PC_Component("B450 Tomahawk", "MSI"),
            new PC_Component("Z490 Aorus Elite", "Gigabyte")
    );

    private final ObservableList<PC_Component> diskList = FXCollections.observableArrayList(
            new PC_Component("Samsung 970 EVO 1TB", "Samsung"),
            new PC_Component("WD Blue 500GB", "Western Digital")
    );

    private final ObservableList<PC_Component> caseList = FXCollections.observableArrayList(
            new PC_Component("NZXT H510", "NZXT"),
            new PC_Component("Fractal Meshify C", "Fractal Design")
    );

    private void updateList(ObservableList<PC_Component> list, String title) {
        componentTableView.setItems(list);
        componentsNameTitle.setText(title);
    }

    @FXML
    public void onClickLeftPanelButton(ActionEvent event) {
        Button clickedButton = (Button) event.getSource();

        // Search the corresponding list based on the clicked button
        ObservableList<PC_Component> selectedList = switch (((Button) event.getSource()).getId()) {
            case "cpuButton" -> cpuList;
            case "mbButton" -> mbList;
            case "ramButton" -> ramList;
            case "diskButton" -> diskList;
            case "gpuButton" -> gpuList;
            case "caseButton" -> caseList;
            default -> FXCollections.observableArrayList();
        };



        updateList(selectedList, clickedButton.getText());
    }

    @FXML
    public void initialize() {

        componentsNameTitle.setText("CPU");
        componentsModel.setCellValueFactory(new PropertyValueFactory<>("model"));
        componentsManufacturer.setCellValueFactory(new PropertyValueFactory<>("manufacturer"));

        componentTableView.setItems(cpuList);

    }
}
