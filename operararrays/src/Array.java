public class Array {
    int[] numeros = new int[10];

    public void rellenararray() {
        for (int c = 0; c < numeros.length; c++) {
            numeros[c] = (int) (Math.random() * 20) + 1;
        }
        System.out.println("Array rellenado.");
    }
}
