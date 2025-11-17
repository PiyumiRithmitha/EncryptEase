package com.app.crypto;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.io.IOException;

public class EncryptionController {
    @FXML
    public TextField getEncryptText;
    public TextArea encryptResult;
    public TextField getEncryptKey;
    public Label emptyFiledError;
    public Label keyDigitsError;
    public Label keyDigitsError2;
    public Label noContent;

    @FXML
    public void encryption(){
        String eText=getEncryptText.getText().replaceAll("\\s+","");
        String eKey=getEncryptKey.getText().replaceAll("\\s+","");

        if(!eText.isEmpty() && !eKey.isEmpty()){
            if(eKey.matches("\\d+")){
                if(DecryptionController.repeatedDigitsCheck(eKey)){
                    emptyFiledError.setVisible(false);
                    keyDigitsError.setVisible(false);
                    keyDigitsError2.setVisible(true);
                    Toolkit.getDefaultToolkit().beep();
                }else{
                    emptyFiledError.setVisible(false);
                    keyDigitsError.setVisible(false);
                    keyDigitsError2.setVisible(false);
                    //sucess start from here
                    TranspositionCipher cipher=new TranspositionCipher();
                    cipher.setText(eText);
                    cipher.setKey(eKey);
                    String result=cipher.enryption();
                    encryptResult.setText(result);
                }
            }else{
                emptyFiledError.setVisible(false);
                keyDigitsError.setVisible(true);
                keyDigitsError2.setVisible(false);
                Toolkit.getDefaultToolkit().beep();
            }
        }else{
            emptyFiledError.setVisible(true);
            keyDigitsError.setVisible(false);
            keyDigitsError2.setVisible(false);
            Toolkit.getDefaultToolkit().beep();
        }

    }
    @FXML
    public void copyContent(){
        String result=encryptResult.getText();
        if(!result.isEmpty()){
            noContent.setVisible(false);
            StringSelection stringSelection=new StringSelection(result);
            Clipboard clipboard=Toolkit.getDefaultToolkit().getSystemClipboard();
            clipboard.setContents(stringSelection,null);
        }else{
            noContent.setVisible(true);
            Toolkit.getDefaultToolkit().beep();
        }
    }
    @FXML
    public void goToHome(ActionEvent event){
        try{
            FXMLLoader fxmlLoader=new FXMLLoader(getClass().getResource("Selection.fxml"));
            Parent root=fxmlLoader.load();
            Scene scene=new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        }catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


}
