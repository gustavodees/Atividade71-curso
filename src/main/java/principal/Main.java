package principal;


import java.io.*;

public class Main {
    public static void main(String[] args) {
        String[] lines = new String[]{"Good morning" , "Good afternoon" , "Good night"};
        String path = "C:\\Users\\gusta\\OneDrive\\Área de Trabalho\\teste\\out.txt"; // local do arquivo .txt no seu armazenamento local.

        try(BufferedWriter bw = new BufferedWriter(new FileWriter(path, true))){

            for(String line : lines){
                bw.write(line);
                bw.newLine();

            }
        }
        catch(IOException e){
            System.out.println("Error: "+ e.getMessage());
        }
        
    }
}