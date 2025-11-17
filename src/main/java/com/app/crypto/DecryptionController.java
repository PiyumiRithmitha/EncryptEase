package com.app.crypto;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.io.IOException;
import java.util.HashSet;

public class DecryptionController {
    @FXML
    public TextField getDecryptText;
    public TextField getDecryptKey;
    public Label emptyFiledError;
    public Label keyDigitsError;
    public Label keyDigitsError2;
    public TextArea decryptResult;
    public Label noContent;

    @FXML
    public void decryption(){
        String dText=getDecryptText.getText().replaceAll("\\s+","");
        String dKey=getDecryptKey.getText().replaceAll("\\s+","");

        if(!dText.isEmpty() && !dKey.isEmpty()){
            if(dKey.matches("\\d+")){
                if(repeatedDigitsCheck(dKey)){
                    emptyFiledError.setVisible(false);
                    keyDigitsError.setVisible(false);
                    keyDigitsError2.setVisible(true);
                    Toolkit.getDefaultToolkit().beep();
                }else{
                    emptyFiledError.setVisible(false);
                    keyDigitsError.setVisible(false);
                    keyDigitsError2.setVisible(false);
                    //sucess from here
                    TranspositionCipher cipher=new TranspositionCipher();
                    cipher.setText(dText);
                    cipher.setKey(dKey);
                    String result= cipher.decryption();
                    decryptResult.setText(result);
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

    public static Boolean repeatedDigitsCheck(String input){
        HashSet<Character> Digits=new HashSet<>();
        for(char i:input.toCharArray()){
            if(Digits.contains(i)){
                return true;
            }
            Digits.add(i);
        }
        return false;
    }

    @FXML
    public void copyContent(){
        String result=decryptResult.getText();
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
