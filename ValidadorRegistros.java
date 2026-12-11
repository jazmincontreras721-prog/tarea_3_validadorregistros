class RegistroSensor {
    int id;
    double temperatura;
    double humedad;
    boolean activo;
    char tipoSensor;
    String ubicacion;
    String marcaTiempo;

    public RegistroSensor(int id, double temperatura, double humedad, boolean activo, char tipoSensor, String ubicacion, String marcaTiempo) {
        this.id = id;
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.activo = activo;
        this.tipoSensor = tipoSensor;
        this.ubicacion = ubicacion;
        this.marcaTiempo = marcaTiempo;
    }

    public String validar() {
        if (id <= 0) return "INVALIDO: id debe ser > 0";
        if (temperatura < -40 || temperatura > 85) return "INVALIDO: temperatura fuera de rango [-40, 85]";
        if (humedad < 0 || humedad > 100) return "INVALIDO: humedad fuera de rango [0, 100]";
        if (tipoSensor != 'T' && tipoSensor != 'H' && tipoSensor != 'A') return "INVALIDO: tipoSensor debe ser T, H o A";
        if (ubicacion == null || ubicacion.trim().isEmpty()) return "INVALIDO: ubicacion faltante";
        if (marcaTiempo == null || marcaTiempo.trim().isEmpty()) return "INVALIDO: marca de tiempo faltante";
        if (!activo) return "INVALIDO: sensor inactivo";
        return "VALIDO";
    }

    @Override
    public String toString() {
        return "ID=" + id + " | Temp=" + temperatura + " | Hum=" + humedad +
                " | Activo=" + activo + " | Tipo=" + tipoSensor +
                " | Ubicacion=" + ubicacion + " | Fecha=" + marcaTiempo;
    }
}

public class ValidadorRegistros {
    public static void main(String[] args) {
        RegistroSensor[] registros = new RegistroSensor[6];
        registros[0] = new RegistroSensor(1, 25.5, 60.0, true, 'A', "Cuautitlan Izcalli", "2026-12-10 19:00");
        registros[1] = new RegistroSensor(2, 22.0, 55.5, true, 'T', "Laboratorio 1", "2026-12-10 19:05");
        registros[2] = new RegistroSensor(3, 150.0, 60.0, true, 'A', "Patio", "2026-12-10 19:10");
        registros[3] = new RegistroSensor(4, 20.0, -10.0, true, 'H', "Salon 3", "2026-12-10 19:15");
        registros[4] = new RegistroSensor(5, 23.0, 70.0, true, 'X', "Pasillo", "2026-12-10 19:20");
        registros[5] = new RegistroSensor(6, 24.0, 65.0, true, 'A', "", "2026-12-10 19:25");

        System.out.println("=== VALIDADOR DE REGISTROS ===");
        int validos = 0;
        for (int i = 0; i < registros.length; i++) {
            String resultado = registros[i].validar();
            System.out.println(registros[i].toString());
            System.out.println(" -> " + resultado + "\n");
            if (resultado.equals("VALIDO")) validos++;
        }
        System.out.println("Total validos: " + validos + " de " + registros.length);
    }
}
