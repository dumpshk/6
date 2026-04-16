import java.net.*;
import java.io.*;
import java.math.*;
class Main {
    public static void main(String[] args) throws Exception{
          ServerSocket server = new ServerSocket(7002); 
        Socket s = server.accept(); ;
       DataOutputStream out= new DataOutputStream(s.getOutputStream());
       DataInputStream in = new DataInputStream(s.getInputStream());
       BigInteger b= BigInteger.valueOf(7);
       BigInteger p= new BigInteger(in.readUTF());
       BigInteger g= new BigInteger(in.readUTF());
       BigInteger A= new BigInteger(in.readUTF());
       BigInteger B= g.modPow(b,p);
       out.writeUTF(B.toString());
       BigInteger key=A.modPow(b,p);
       int enc=Integer.parseInt(in.readUTF());
       int ms=enc-key.intValue();
       System.out.println("Message: "+ ms);
    }
}