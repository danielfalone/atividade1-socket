import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       String mensagemCliente;
       
       try(Socket socket = new Socket("localhost", 12345)) {
        ClienteThread clientThread = new ClienteThread(socket);
        clientThread.start();
        // Obter fluxo para enviar dados ao servidor
        PrintWriter saida = new PrintWriter(socket.getOutputStream(),true);
        // Obter fluxo de dados que vem do servidor
        BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        while(true){
            System.out.println("Digite a mensagem para o servidor ou 'sair' para finalizar");
            mensagemCliente = scanner.nextLine();
            saida.println(mensagemCliente);

            if(mensagemCliente.equals("sair")){
              System.out.println("Encerrado a conexão!");
              break;
            }
        }

        String resposta = entrada.readLine();
        System.out.println("Resposta: "+ resposta);

       }catch(IOException exception){
         exception.getStackTrace();
       }
       
     scanner.close();
    }
    
}
