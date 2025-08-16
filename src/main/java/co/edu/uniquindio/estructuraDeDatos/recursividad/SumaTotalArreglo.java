package co.edu.uniquindio.estructuraDeDatos.recursividad;

//Enunciado 1:
public class SumaTotalArreglo {

    public int suma_total_arreglo(int[] arreglo, int index_inicio, int index_fin) {
        int suma = 0;

        if( index_inicio == index_fin) {
            return arreglo[index_fin];
        }

        int mitad_arreglo = (index_inicio + index_fin)/2;

        int suma_izquierda = suma_total_arreglo(arreglo,index_inicio, mitad_arreglo);
        int suma_derecha = suma_total_arreglo(arreglo, mitad_arreglo+1, index_fin);

        suma += suma_izquierda + suma_derecha;
        return suma;

    }

    public static void main(String[] args) {
        SumaTotalArreglo verificacion = new SumaTotalArreglo();

        int[] arreglo = {1, 2, 3, 4};
        int suma = verificacion.suma_total_arreglo(arreglo, 0, arreglo.length - 1);

        System.out.println("La suma total del arreglo es: " + suma);
    }
}
