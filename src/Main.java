//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import model.Accidente;
import repository.AccidenteRepository;
import service.AccidenteService;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        String csvPath = "src/Data/2025_Accidentalidad.csv";
        AccidenteRepository repo = new AccidenteRepository(csvPath);
        AccidenteService service = new AccidenteService(repo);

        // Accidentes con alcohol o drogas
        List<Accidente> alcoholODrogas = service.obtenerAccidentesAlcoholODrogas();
        System.out.println("Accidentes con alcohol o drogas: " + alcoholODrogas.size());

        // Número de accidentes agrupados por sexo
        System.out.println("\nNúmero de accidentes con alcohol/drogas por sexo:");
        service.contarPorSexoAlcoholODrogas().forEach((sexo, count) ->
                System.out.println(sexo + ": " + count));

        // Número de accidentes agrupados por mes
        System.out.println("\nNúmero de accidentes con alcohol/drogas por mes:");
        service.contarPorMesAlcoholODrogas().forEach((mes, count) ->
                System.out.println("Mes " + mes + ": " + count));

        // Accidentes con atropello a personas
        List<Accidente> atropellos = service.obtenerAtropellos();
        System.out.println("\nAccidentes con atropello a personas: " + atropellos.size());
    }
}