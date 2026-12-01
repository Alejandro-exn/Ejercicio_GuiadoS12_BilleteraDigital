import java.util.ArrayList;

public class ProcesadorPagos {
    private ArrayList<MetodoPago> metodos;

    public ProcesadorPagos() {
        this.metodos = new ArrayList<>();
    }

    public void agregarMetodo(MetodoPago metodo) {
        if (metodo != null) {
            metodos.add(metodo);
        }
    }

    public double calcularComisionTotal(double monto) {
        double total = 0;
        for (MetodoPago metodo : metodos) {
            total += metodo.calcularComision(monto);
        }
        return total;
    }

    public String generarResumen(double monto) {
        StringBuilder sb = new StringBuilder();
        for (MetodoPago metodo : metodos) {
            double comision = metodo.calcularComision(monto);
            sb.append(metodo.mostrarInformacion())
                    .append(" | Monto: ").append(monto)
                    .append(" | Comisión: ").append(comision)
                    .append("\n");
        }
        return sb.toString().trim();
    }

    // Desafío: retorna el MetodoPago con menor comisión para el monto dado
    public MetodoPago obtenerMetodoMenorComision(double monto) {
        if (metodos.isEmpty()) {
            return null;
        }

        MetodoPago menorMetodo = metodos.get(0);
        double menorComision = menorMetodo.calcularComision(monto);

        for (int i = 1; i < metodos.size(); i++) {
            MetodoPago actual = metodos.get(i);
            double comisionActual = actual.calcularComision(monto);
            if (comisionActual < menorComision) {
                menorComision = comisionActual;
                menorMetodo = actual;
            }
        }

        return menorMetodo;
    }
}