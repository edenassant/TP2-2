package sio.tp2;

import javafx.application.Platform;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import sio.tp2.Model.RendezVous;

import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.util.TreeMap;

public class TP2Controller implements Initializable {

    private TreeMap<String, TreeMap<String, RendezVous>> monPlanning;
    TreeItem root;
    @FXML
    private TextField txtNomPatient;
    @FXML
    private ComboBox cboNomPathologie;
    @FXML
    private TreeView tvPlanning;
    @FXML
    private DatePicker dpDateRdv;
    @FXML
    private Spinner spHeure;
    @FXML
    private Spinner spMinute;
    @FXML
    private Button cmdValider;

    @FXML
    public void cmdValiderClicked(Event event)
    {
       Alert alert = new Alert(Alert.AlertType.ERROR);
       alert.setTitle("Erreur de saisie");
       alert.setHeaderText(null);
        if (txtNomPatient.getText().isEmpty()) {
            alert.setContentText("Veuillez entrer le nom du patient");
            alert.showAndWait();
        } else {
            if (dpDateRdv.getValue()==null) {
                alert.setContentText("Veuillez entrer une date");
                alert.showAndWait();
            }

            else {

                String date = dpDateRdv.getValue().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                String heure = spHeure.getValue().toString()+ ":"+ spMinute.getValue();


                RendezVous rendezVous= new RendezVous(txtNomPatient.getText(),
                        cboNomPathologie.,date, heure);


                if (!monPlanning.containsKey(date)) {
                    monPlanning.put(date ,new TreeMap<>());
                }

                monPlanning.get(date).put(heure,rendezVous);

            }


        TreeItem TreeItem = new TreeItem("Mon planning");


            if(monPlanning.containsKey(dpDateRdv.getValue().toString())) {
                for(RendezVous rendezVous : monPlanning.get(dpDateRdv).values()){



                    TreeItem noeudHeure = new TreeItem(rendezVous.getHeureRdv());
                    TreeItem noeudNom = new TreeItem(rendezVous.getNomPatient());
                    TreeItem noeudPathologie = new TreeItem(rendezVous.getNomPathologie());



                   noeudHeure.getChildren().add(noeudNom);
                    noeudNom.getChildren().add(noeudPathologie);
                    noeudDate.getChildren().add(noeudHeure);



                }
                root.getChildren().add(noeudDate);
            }
tvPlanning.setRoot(root);
        }

        }








    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        monPlanning = new TreeMap<>();
        root = new TreeItem("Mon planning");
        tvPlanning.setRoot(root);
        cboNomPathologie.getItems().addAll("Angine","Grippe","Covid","Gastro");
        cboNomPathologie.getSelectionModel().selectFirst();
        SpinnerValueFactory spinnerValueFactoryHeure = new SpinnerValueFactory.IntegerSpinnerValueFactory(8,19,8,1);
        spHeure.setValueFactory(spinnerValueFactoryHeure);
        SpinnerValueFactory spinnerValueFactoryMinute = new SpinnerValueFactory.IntegerSpinnerValueFactory(0,45,0,15);
        spMinute.setValueFactory(spinnerValueFactoryMinute);
    }
}