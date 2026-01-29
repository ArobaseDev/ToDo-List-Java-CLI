package com.arodev.todo.ui;

import com.arodev.todo.Task;
import com.arodev.todo.TaskService;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.SplitPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ListView;
import javafx.scene.control.ListCell;
import javafx.scene.control.TextInputDialog;
import java.util.Optional;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.scene.control.Alert;
import javafx.stage.Modality;
import javafx.geometry.Insets;
import javafx.scene.layout.HBox;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ComboBox;
import com.arodev.todo.Priority;
import com.arodev.todo.dto.TaskUpdateData;




public class TodoApp extends Application {
    private TaskService taskService = new TaskService();
    Task task1 = taskService.createTask("This is my Task 1", "This is a sample task.");
    Task task2 = taskService.createTask("This is my Task 2", "This is another sample task.");
    Task task3 = taskService.createTask("This is my Task 3", "This is yet another sample task.");
    Task task4 = taskService.createTask("This is my Task 4", "This is a fourth sample task.");

    

    @Override
    public void start(Stage stage) {
        SplitPane splitPane = new SplitPane();
        Pane leftPane = new Pane();
        Pane rightPane = new Pane();
        Label titleApp = new Label("Gestionnaire de tâches – JavaFX");
        Label subtitle = new Label("Une application simple et efficace pour gérer vos tâches");
        Button addButton = new Button("Ajouter une tâche");
        Button removeButton = new Button("Supprimer une tâche");
        Button showButton = new Button("Afficher les tâches");
        Button updateButton = new Button("Mettre à jour une tâche");
        Button completeButton = new Button("Marquer comme terminée");
        


        
        ObservableList<Task> tasks = FXCollections.observableArrayList();

        ListView<Task> taskListView = new ListView<>(tasks);
        taskListView.setPrefWidth(320);
        taskListView.setPrefHeight(300);
        taskListView.setStyle("-fx-background-color: #969292ff;");

        addButton.setOnAction(e -> {
            // Nouveau Stage pour la popup
            Stage dialog = new Stage();
            dialog.setTitle("Ajouter une nouvelle tâche");

            // Contenu : VBox avec spacing
            VBox vbox = new VBox(10);
            vbox.setPadding(new Insets(10));

            // Champs pour titre et description
            Label titleLabel = new Label("Titre de la tâche :");
            TextField titleField = new TextField();
            Label descLabel = new Label("Description :");
            TextArea descField = new TextArea();
            descField.setPrefRowCount(4);

            // Bouton Valider
            Button validateBtn = new Button("Ajouter");
            validateBtn.setDefaultButton(true);

            // Bouton Annuler
            Button cancelBtn = new Button("Annuler");
            cancelBtn.setOnAction(ev -> dialog.close());

            // Action du bouton
            validateBtn.setOnAction(ev -> {
                String title = titleField.getText().trim();
                String description = descField.getText().trim();

                if (!title.isEmpty()) {
                    // Création de la tâche
                    Task newTask = taskService.createTask(title, description);

                    // Mise à jour de l'ObservableList pour ListView
                    tasks.setAll(taskService.getAllTasks());

                    // Fermer la popup
                    dialog.close();
                } else {
                    // Alerte si titre vide
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Attention");
                    alert.setHeaderText("Titre manquant");
                    alert.setContentText("Veuillez saisir un titre pour la tâche.");
                    alert.showAndWait();
                }
            });

            // Bloc des boutons
            HBox buttonBox = new HBox(10);
            buttonBox.getChildren().addAll(validateBtn, cancelBtn);

            // Construction de la scène
            vbox.getChildren().addAll(titleLabel, titleField, descLabel, descField, buttonBox);
            Scene scene = new Scene(vbox);
            dialog.setScene(scene);

            // Popup modal (bloque la fenêtre principale)
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.showAndWait();
        });

        showButton.setOnAction(e -> {
            System.out.println(taskService.getAllTasks());

            tasks.setAll(taskService.getAllTasks());
            // taskListView.refresh();
        });

        removeButton.setOnAction(e -> {

            Task selectedTask = taskListView.getSelectionModel().getSelectedItem();

            if (selectedTask == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Aucune sélection");
                alert.setHeaderText("Aucune tâche sélectionnée");
                alert.setContentText("Veuillez sélectionner une tâche à supprimer.");
                alert.showAndWait();
                return;
            }

            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Confirmation");
            confirm.setHeaderText("Supprimer la tâche ?");
            confirm.setContentText(
                "Titre : " + selectedTask.getTitle()
            );

            Optional<ButtonType> result = confirm.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                taskService.removeTaskById(selectedTask.getId());
                tasks.remove(selectedTask);
            }
        });

        completeButton.setOnAction(e -> {

            Task selectedTask = taskListView.getSelectionModel().getSelectedItem();

            if (selectedTask == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Aucune sélection");
                alert.setHeaderText("Aucune tâche sélectionnée");
                alert.setContentText("Veuillez sélectionner la tâche à compléter.");
                alert.showAndWait();
                return;
            }

            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Confirmation");
            confirm.setHeaderText("Terminer la tâche ?");
            confirm.setContentText(
                "Titre : " + selectedTask.getTitle()
            );

            Optional<ButtonType> result = confirm.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                taskService.completeTask(selectedTask.getId());
                // tasks.remove(selectedTask);
                tasks.setAll(taskService.getAllTasks());
            }
        });

        updateButton.setOnAction(e -> {

            Task selectedTask = taskListView.getSelectionModel().getSelectedItem();

            if (selectedTask == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Aucune sélection");
                alert.setHeaderText("Aucune tâche sélectionnée");
                alert.setContentText("Veuillez sélectionner une tâche à modifier.");
                alert.showAndWait();
                return;
            }

            // Ouvrir une boîte de dialogue pour modifier la tâche
            Dialog<Void> dialog = new Dialog<>();
            dialog.setTitle("Modifier la tâche");

            VBox vbox = new VBox(10);
            TextField titleField = new TextField(selectedTask.getTitle());
            TextArea descField = new TextArea(selectedTask.getDescription());
            // Gérer les priorités
            ComboBox<Priority> priorityComboBox = new ComboBox<>();
            priorityComboBox.getItems().addAll(Priority.values());
            priorityComboBox.setValue(selectedTask.getPriority());
            vbox.getChildren().addAll(new Label("Titre:"), titleField, new Label("Description:"), descField, new Label("Priorité:"), priorityComboBox);

            ButtonType validateBtn = new ButtonType("Valider", ButtonBar.ButtonData.OK_DONE);
            ButtonType cancelBtn = new ButtonType("Annuler", ButtonBar.ButtonData.CANCEL_CLOSE);
            dialog.getDialogPane().getButtonTypes().addAll(validateBtn, cancelBtn);

            dialog.setResultConverter(dialogButton -> {
                if (dialogButton == validateBtn) {
                    System.out.println(selectedTask);
                    System.out.println("Updating task...");
                    System.out.println("New title: " + titleField.getText());
                    System.out.println("New description: " + descField.getText());
                    System.out.println("New priority: " + priorityComboBox.getValue());

                    // Création de l'objet de transport de type TaskUpdateData mis à jour et qui est de type objet et non Task
                    TaskUpdateData taskUpdateData = new TaskUpdateData();
                    taskUpdateData.setTitle(titleField.getText());
                    taskUpdateData.setDescription(descField.getText());
                    taskUpdateData.setPriority(priorityComboBox.getValue());

                    taskService.updateTask(selectedTask.getId(), taskUpdateData);
                    tasks.setAll(taskService.getAllTasks());
                }
                return null;
            });

            dialog.getDialogPane().setContent(vbox);
            dialog.showAndWait();
        });
        

        taskListView.setCellFactory(lv -> new ListCell<Task>() {
            @Override
            protected void updateItem(Task task, boolean empty) {
                super.updateItem(task, empty);
                if (empty || task == null) {
                    setText(null);
                } else {
                    String status = task.isCompleted() ? "[✓]" : "[ ]";
                    setText(status + " " + task.getTitle() + " (Priorité: " + task.getPriority() + ")");
                }
            }
        });



        titleApp.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #304861ff; -fx-text-alignment: center; -fx-padding: 10px; -fx-background-color: #f2d4d4ff; -fx-margin: 50px;-fx-margin-top:120px; -fx-width: 100%;");

        subtitle.setStyle("-fx-font-size: 14px; -fx-font-weight: normal; -fx-text-fill: #b0c3d7ff; -fx-text-alignment: center; -fx-padding: 5px;");
        subtitle.setTextAlignment(TextAlignment.CENTER);
        leftPane.setStyle("-fx-background-color: #f0f0f0; -fx-width: 300px;");
        rightPane.setStyle("-fx-background-color: #969292ff;");

        VBox titleContainer = new VBox(10);
        titleContainer.setPrefWidth(400);
        titleContainer.setPrefHeight(100);
        titleContainer.setStyle("-fx-background-color: #2e7698ff; -fx-padding: 10px; -fx-alignment: center;");

        titleContainer.getChildren().addAll(titleApp, subtitle);
        titleContainer.setAlignment(Pos.CENTER);

        VBox leftContainer = new VBox(20);
        leftContainer.getChildren().addAll(addButton, removeButton, showButton, completeButton, updateButton);
        leftContainer.setAlignment(Pos.CENTER);

        VBox rightContainer = new VBox(10);
        rightContainer.setAlignment(Pos.CENTER);
        rightContainer.setStyle("-fx-padding: 10px; -fx-background-color: #969292ff;");
        rightContainer.getChildren().add(taskListView);

        rightPane.getChildren().add(rightContainer);


        VBox root = new VBox(10);
        root.setAlignment(Pos.TOP_CENTER);
        root.getChildren().addAll(titleContainer, leftContainer);

        leftPane.getChildren().add(root);
        splitPane.getItems().addAll(leftPane, rightPane);

        Scene scene = new Scene(splitPane, 800, 400);

        stage.setTitle("Todo App");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

    
}
