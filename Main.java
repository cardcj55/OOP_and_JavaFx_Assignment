import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    private final ObservableList<Student> students = FXCollections.observableArrayList();
    private int nextId = 1;

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();

        MenuBar menuBar = new MenuBar();

        Menu fileMenu = new Menu("File");
        fileMenu.getItems().addAll(new MenuItem("New"), new MenuItem("Open"), new MenuItem("Exit"));

        Menu editMenu = new Menu("Edit");
        editMenu.getItems().addAll(new MenuItem("Add"), new MenuItem("Delete"), new MenuItem("Edit"));

        Menu themeMenu = new Menu("Theme");
        themeMenu.getItems().addAll(new MenuItem("Light"), new MenuItem("Dark"));

        Menu helpMenu = new Menu("Help");
        helpMenu.getItems().add(new MenuItem("About"));

        menuBar.getMenus().addAll(fileMenu, editMenu, themeMenu, helpMenu);
        root.setTop(menuBar);

        VBox leftPanel = new VBox();
        leftPanel.getStyleClass().add("left-panel");

        ImageView profileIcon = new ImageView("https://cdn-icons-png.flaticon.com/512/149/149071.png");
        profileIcon.setFitWidth(115);
        profileIcon.setFitHeight(115);
        profileIcon.setPreserveRatio(true);

        leftPanel.getChildren().add(profileIcon);

        TableView<Student> table = new TableView<>();
        table.setItems(students);

        TableColumn<Student, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setPrefWidth(45);

        TableColumn<Student, String> firstCol = new TableColumn<>("First Name");
        firstCol.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        firstCol.setPrefWidth(120);

        TableColumn<Student, String> lastCol = new TableColumn<>("Last Name");
        lastCol.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        lastCol.setPrefWidth(120);

        TableColumn<Student, String> deptCol = new TableColumn<>("Department");
        deptCol.setCellValueFactory(new PropertyValueFactory<>("department"));
        deptCol.setPrefWidth(120);

        TableColumn<Student, String> majorCol = new TableColumn<>("Major");
        majorCol.setCellValueFactory(new PropertyValueFactory<>("major"));
        majorCol.setPrefWidth(120);

        TableColumn<Student, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        emailCol.setPrefWidth(150);

        table.getColumns().addAll(idCol, firstCol, lastCol, deptCol, majorCol, emailCol);

        TextField firstNameField = new TextField();
        firstNameField.setPromptText("First Name");

        TextField lastNameField = new TextField();
        lastNameField.setPromptText("Last Name");

        TextField departmentField = new TextField();
        departmentField.setPromptText("Department");

        TextField majorField = new TextField();
        majorField.setPromptText("Major");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TextField imageField = new TextField();
        imageField.setPromptText("imageURL");

        Button clearButton = new Button("Clear");
        Button addButton = new Button("Add");
        Button deleteButton = new Button("Delete");
        Button editButton = new Button("Edit");

        VBox rightPanel = new VBox(8);
        rightPanel.getStyleClass().add("right-panel");
        rightPanel.getChildren().addAll(
                firstNameField,
                lastNameField,
                departmentField,
                majorField,
                emailField,
                imageField,
                new Region(),
                clearButton,
                addButton,
                deleteButton,
                editButton
        );

        VBox.setVgrow(rightPanel.getChildren().get(6), Priority.ALWAYS);

        HBox centerLayout = new HBox();
        centerLayout.getChildren().addAll(leftPanel, table, rightPanel);

        HBox.setHgrow(table, Priority.ALWAYS);

        root.setCenter(centerLayout);

        Pane bottomBar = new Pane();
        bottomBar.getStyleClass().add("bottom-bar");
        root.setBottom(bottomBar);

        addButton.setOnAction(e -> {
            students.add(new Student(
                    String.valueOf(nextId++),
                    firstNameField.getText(),
                    lastNameField.getText(),
                    departmentField.getText(),
                    majorField.getText(),
                    emailField.getText()
            ));
            clearFields(firstNameField, lastNameField, departmentField, majorField, emailField, imageField);
        });

        clearButton.setOnAction(e ->
                clearFields(firstNameField, lastNameField, departmentField, majorField, emailField, imageField)
        );

        deleteButton.setOnAction(e -> {
            Student selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                students.remove(selected);
            }
        });

        editButton.setOnAction(e -> {
            Student selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.setFirstName(firstNameField.getText());
                selected.setLastName(lastNameField.getText());
                selected.setDepartment(departmentField.getText());
                selected.setMajor(majorField.getText());
                selected.setEmail(emailField.getText());
                table.refresh();
            }
        });

        table.setOnMouseClicked(e -> {
            Student selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                firstNameField.setText(selected.getFirstName());
                lastNameField.setText(selected.getLastName());
                departmentField.setText(selected.getDepartment());
                majorField.setText(selected.getMajor());
                emailField.setText(selected.getEmail());
            }
        });

        Scene scene = new Scene(root, 900, 600);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        stage.setTitle("FSC CSC325 _ Full Stack Project");
        stage.setScene(scene);
        stage.show();
    }

    private void clearFields(TextField... fields) {
        for (TextField field : fields) {
            field.clear();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}