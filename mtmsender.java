import java.net.*;
import java.io.*;
import java.math.*;
class Main {
    public static void main(String[] args) throws Exception{
       BigInteger p= BigInteger.valueOf(23);
       BigInteger g=BigInteger.valueOf(5);
       BigInteger a= BigInteger.valueOf(6);//privatekey
       BigInteger A= g.modPow(a,p);//pubblic key
       Socket s= new Socket("localhost",7000);
       DataOutputStream out= new DataOutputStream(s.getOutputStream());
       DataInputStream in= new DataInputStream(s.getInputStream());
       out.writeUTF(p.toString());
       out.writeUTF(g.toString());
       out.writeUTF(A.toString());
       BigInteger B= new BigInteger(in.readUTF());
       BigInteger key=B.modPow(a,p);
       System.out.println("Sender key: "+key);
       int msg=123;
       int enc=msg+key.intValue();
       out.writeUTF(String.valueOf(enc));
       s.close();
    }
}