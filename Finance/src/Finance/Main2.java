package Finance;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main2 {
    public static void main(String[] args) {
        
        String pathtocsv = "finanza.csv"; 
        String line = "";
        String separator = ";";
        
        Map<String, Integer> eurTotals = new HashMap<>();
        Map<String, Integer> usdTotals = new HashMap<>();
        
        Set<String> tipi = new HashSet<>(); 
        
        try (BufferedReader br = new BufferedReader(new FileReader(pathtocsv))) {
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty() || line.startsWith("yyyy")) {
                    continue; 
                } 
                String[] itemData = line.split(separator);
                
                String tipo = itemData[3];
                int amount = Integer.parseInt(itemData[6]); 
                String currency = itemData[7];
                
                tipi.add(tipo);
                
                if ("EUR".equals(currency)) {
                    eurTotals.put(tipo, eurTotals.getOrDefault(tipo, 0) + amount);
                } else if ("USD".equals(currency)) {
                    usdTotals.put(tipo, usdTotals.getOrDefault(tipo, 0) + amount);
                }
            }
            
            for (String tipo : tipi) {
                int eur = eurTotals.getOrDefault(tipo, 0);
                int usd = usdTotals.getOrDefault(tipo, 0);
                System.out.println("Tipo: " + tipo + " - Amount: " + eur + "€ + " + usd + "$");
            }
            
        } catch (IOException e) {
            System.out.println("Errore nella lettura del file.");
            e.printStackTrace();
        }
    }
}