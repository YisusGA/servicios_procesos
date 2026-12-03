package ejercicio01;

import java.net.*;
import java.util.Enumeration;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.List;

public class Ejercicio01 {
    static void main() {
        try {
            Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
            Iterator<NetworkInterface> iteratorInterfaces = interfaces.asIterator();
            while (iteratorInterfaces.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) iteratorInterfaces.next();
                String nombresInterfaz = String.format("# Interfaz -> Nombre visible: %s - Nombre interno: %s #", networkInterface.getDisplayName(), networkInterface.getName());
                System.out.println("#".repeat(nombresInterfaz.length()));
                System.out.println(nombresInterfaz);
                System.out.println("#".repeat(nombresInterfaz.length()));
                System.out.println(networkInterface.isLoopback() ? "Es de tipo loopback" : "No es de tipo loopback");
                System.out.println(networkInterface.isUp() ? "Está activa" : "No está activa");
                byte[] mac = networkInterface.getHardwareAddress();
                if (mac != null) {
                    System.out.print("La dirección MAC es: ");
                    System.out.println(HexFormat.ofDelimiter(":").withUpperCase().formatHex(mac));
                } else {
                    System.out.println("La dirección mac no está disponible");
                }
                List<InterfaceAddress> direccionesInterfaz = networkInterface.getInterfaceAddresses();
                for (int i = 0; i < direccionesInterfaz.size(); i++) {
                    InetAddress direccion = direccionesInterfaz.get(i).getAddress();
                    byte[] direccionIP = direccion.getAddress();
                    if (direccion.getClass().equals(Inet4Address.class)) {
                        System.out.printf("Dirección %d. Es una dirección IPv4: %d.%d.%d.%d\n", i + 1, Byte.toUnsignedInt(direccionIP[0]), Byte.toUnsignedInt(direccionIP[1]), Byte.toUnsignedInt(direccionIP[2]), Byte.toUnsignedInt(direccionIP[3]));
                        System.out.println("  La longitud de la máscara de red de la dirección IPv4 es /" + direccionesInterfaz.get(i).getNetworkPrefixLength());
                        byte[] broadcast = direccionesInterfaz.get(i).getBroadcast().getAddress();
                        System.out.printf("  La dirección de broadcast de la dirección IPv4 es: %d.%d.%d.%d\n", Byte.toUnsignedInt(broadcast[0]), Byte.toUnsignedInt(broadcast[1]), Byte.toUnsignedInt(broadcast[2]), Byte.toUnsignedInt(broadcast[3]));
                    } else {
                        System.out.printf("Dirección %d. Es una dirección IPv6: ", i + 1);
                        System.out.println(HexFormat.ofDelimiter(":").withUpperCase().formatHex(direccionIP));
                    }
                }
                System.out.print("\n\n");
            }
        } catch (SocketException e) {
            throw new RuntimeException(e);
        }
    }

}
