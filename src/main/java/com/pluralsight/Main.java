package com.pluralsight;

import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
       try {
           Scanner scanner = new Scanner(System.in);

           //prompting the user
           System.out.print("Enter the name of the story that you want to read: ");

           //Dynamically adding the folder to whatever the user types.
           String stories = "Stories/" + scanner.nextLine();




           // create a BufferedReader to manage input stream
           BufferedReader bufReader = new BufferedReader(new FileReader(stories));

           String line;

           // read until there is no more data
           while ((line = bufReader.readLine()) != null) {
               System.out.println(line);

           }
           bufReader.close();

       }catch (IOException e){
           System.out.println(" error");

           //Used to print the actual issue.
           System.out.println(e.getMessage());
       }
    }
}
