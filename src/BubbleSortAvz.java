public class BubbleSortAvz {
    //Variable global-no tiene valor-
    int array[];

    public BubbleSortAvz(int[] arreglo){
        //1ra forma darle valor directo
        // array= new int[] {10,5,0};
        //2da forma en base a parametro-se le puede dar una nuevo valor
        this.array=arreglo;


    }
    //Metodo para ordenar sort
    //En este caso se agrega el -i para ser más eficientes
    //funciona si no se pone -i pero comapra un valor extra. no es eficiente
    //Hubointercambio recorta pasos inencesarios.
    //Contador de comparaciones lo demuestra. Ahora intercambios
    public void sort(boolean asc){
        int tam =array.length;
        boolean HuboIntercambio;
        int contComparaciones = 0;
        for(int i =0; i<tam-1;i++){
            HuboIntercambio=false;
            for(int j=0;j<tam-1 -i;j++){
                contComparaciones++;
                if(array[j]>array[j+1]){
                    HuboIntercambio=true;
                    int aux = array[j];
                    array[j]=array[j+1];
                    array[j+1]=aux;

                }

            }

            if(!HuboIntercambio){
                break;
            }
        }
        System.out.println("Compraciones totales: " + contComparaciones);
    }
    //Siempre crear metodo para imprimir los arrays(arreglos)
    public void printArray() {
        for(int i:array){
            System.out.print(i+ ", ");

        }
        System.out.println( );
    }




}
