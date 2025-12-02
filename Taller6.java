import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String [] nombres = new String [100];
        String [] autores = new String [100];
        double [] precio = new double [100];
        double [] preciodescuento = new double[100];
        int [] cantidad = new int[100];
        int numeros = 0;
        String continuar = "s";
        double totalinventario = 0;
        System.out.print("Nombre del libro: ");
        nombres[numeros] = in.nextLine();


        while(continuar.equalsIgnoreCase("s")){
            System.out.print("Autor del libro: ");
            autores[numeros] = in.nextLine();

            System.out.print("Precio del libro: ");
            precio[numeros] = in.nextDouble();

            System.out.print("Cantidad en inventario: ");
            cantidad[numeros] = in.nextInt();
            in.nextLine();


            if (precio[numeros] > 50000){
                preciodescuento[numeros] = precio[numeros] - (precio[numeros] * 0.15);
            }else if(precio[numeros] > 30000){
                preciodescuento[numeros] = precio[numeros] - (precio[numeros]* 0.10);
            }else{
                preciodescuento[numeros] = precio[numeros];
            }
            System.out.println(" ");
            System.out.println("Nombre: " + nombres[numeros]);
            System.out.println("Autor: " + autores[numeros]);
            System.out.println("Precio original: " + precio[numeros]);
            System.out.println("Precio con descuento: " + preciodescuento[numeros]);
            System.out.println("Cantidad: " + cantidad[numeros]);
            System.out.println(" Precio total: " + (preciodescuento[numeros * cantidad[numeros]]));
            totalinventario += preciodescuento[numeros] * cantidad[numeros];

            numeros++;

            System.out.print("\n¿Desea registrar otro libro? (s/n): ");
            continuar = in.nextLine();
            System.out.println();
        }

        for(int i = 0;i < numeros; i++){
            System.out.println("\nLibro #" + (i + 1));
            System.out.println("Nombre: " + nombres[i]);
            System.out.println("Autor: " + autores[i]);
            System.out.println("Precio original: $" + precio[i]);
            System.out.println("Precio con descuento: $" + preciodescuento[i]);
            System.out.println("Cantidad: " + cantidad[i]);
            System.out.println("Precio total: $" + (preciodescuento[i]) * cantidad[i]);
        }

        System.out.println(" ");
        System.out.println("VALOR TOTAL DEL INVENTARIO: $" + totalinventario);
        System.out.println(" ");
    }
}
