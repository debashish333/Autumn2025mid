package com.example.advertisement2025;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;

public class AdvertismentViewController
{
    @javafx.fxml.FXML
    private TextField advidtextfield;
    @javafx.fxml.FXML
    private TableColumn<advertisment,Integer> advidtbleColumn;
    @javafx.fxml.FXML
    private TableColumn<advertisment,String> advtypetbleColumn;
    @javafx.fxml.FXML
    private TextField billamounttextfield;
    @javafx.fxml.FXML
    private TableColumn<advertisment,Integer> clientidtbleColumn;
    @javafx.fxml.FXML
    private TableColumn<advertisment,Float> billamounttbleColumn;
    @javafx.fxml.FXML
    private TableView<advertisment> advertismentTableView;
    @javafx.fxml.FXML
    private ComboBox<String> advtypecombobox;
    @javafx.fxml.FXML
    private TextField clientidtextfield;
    @javafx.fxml.FXML
    private Label outpurlabel;
    @javafx.fxml.FXML
    private DatePicker dob;
    @javafx.fxml.FXML
    private TableColumn<advertisment, Integer> deliveryDatetbleColumn;
    @javafx.fxml.FXML
    private ComboBox<String> isforcharitycombobox;

    ArrayList<advertisment>advertismentList;
    @javafx.fxml.FXML
    private TextField filterclientid;
    @javafx.fxml.FXML
    private ComboBox<String> filteradvcombobox;
    @javafx.fxml.FXML
    private TextField vattextid;

    @javafx.fxml.FXML
    public void initialize() {
        advertismentList= new ArrayList<advertisment>();

        advtypecombobox.getItems().addAll("print","audio","video","billbord");
        filteradvcombobox.getItems().addAll("print","audio","video","billbord");
        isforcharitycombobox.getItems().addAll("yes","no");

        //Integer advid, Integer clientid, Float billamount, Float vatpercrnt, String advtype, String isforcheraty, LocalDate deliverydate
        advidtbleColumn.setCellValueFactory(new PropertyValueFactory<>("advid"));
        advtypetbleColumn.setCellValueFactory(new PropertyValueFactory<>("advtype"));
        clientidtbleColumn.setCellValueFactory(new PropertyValueFactory<>("clientid"));
        billamounttbleColumn.setCellValueFactory(new PropertyValueFactory<>("billamount"));
        deliveryDatetbleColumn.setCellValueFactory(new PropertyValueFactory<>("deliverydate"));

    }

    @javafx.fxml.FXML
    public void validateAddbuttonONAction(ActionEvent actionEvent) {


       // if (vattextid.getText()==0.0f)

//        if (dob.getValue().isBefore(LocalDate.now())){
//            errorAlert("enter valid date");
//        }
//
//
//        advertisment co= new advertisment(
//
//                Integer.parseInt(advidtextfield.getText()),
//                Integer.parseInt(clientidtextfield.getText()),
//                Float.parseFloat(billamounttextfield.getText()),
//                Float.parseFloat(vattextid.getText()),
//                advtypecombobox.getValue(),
//                isforcharitycombobox.getValue(),
//                dob.getValue()
//
//
//        );
//
//        advertismentList.add(co);






        //Integer advid, Integer clientid, Float billamount, Float vatpercrnt, String advtype, String isforcheraty, LocalDate deliverydate

        float vat=0.0f;
        float vat1=5.0f;
        float vat2=10.0f;
        float vat3=15.0f;


        if (isforcharitycombobox.getValue().equals("yes")&& Float.parseFloat(vattextid.getText())!=vat){
            errorAlert("input right vat percent");
        }

        if (isforcharitycombobox.getValue().equals("no")&&advtypecombobox.getValue().equals("print")&&Float.parseFloat(vattextid.getText())!=vat1){
            errorAlert("input right vat percent");

        }
        if (isforcharitycombobox.getValue().equals("no")&&advtypecombobox.getValue().equals("audio")||advtypecombobox.getValue().equals("video")&&Float.parseFloat(vattextid.getText())!=vat2){
            errorAlert("input right vat percent");
        }
        if (isforcharitycombobox.getValue().equals("no")&&advtypecombobox.getValue().equals("billbord")&&Float.parseFloat(vattextid.getText())!=vat3){
            errorAlert("input right vat percent");

        }

        if (dob.getValue().isBefore(LocalDate.now())){
            errorAlert("inter valid date");
        }








//        if ("yes".equals(isforcharitycombobox.getValue())
//                && Float.parseFloat(vattextid.getText()) != vat) {
//            // your code here
//        }

        advertisment co = new advertisment(
                Integer.parseInt(advidtextfield.getText()),
                Integer.parseInt(clientidtextfield.getText()),
                Float.parseFloat(billamounttextfield.getText()),
                Float.parseFloat(vattextid.getText()),
                advtypecombobox.getValue(),
                isforcharitycombobox.getValue(),
                dob.getValue()      // remembeer



        );

        advertismentList.add(co);

    }

    @javafx.fxml.FXML
    public void filterbuttonONAction(ActionEvent actionEvent) {
//        advertismentTableView.getItems().clear();
//        for (advertisment co: advertismentList){
////                                remember the get value
//            if (filteradvcombobox.getValue().equals(co.getAdvtype())&& Integer.parseInt(filterclientid.getText())==co.getClientid())
//                advertismentTableView.getItems().add(co);
//
    //}


        advertismentTableView.getItems().clear();
        for (advertisment co: advertismentList){
            if (filteradvcombobox.getValue().equals(co.getAdvtype())&&Integer.parseInt(filterclientid.getText())==co.getClientid()){
                advertismentTableView.getItems().add(co);

            }
        }



    }

    @javafx.fxml.FXML
    public void shownoofAdvertsmentbuttonONAction(ActionEvent actionEvent) {

//     // remember
//        int count = 0;
//        for (advertisment co: advertismentList){
//            if (isforcharitycombobox.getValue().equals("yes")){
//                count++;
//            }
//
//            outpurlabel.setText(String.valueOf(count));
//        }



        int count=0;
        for (advertisment co : advertismentList){
            if (isforcharitycombobox.getValue().equals("yes")){
                count++;
            }
            if (isforcharitycombobox.getValue().equals("no")){
                infoAlert("no advertisment made for charity");

            }
        }
        outpurlabel.setText(String.valueOf(count));
    }

//    public void errorAlert(String w){
//        Alert a =new Alert(Alert.AlertType.ERROR);
//        a.setContentText(w);
//        a.showAndWait();
//        }

    public void errorAlert(String e){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(e);
        a.showAndWait();
    }
    public void infoAlert(String i){
        Alert j = new Alert(Alert.AlertType.INFORMATION);
        j.setContentText(i);
        j.showAndWait();
    }
}