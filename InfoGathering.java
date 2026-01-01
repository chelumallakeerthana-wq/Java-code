import java.net.InetAddress;
import java.util.Scanner;
public class InfoGathering {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enten a website name: ");
        String domain = sc.nextLine();
        try{
            InetAddress inet = InetAddress.getByName(domain);
            System.out.println("....INFORMATION GATHERING TOOL....");
            System.out.println( "Host:" +inet.getHostName());
            System.out.println("Ip :" +inet.getHostAddress());
            System.out.println("Canonial Host Name:" +inet.getCanonicalHostName());
        }
        catch(Exception e)
        {
            System.out.println("Error: unable to fetch information");
        }
        sc.close();
        }

    }

