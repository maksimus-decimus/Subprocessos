package maxi.fernandez.ra1.aea1.p01;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class GuardarArxiuMain {

    public static void main(String[] args) {
        System.out.println("=== Guardar contingut en un arxiu de text ===");
        
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Introdueix el contingut a guardar: ");
            String contingut = scanner.nextLine();
            
            System.out.print("Introdueix la ruta i nom de l'arxiu (exemple: c:\\temp\\arxiu.txt): ");
            String rutaArxiu = scanner.nextLine();
            
            System.out.println("\nExecutant comanda per guardar el contingut...");
            
            ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "echo", contingut, ">", rutaArxiu);
            
            Process p = pb.start();
            
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(p.getInputStream()));
            
            String linia;
            while ((linia = reader.readLine()) != null) {
                System.out.println("[SUBPROCÉS] " + linia);
            }
            
            BufferedReader errorReader = new BufferedReader(
                    new InputStreamReader(p.getErrorStream()));
            
            while ((linia = errorReader.readLine()) != null) {
                System.err.println("[ERROR] " + linia);
            }
            
            int codiRetorn = p.waitFor();
            
            if (codiRetorn == 0) {
                System.out.println("\n✓ Arxiu guardat correctament a: " + rutaArxiu);
            } else {
                System.out.println("\n✗ Error al guardar l'arxiu. Codi de retorn: " + codiRetorn);
            }
            
        } catch (Exception e) {
            System.err.println("Error executant subprocés: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}
