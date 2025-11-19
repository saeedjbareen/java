
package matala2;
import java.io.IOException;
import java.net.BindException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;

public class SimpleServer 
{
    public static void main(String[] args)
    {
        try (ServerSocket serverSocket = new ServerSocket(5000)) 
        {    
            System.out.println("Server is listening on port 5000");

            while (true)   // לולאה אינסופית להאזנה ללקוחות
            {
                try {
                    Socket socket = serverSocket.accept();         
                    System.out.println("New client connected");

                } catch (SocketException se) {
                    System.out.println("Socket error: " + se.getMessage());
                } catch (SecurityException sce) {
                    System.out.println("Security exception: " + sce.getMessage());
                } catch (IOException ioe) {
                    System.out.println("I/O error while accepting a client.");
                    ioe.printStackTrace();
                }
            }

        } catch (BindException be) {
            System.out.println("Port is already in use: " + be.getMessage());
        } catch (IOException e) {
            System.out.println("General I/O error:");
            e.printStackTrace();
        }
    }
} // end of class
