package test.example.controller;

import javafx.collections.*;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import test.example.db.StudentDao;
import test.example.model.Student;

public class MainController {

    @FXML private TableView<Student> table;
    @FXML private TableColumn<Student, Integer> colId;
    @FXML private TableColumn<Student, String> colFirst;
    @FXML private TableColumn<Student, String> colLast;
    @FXML private TableColumn<Student, Integer> colAge;
    @FXML private TableColumn<Student, String> colEmail;
    @FXML private TableColumn<Student, String> colMajor;
    @FXML private TableColumn<Student, Double> colGpa;
    @FXML private TableColumn<Student, String> colYear;

    @FXML private TextField tfFirstName;
    @FXML private TextField tfLastName;
    @FXML private TextField tfAge;
    @FXML private TextField tfEmail;
    @FXML private TextField tfMajor;
    @FXML private TextField tfGpa;
    @FXML private TextField tfYear;
    @FXML private TextField tfSearch;

    @FXML private ProgressBar progressBar;
    @FXML private Label lblStatus;

    private final StudentDao dao = new StudentDao();
    private final ObservableList<Student> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colFirst.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        colLast.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colMajor.setCellValueFactory(new PropertyValueFactory<>("major"));
        colGpa.setCellValueFactory(new PropertyValueFactory<>("gpa"));
        colYear.setCellValueFactory(new PropertyValueFactory<>("enrollmentYear"));
        table.setItems(data);

        // Клік на рядок — заповнює форму
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, s) -> {
            if (s != null) fillForm(s);
        });

        // Пошук при зміні тексту (асинхронно)
        tfSearch.textProperty().addListener((obs, old, val) -> searchAsync(val));

        loadAsync();
    }

    // ── Асинхронне завантаження з progressBar ──
    private void loadAsync() {
        Task<ObservableList<Student>> task = new Task<>() {
            @Override
            protected ObservableList<Student> call() throws Exception {
                updateMessage("Завантаження...");
                return FXCollections.observableArrayList(dao.findAll());
            }
        };

        progressBar.progressProperty().bind(task.progressProperty());
        lblStatus.textProperty().bind(task.messageProperty());

        task.setOnSucceeded(e -> {
            data.setAll(task.getValue());
            progressBar.progressProperty().unbind();
            progressBar.setProgress(1.0);
            lblStatus.textProperty().unbind();
            lblStatus.setText("Завантажено: " + data.size() + " записів");
        });

        task.setOnFailed(e -> lblStatus.setText("Помилка завантаження!"));

        new Thread(task, "load-thread").start();
    }

    // ── Асинхронний пошук ──
    private void searchAsync(String query) {
        Task<ObservableList<Student>> task = new Task<>() {
            @Override
            protected ObservableList<Student> call() throws Exception {
                if (query == null || query.isBlank()) {
                    return FXCollections.observableArrayList(dao.findAll());
                }
                return FXCollections.observableArrayList(dao.search(query));
            }
        };

        task.setOnSucceeded(e -> {
            data.setAll(task.getValue());
            lblStatus.setText("Знайдено: " + data.size() + " записів");
        });

        new Thread(task, "search-thread").start();
    }

    @FXML
    private void onAdd() {
        try {
            Student s = buildFromForm(0);
            dao.insert(s);
            clearForm();
            loadAsync();
            lblStatus.setText("✓ Студента додано");
        } catch (Exception e) {
            lblStatus.setText("Помилка: " + e.getMessage());
        }
    }

    @FXML
    private void onUpdate() {
        Student selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) { lblStatus.setText("Виберіть студента!"); return; }
        try {
            Student s = buildFromForm(selected.getId());
            dao.update(s);
            loadAsync();
            lblStatus.setText("✓ Оновлено");
        } catch (Exception e) {
            lblStatus.setText("Помилка: " + e.getMessage());
        }
    }

    @FXML
    private void onDelete() {
        Student selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) { lblStatus.setText("Виберіть студента!"); return; }
        try {
            dao.delete(selected.getId());
            data.remove(selected);
            clearForm();
            lblStatus.setText("✓ Видалено");
        } catch (Exception e) {
            lblStatus.setText("Помилка: " + e.getMessage());
        }
    }

    @FXML
    private void onClear() { clearForm(); }

    private Student buildFromForm(int id) {
        return new Student(
              id,
              tfFirstName.getText(),
              tfLastName.getText(),
              Integer.parseInt(tfAge.getText()),
              tfEmail.getText(),
              tfMajor.getText(),
              Double.parseDouble(tfGpa.getText()),
              tfYear.getText());
    }

    private void fillForm(Student s) {
        tfFirstName.setText(s.getFirstName());
        tfLastName.setText(s.getLastName());
        tfAge.setText(String.valueOf(s.getAge()));
        tfEmail.setText(s.getEmail());
        tfMajor.setText(s.getMajor());
        tfGpa.setText(String.valueOf(s.getGpa()));
        tfYear.setText(s.getEnrollmentYear());
    }

    private void clearForm() {
        tfFirstName.clear(); tfLastName.clear(); tfAge.clear();
        tfEmail.clear(); tfMajor.clear(); tfGpa.clear(); tfYear.clear();
        table.getSelectionModel().clearSelection();
    }
}