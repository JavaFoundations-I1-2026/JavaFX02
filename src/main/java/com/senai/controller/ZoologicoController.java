package com.senai.controller;

import com.senai.model.Animal;
import com.senai.model.Cachorro;
import com.senai.model.Gato;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class ZoologicoController {

    //Mapeamento dos elementos do arquivo fxml
    @FXML
    ComboBox<String> cmbTipo;
    @FXML
    TextField txtNome;
    @FXML
    TextField txtIdade;
    @FXML
    ListView<Animal> lstAnimais;
    @FXML
    TextArea txtSaida;

    ObservableList<Animal> animais = FXCollections.observableArrayList();


    @FXML
    void initialize(){
        //Cria uma lista de tipos de animais para o ComboBox
        ArrayList<String> tipos = new ArrayList<>();
        tipos.add("Cachorro");
        tipos.add("Gato");
        tipos.add("Vaca");
        tipos.add("Macaco");

        //Adicionar a lista de tipos ao ComboBox
        cmbTipo.setItems(FXCollections.observableArrayList(tipos));
        //Definir o valor inicial do ComboBox
        cmbTipo.getSelectionModel().selectFirst();

        lstAnimais.setItems(animais);

    }


    public void onAdicionar() {
        //Obter informações do formulario
        String nome = txtNome.getText();
        int idade = Integer.parseInt(txtIdade.getText());
        String tipo = cmbTipo.getValue();

        Animal animal;

        if(tipo.equals("Cachorro")){
            animal = new Cachorro(nome, idade);
        }
        else if(tipo.equals("Gato")){
            animal = new Gato(nome, idade);
        }

        animais.add(animal);

        /// PARAMOS AQUI
        

    }

    public void onEmitirSom() {

    }
}
