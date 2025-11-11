package controller;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import com.mycompany.latihanjavafx.model.Recipe;

public class FXMLController implements Initializable {

    // 🔹 Hubungkan komponen dari FXML
    @FXML
    private TextField txtNama;

    @FXML
    private DatePicker dateTanggal;

    @FXML
    private TextArea txtDeskripsi;

    @FXML
    private TableView<Recipe> tblResep;

    @FXML
    private TableColumn<Recipe, String> colNama;

    @FXML
    private TableColumn<Recipe, String> colTanggal;

    @FXML
    private TableColumn<Recipe, String> colDeskripsi;

    // 🔹 List untuk menyimpan data resep
    private ObservableList<Recipe> listResep;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Inisialisasi list dan kolom tabel
        listResep = FXCollections.observableArrayList();

        colNama.setCellValueFactory(data -> data.getValue().namaProperty());
        colTanggal.setCellValueFactory(data -> data.getValue().tanggalProperty());
        colDeskripsi.setCellValueFactory(data -> data.getValue().deskripsiProperty());

        tblResep.setItems(listResep);
    }

    // 🔹 Method yang dipanggil saat tombol "Tambah" diklik
    @FXML
    private void handleTambah() {
        String nama = txtNama.getText();
        LocalDate tanggal = dateTanggal.getValue();
        String deskripsi = txtDeskripsi.getText();

        // Validasi sederhana
        if (nama.isEmpty() || tanggal == null) {
            showAlert("Isi nama dan tanggal terlebih dahulu!");
            return;
        }

        // Tambahkan ke list
        Recipe resepBaru = new Recipe(nama, tanggal.toString(), deskripsi);
        listResep.add(resepBaru);

        // Kosongkan input
        txtNama.clear();
        dateTanggal.setValue(null);
        txtDeskripsi.clear();
    }

    // 🔹 Fungsi bantu untuk menampilkan alert
    private void showAlert(String pesan) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Peringatan");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}
