package univ.lille.sr.ftpserver;

import univ.lille.sr.ftpserver.server.MainServer;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        MainServer server = new MainServer(2121);
        server.start();
    }
}
