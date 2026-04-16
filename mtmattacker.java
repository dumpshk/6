import java.net.*;
import java.io.*;
import java.math.*;
class Main {
    public static void main(String[] args) throws Exception{
        ServerSocket ss= new ServerSocket(7000);
        Socket s= ss.accept();
       DataOutputStream outs= new DataOutputStream(s.getOutputStream());
       DataInputStream ins = new DataInputStream(s.getInputStream());
       BigInteger p= new BigInteger(ins.readUTF());
       BigInteger g= new BigInteger(ins.readUTF());
       BigInteger A= new BigInteger(ins.readUTF());
       BigInteger m1=BigInteger.valueOf(5);
       BigInteger fakeA=g.modPow(m1,p);
        Socket rec = new Socket("localhost",7002);
        DataOutputStream outR =
                new DataOutputStream(rec.getOutputStream());
        DataInputStream inR =
                new DataInputStream(rec.getInputStream());

        outR.writeUTF(p.toString());
        outR.writeUTF(g.toString());
        outR.writeUTF(fakeA.toString());
        
        BigInteger B= new BigInteger(inR.readUTF());
        BigInteger m2 = BigInteger.valueOf(3);
        BigInteger fakeB= g.modPow(m2,p);
        
        outs.writeUTF(fakeB.toString());
        BigInteger keyS= A.modPow(m2,p);
        BigInteger keyR=B.modPow(m1,p);
        
        int enc=Integer.parseInt(ins.readUTF());
        int realmsg=enc-keyS.intValue();
        
        int newm=999;
        int renc=newm+keyR.intValue();
        outR.writeUTF(String.valueOf(renc));
        System.out.println(realmsg);

    }
}