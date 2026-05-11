import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        String serverIp = "194.190.232.87"; // Впиши IP главного компа
        Socket socket = new Socket(serverIp, 5000);

        // Поток для чтения сообщений
        new Thread(() -> {
            try (Scanner in = new Scanner(socket.getInputStream())) {
                while (in.hasNextLine()) System.out.println(in.nextLine());
            } catch (IOException e) { e.printStackTrace(); }
        }).start();

        // Отправка сообщений
        Scanner console = new Scanner(System.in);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        System.out.print("Введи имя: ");
        String name = console.nextLine();

        while (console.hasNextLine()) {
            out.println(name + ": " + console.nextLine());
        }
    }
}
