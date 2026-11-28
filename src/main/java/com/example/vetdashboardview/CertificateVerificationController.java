package com.example.vetdashboardview;

import com.example.simulatingoperationofakurbanicattlehut.*;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CertificateVerificationController {
    @FXML private ComboBox<String> g2CattleCombo;
    @FXML private TextField g2CertIdField;
    @FXML private CheckBox g2FmdCheck, g2AnthraxCheck;
    @FXML private Label g2StatusLabel;

    @FXML
    public void initialize() {
        List<CattleHealthRecord> records = readList("cattle_health.bin");
        g2CattleCombo.setItems(FXCollections.observableArrayList(
                records.stream().map(CattleHealthRecord::getCattleId).collect(Collectors.toList())));
    }

    @FXML
    public void handleG2VerifyCert(ActionEvent actionEvent) {
        String cid = g2CattleCombo.getValue();
        String certId = g2CertIdField.getText().trim();
        if (cid == null || certId.isEmpty()) {
            g2StatusLabel.setText("Select Cattle ID and enter Certificate ID.");
            return;
        }
        boolean verified = g2FmdCheck.isSelected() && g2AnthraxCheck.isSelected();
        List<CattleHealthRecord> all = readList("cattle_health.bin");
        for (CattleHealthRecord r : all) {
            if (r.getCattleId().equals(cid)) {
                r.setCertId(certId);
                r.setFmdVaccinated(g2FmdCheck.isSelected());
                r.setAnthraxVaccinated(g2AnthraxCheck.isSelected());
                r.setCertVerified(verified);
            }
        }
        writeList("cattle_health.bin", all);
        g2StatusLabel.setText(verified ? "Certificate " + certId + " VERIFIED for " + cid : "Incomplete vaccination for " + cid);
    }

    @SuppressWarnings("unchecked")
    private <T> List<T> readList(String path) {
        File f = new File(path);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) { return (List<T>) in.readObject(); }
        catch (Exception e) { return new ArrayList<>(); }
    }

    private <T> void writeList(String path, List<T> list) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path))) { out.writeObject(list); }
        catch (IOException e) { e.printStackTrace(); }
    }
}
```[cite: 11]
