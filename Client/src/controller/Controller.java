/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import communication.Operacija;
import communication.Receiver;
import communication.Request;
import communication.Response;
import communication.Sender;
import java.io.IOException;
import java.net.Socket;

/**
 *
 * @author PC
 */
public class Controller {
    
    private Socket socket;
    private Sender sender;
    private Receiver receiver;
    
    private static Controller instance;

    private Controller() throws IOException {
        this.socket = new Socket("127.0.0.1", 8080);
        this.sender = new Sender(socket);
        this.receiver = new Receiver(socket);
    }
    
    public static Controller getInstance() throws IOException{
        if(instance == null)
            instance = new Controller();
        return instance;
    }
    
    public String prijavi(String korisnickoIme) throws Exception{
        Request request = new Request(Operacija.LOGIN, korisnickoIme);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if(response.getException() == null){
            return (String) response.getResult();
        }
        else
            throw response.getException();
    }
    
    public String izracunaj(String izraz) throws Exception{
        Request request = new Request(Operacija.IZRAZ, izraz);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if(response.getException() == null)
            return (String) response.getResult();
        else
            throw response.getException();
    }
}
