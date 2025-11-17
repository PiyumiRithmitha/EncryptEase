package com.app.crypto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class TranspositionCipher {
    private String Text;
    private String Key;

    public void setText(String Text) {
        this.Text = Text;
    }

    public void setKey(String Key) {
        this.Key = Key;
    }

    public String enryption(){
        int numRows=(int) Math.ceil((double) Text.length()/Key.length());
        int numCols=Key.length();

        char[][] matrix=new char[numRows][numCols];
        int textIndex=0;
        for(int row=0; row < numRows; row++){
            for(int col=0; col < numCols; col++){
                if(textIndex<Text.length()){
                    matrix[row][col]=Text.charAt(textIndex++);
                }else{
                    matrix[row][col]='X';
                }
            }
        }

        /*check the matrix working
        for (char[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }*/

        List<int[]> keyOrderWithIndex = new ArrayList<>();
        for (int i = 0; i < Key.length(); i++) {
            int digit = Character.getNumericValue(Key.charAt(i));
            keyOrderWithIndex.add(new int[]{digit, i});
        }
        keyOrderWithIndex.sort(Comparator.comparingInt(a -> a[0]));

        StringBuilder encryptedText = new StringBuilder();
        for(int[] keyPair : keyOrderWithIndex){
            int colIndex=keyPair[1];
            for(int row=0; row<numRows; row++){
                encryptedText.append(matrix[row][colIndex]);
            }
        }
        return encryptedText.toString().toUpperCase();
    }

    public String decryption(){
        int numRows=(int) Math.ceil((double) Text.length()/Key.length());
        int numCols=Key.length();

        char[][] matrix=new char[numRows][numCols];

        List<int[]> keyOrderWithIndex = new ArrayList<>();
        for (int i = 0; i < Key.length(); i++) {
            int digit = Character.getNumericValue(Key.charAt(i));
            keyOrderWithIndex.add(new int[]{digit, i});
        }
        keyOrderWithIndex.sort(Comparator.comparingInt(a -> a[0]));

        int textIndex=0;
        for(int[] keyPair : keyOrderWithIndex){
            int colIndex=keyPair[1];
            for(int row=0; row<numRows; row++){
                matrix[row][colIndex]=Text.charAt(textIndex++);
            }
        }
         /*check the matrix working
        for (char[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }*/

        StringBuilder decryptedText = new StringBuilder();
        for(int row=0; row<numRows; row++){
            for(int col=0; col<numCols; col++){
                decryptedText.append(matrix[row][col]);
            }
        }
        return decryptedText.toString().toUpperCase();
    }
}
