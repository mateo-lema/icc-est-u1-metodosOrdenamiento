public class App {
    public static void main(String[] args) throws Exception {
        runBubbleSort();
    }
    public static void runBubbleSort(){
        System.out.println("Metodo Burbuja");
        int[] numeros = {-5,10,2,0,7};
        //instaciar la clase
        BubbleSort bubbleSort = new BubbleSort();
        // bubbleSort.printArreglo(numeros);
        // bubbleSort.sortAscendente(numeros);
        // bubbleSort.printArreglo(numeros);

        
        // bubbleSort.sortDescendente(numeros);
        // bubbleSort.printArreglo(numeros);
        
        bubbleSort.printArreglo(numeros);
        bubbleSort.sort(numeros, true);
        bubbleSort.printArreglo(numeros);
        bubbleSort.sort(numeros, false);



    }

}
