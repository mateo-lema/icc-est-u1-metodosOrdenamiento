public class BubbleSort {
    //Metodo Constructor
    public BubbleSort(){
        System.out.println("Se creo la clase en el contructor");
    }

    public void sortAscendente(int numeros[]){
        for(int i =0 ; i<numeros.length;i++){
            for(int j=i+1;j<numeros.length;j++){
                //comparacion
                if(numeros[i]>numeros[j]){
                    //Si se cumple se intercambia
                    int aux = numeros[i];
                    numeros[i]=numeros[j];
                    numeros[j]=aux;                }

            }
        }
    }

    public void sortDescendente(int [] numeros){
        for(int i=0;i<numeros.length;i++){
            for(int j=i+1;j<numeros.length;j++){
                if(numeros[i]<numeros[j]){
                    int aux = numeros[i];
                    numeros[i]=numeros[j];
                    numeros[j]=aux;
                }
            }

        }
        
    }

    public void printArreglo(int[] numeros) {
       for (int i : numeros) {
        System.out.print((i) + ", ");
       }
       System.out.println();
    }
    
    
    public void sort(int[] numeros, boolean asc){
        if(asc){
            sortAscendente(numeros);
        }else{
            sortDescendente(numeros);
        }
    }

}
