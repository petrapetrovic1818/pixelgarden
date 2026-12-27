/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import communication.Receiver;
import communication.Sender;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import thread.ClientThread;

/**
 *
 * @author PC
 */
public class Server extends Thread{
    
    Sender sender;
    Receiver receiver;
    
    private int maxBrKlijenata;
    private List<String> korisnici = new ArrayList<>();

    public Server(int maxBrKlijenata) {
        this.maxBrKlijenata = maxBrKlijenata;
    }

    @Override
    public void run() {
        try{
            ServerSocket serverSocket = new ServerSocket(8080);
            while(true){
                Socket clientSocket = serverSocket.accept();
                ClientThread clientThread = new ClientThread(clientSocket, this);
                clientThread.start();
            }
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
    
    public synchronized void prijavi(String korisnickoIme) throws Exception{
        if(korisnickoIme == null || korisnickoIme.isEmpty())
            throw new Exception("Niste uneli korisnicko ime");
        if(korisnici.size() >= maxBrKlijenata)
            throw new Exception("Max broj klijenata je prekoracen.");
        if(korisnici.contains(korisnickoIme))
            throw new Exception("Korisnik vec ulogovan");
        korisnici.add(korisnickoIme);
    }

    public String izracunaj(String izraz) throws Exception {
        String[] delovi = izraz.split(";");
        int a;
        int b;
        try{
            a = Integer.parseInt(delovi[0]);
            b = Integer.parseInt(delovi[1]);
        }catch(NumberFormatException ex){
            throw new Exception("Operandi nisu dobrog formata");
        }
        if(delovi[2].equals("+"))
            return a + "" + delovi[2] + "" + b + "=" + String.valueOf(a+b);
        else if(delovi[2].equals("-"))
            return a + "" + delovi[2] + "" + b + "=" + String.valueOf(a-b);
        else if(delovi[2].equals("*"))
            return a + "" + delovi[2] + "" + b + "=" + String.valueOf(a*b);
        else if(delovi[2].equals("/")){
            if(b == 0)
                throw new Exception("Drugi operand ne sme biti 0");
            else{
            return a + "" + delovi[2] + "" + b + "=" + String.valueOf(a/b);
            }
        }
        else{
            throw new Exception("Neispravan format operacije");
        }
    }
    
}
