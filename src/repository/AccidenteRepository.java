package repository;

import model.Accidente;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AccidenteRepository {
    private String csvPath;

    public AccidenteRepository(String csvPath) {
        this.csvPath = csvPath;
    }

    public List<Accidente> cargarAccidentes() {
        List<Accidente> accidentes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(csvPath))) {
            String linea;
            br.readLine(); // Saltar cabecera
            while ((linea = br.readLine()) != null) {
                String[] campos = linea.split(";");
                if (campos.length < 19) continue;
                Accidente accidente = new Accidente(
                        campos[0],
                        campos[1],
                        campos[2],
                        campos[3],
                        parseIntSafe(campos[4]),
                        parseIntSafe(campos[5]),
                        campos[6],
                        campos[7],
                        campos[8],
                        campos[9],
                        campos[10],
                        campos[11],
                        campos[12],
                        campos[13],
                        campos[14],
                        parseIntSafe(campos[15]),
                        parseIntSafe(campos[16]),
                        campos[17],
                        campos[18]
                );
                accidentes.add(accidente);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return accidentes;
    }

    private int parseIntSafe(String s) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return 0;
        }
    }
}
