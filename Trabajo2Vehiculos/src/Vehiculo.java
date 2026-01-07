public class Vehiculo {
    String modelo;
    double nivelCombustible;
    double capacidadTanque;

    public void tanquear(double litros){
            if ((nivelCombustible + litros) > capacidadTanque) {
                System.out.println("Tanque lleno");
            }
            else if ((nivelCombustible + litros) >= (capacidadTanque * 0.9)) {
                nivelCombustible += litros;
                System.out.println("Recarga hecha pero se aproxima al 100%" + nivelCombustible);

            }
            else {
                nivelCombustible += litros;
                System.out.println("Recarga Hecha. Nivel: " + nivelCombustible);
            }
        }
    }
