package EstacionPeaje;


import java.util.ArrayList;


abstract class Vehiculo {
    protected String placa;

    public Vehiculo(String placa) {
        this.placa = placa;
    }

    public String getPlaca() {
        return placa;
    }

    
    public abstract int calcularPeaje();
}


class Carro extends Vehiculo {
    public Carro(String placa) {
        super(placa);
    }

    @Override
    public int calcularPeaje() {
        return 10000;
    }
}


class Moto extends Vehiculo {
    public Moto(String placa) {
        super(placa);
    }

    @Override
    public int calcularPeaje() {
        return 5000;
    }
}


class Camion extends Vehiculo {
    private final int numeroEjes;

    public Camion(String placa, int numeroEjes) {
        super(placa);
        this.numeroEjes = numeroEjes;
    }

    @Override
    public int calcularPeaje() {
        return numeroEjes * 5000;
    }
}

class EstacionPeaje {
    private final String nombre;
    private final String departamento;
    private int totalRecaudado;
    private final ArrayList<Vehiculo> vehiculos;

    public EstacionPeaje(String nombre, String departamento) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.totalRecaudado = 0;
        this.vehiculos = new ArrayList<>();
    }

    public void registrarVehiculo(Vehiculo v) {
        int valor = v.calcularPeaje();
        totalRecaudado += valor;
        vehiculos.add(v);
        System.out.println("Vehículo con placa " + v.getPlaca() + " pagó: $" + valor);
    }

    public void imprimirReporte() {
        System.out.println("Reporte Estación de Peaje");
        System.out.println("Nombre: " + nombre);
        System.out.println("Departamento: " + departamento);
        System.out.println("Vehículos atendidos:");
        for (Vehiculo v : vehiculos) {
            System.out.println("- Placa: " + v.getPlaca() + " | Peaje: $" + v.calcularPeaje());
        }
        System.out.println("Total recaudado: $" + totalRecaudado);
    }
}

public class SistemaPeaje {
    public static void main(String[] args) {
        EstacionPeaje estacion = new EstacionPeaje("Peaje Panamericana", "Cauca");

        Vehiculo carro1 = new Carro("HEO472");
        Vehiculo moto1 = new Moto("MCP923");
        Vehiculo camion1 = new Camion("JAG303", 4);

        estacion.registrarVehiculo(carro1);
        estacion.registrarVehiculo(moto1);
        estacion.registrarVehiculo(camion1);

        estacion.imprimirReporte();
    }
}
