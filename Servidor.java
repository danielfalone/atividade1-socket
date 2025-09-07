import java.io.*; 
import java.net.*;

public class Servidor{
    public static void main(String[] args) {
      try(ServerSocket servidor = new ServerSocket(12345)) {
        System.out.println("Servidor aguardando conexão...");

        Socket socket = servidor.accept();
        System.out.println("Cliente conectado!");
        
        // Obtém fluxo de dados que vem do cliente
        BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        // Obtém o fluxo para enviar dados ao cliente
        PrintWriter saida = new PrintWriter(socket.getOutputStream(), true);

        // Faz leitura da mensagem enviada pelo cliente (bloqueante)
        String mensagem;
        while((mensagem = entrada.readLine()) != null){
          if(mensagem.equals("sair")){
            System.out.println("Encerrado a conexão!");
            break;
          }
            saida.println("Servidor recebeu: "+ mensagem);
        }

        socket.close();
      }catch(IOException exception){
        exception.printStackTrace();
      }
   }
}