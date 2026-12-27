/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thread;

import communication.Receiver;
import communication.Request;
import communication.Response;
import communication.Sender;
import java.net.Socket;
import server.Server;

/**
 *
 * @author PC
 */
public class ClientThread extends Thread{
    private Sender sender;
    private Receiver receiver;
    
    private String prijavljeniKorisnik = null;
    
    private Server server;
    
    private Socket clientSocket;
    
    

    public ClientThread(Socket socket, Server server) {
        this.clientSocket = socket;
        this.server = server;
    }

    @Override
    public void run() {
        sender = new Sender(clientSocket);
        receiver = new Receiver(clientSocket);
        
        while(!clientSocket.isClosed()){
            try{
                Request request = (Request) receiver.receive();
                Response response = new Response();
                
                try{
                    switch (request.getOperacija()) {
                        case LOGIN:
                            String korisnickoIme = (String) request.getArgument();
                            server.prijavi(korisnickoIme);
                            this.prijavljeniKorisnik = korisnickoIme;
                            response.setResult(korisnickoIme);
                            break;
                        case IZRAZ:
                            String izraz = (String) request.getArgument();
                            String rezultat = server.izracunaj(izraz);
                            response.setResult(rezultat);
                            break;
                        default:
                            throw new AssertionError();
                    }
                }catch(Exception ex){
                    ex.printStackTrace();
                    response.setException(ex);
                }
                sender.send(response);
            }catch(Exception ex){
                ex.printStackTrace();
            }
        }
    }
    
    
}
