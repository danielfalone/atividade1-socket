import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

public class ClienteThread extends Thread{
    
    /* Utilizar threads para permitir execução de processos 
    paralelos para não bloquear os fluxos */ 

    private Socket socket;

    public ClienteThread(Socket socket) {
      this.socket = socket;
    }
    
    // Ler as informações enviadas de volta para o cliente
    @Override
    public void run(){
        try {
        BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String mensagem;
        while((mensagem = entrada.readLine()) != null){
          if(mensagem.equals("sair")){
            System.out.println("Encerrado a conexão!");
            break;
          }
            System.out.println(mensagem);
          }  
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
 }

