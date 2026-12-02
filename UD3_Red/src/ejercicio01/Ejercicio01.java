package ejercicio01;

import java.net.*;
import java.util.*;

public class Ejercicio01 {
    static void main() {
        Enumeration<NetworkInterface> interfaces;
        {
            try {
                interfaces = NetworkInterface.getNetworkInterfaces();
                Iterator<NetworkInterface> iteratorInterfaces = interfaces.asIterator();
                while (iteratorInterfaces.hasNext()) {
                    NetworkInterface networkInterface = (NetworkInterface) iteratorInterfaces.next();
                    System.out.printf("Interfaz -> Nombre visible: %s - Nombre interno: %s\n", networkInterface.getDisplayName(), networkInterface.getName());
                    System.out.println("--------------------------------------------------------------------------------------");
                    System.out.println(networkInterface.isLoopback() ? "Es de tipo loopback" : "No es de tipo loopback");
                    System.out.println(networkInterface.isUp() ? "Está activa": "No está activa");
                    byte[] mac = networkInterface.getHardwareAddress();
                    if (mac != null) {
                        System.out.println(HexFormat.ofDelimiter(":").withUpperCase().formatHex(mac));
                    } else {
                        System.out.println("La dirección mac no está disponible");
                    }
                    List<InterfaceAddress> direccionesInterfaz = networkInterface.getInterfaceAddresses();
                    for (InterfaceAddress interfaceAdress : direccionesInterfaz) {
                        InetAddress direccion = interfaceAdress.getAddress();
                        byte[] direccionIP = direccion.getAddress();
                        System.out.print("Dirección IP: ");
                        for (int i = 0; i < direccionIP.length; i++) {
                            System.out.print(direccionIP[i] + i < direccionIP.length - 1 ? "." : "\n");
                        }
                        if (direccion.getClass().equals(Inet4Address.class)) {
                            System.out.println("Es una dirección IPv4");
                            System.out.println("La longitud de la máscara de red es /" + interfaceAdress.getNetworkPrefixLength());
                            System.out.println("La dirección de broadcast es: ");
                            byte[] broadcast = interfaceAdress.getBroadcast().getAddress();
                            for (int i = 0; i < broadcast.length; i++) {
                                System.out.print(direccionIP[i] + i < direccionIP.length - 1 ? "." : "\n");
                            }
                        } else {
                            System.out.println("Es una dirección IPv6");
                        }
                    }
//                    Enumeration<InetAddress> direcciones = networkInterface.getInetAddresses();
//                    Iterator<InetAddress> iteratorDirecciones = direcciones.asIterator();
//                    while (iteratorDirecciones.hasNext()) {
//                        InetAddress direccion = iteratorDirecciones.next();
//                        byte[] direccionIP = direccion.getAddress();
//                        System.out.print("Dirección IP: ");
//                        for (int i = 0; i < direccionIP.length; i++) {
//                            System.out.print(direccionIP[i] + i < direccionIP.length - 1 ? "." : "");
//                        }
//                        System.out.println(networkInterface.getClass().equals(Inet4Address.class) ? "Es una dirección IPv4" : "Es una dirección IPv6");
//                        if (direccion.getClass().equals(Inet4Address.class)) {
//                            System.out.println();
//                        }
//                    }
                    System.out.print("\n\n");
                }
            } catch (SocketException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
