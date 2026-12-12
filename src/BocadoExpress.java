
import java.util.Scanner;

public class BocadoExpress {
    
    public static void mostrarPantallaMenu(){
        System.out.println("___________________________________");
        System.out.println("\n          BOCADO EXPRESS");
        System.out.println("___________________________________");
        System.out.println("\n1.Niveles");
        System.out.println("___________________________________");
        System.out.println("\n2.Salir");
        System.out.println("___________________________________");
        System.out.print("\nIngrese la opcion elegida(1 o 2): ");
        
    }

    public static void mostrarPantallaNiveles(int PEDIDOS_TOTALES,Scanner sc,int desbloqueados,int completo){

        //aleatorio pedido del cliente -soda-hotdog
        int cantidadHotDog=(int) Math.random()*3;
        int cantidadSoda=(int) Math.random()*3;
        String [] salsas={"Kétchup y Mostaza","Kétchup","Mostaza","Sin salsa"};
        String salsaElejida=salsas[(int) Math.random()*3];

        //Guardar pedido cliente
        String [][] pedidoClienteHotDog=new String[3][1];
        String [] pedidoClienteSoda=new String[3];

        //FORMAR PEDIDO CLIENTE
        int salsa=1;
        for (int j = 0; j < cantidadHotDog ; j++) {

            pedidoClienteHotDog[j][0]="1 x HotDog";
            for (int i1 = 0; i1 < salsa; i1++) {
                
                pedidoClienteHotDog[j][i1]=salsaElejida;
                
            }

        }

        for (int j1 = 0; j1 < cantidadSoda ; j1++) {

            pedidoClienteSoda[j1]="1 x Soda";
                    

        }

        //nivel a jugar-------------------------------------------------------------------------------------------
        char opcionNiveles;

        if (desbloqueados==1) {
            System.out.println("___________________________________");
            System.out.println("\n           HOT DOG");
            System.out.println("___________________________________");
            System.out.println("1. | DÍA 1 | "+completo+"/6");
            System.out.println("-----------------------------------");
            System.out.println("2. | DÍA 2 |--|Bloqueado| ");
            System.out.println("-----------------------------------");
            System.out.println("3. | DÍA 3 |--|Bloqueado| ");
            System.out.println("-----------------------------------");
            System.out.println("4. | DÍA 4 |--|Bloqueado|");
            System.out.println("-----------------------------------");
            System.out.println("___________________________________");
            System.out.println("\n          PATATAS FRITAS");
            System.out.println("___________________________________");
            System.out.println("         | !PROXIMAMENTE! | ");
            System.out.println("-----------------------------------");
            System.out.println("Ingrese el nivel que desee realizar (1-4): ");
            opcionNiveles=sc.next().charAt(0);
                    switch (opcionNiveles) {
                        case '1':
                            System.out.println("\n          | DÍA 1 |");
                            jugarDia1(PEDIDOS_TOTALES,sc,pedidoClienteHotDog,pedidoClienteSoda,desbloqueados,cantidadHotDog,cantidadSoda,salsaElejida);
                            break;

                        case '2':
                            System.out.println("\n          | DÍA 2 |");
                            System.out.println("Aun no disponible");
                            break;
                        
                        case '3':
                            System.out.println("\n          | DÍA 3 |");
                            System.out.println("Aun no disponible");
                            break;
                        
                        case '4':
                            System.out.println("\n          | DÍA 4 |");
                            System.out.println("Aun no disponible");
                            break;
                        default:
                            break;


                    }
            
        } else if (desbloqueados==2) {
            System.out.println("___________________________________");
            System.out.println("\n           HOT DOG");
            System.out.println("___________________________________");
            System.out.println("1. | DÍA 1 | ");
            System.out.println("-----------------------------------");
            System.out.println("2. | DÍA 2 | ");
            System.out.println("-----------------------------------");
            System.out.println("3. | DÍA 3 |--|Bloqueado| ");
            System.out.println("-----------------------------------");
            System.out.println("4. | DÍA 4 |--|Bloqueado|");
            System.out.println("-----------------------------------");
            System.out.println("___________________________________");
            System.out.println("\n          PATATAS FRITAS");
            System.out.println("___________________________________");
            System.out.println("         | !PROXIMAMENTE! | ");
            System.out.println("-----------------------------------");
            System.out.println("Ingrese el nivel que desee realizar (1-4): ");
            
        }else if (desbloqueados==3){
            System.out.println("___________________________________");
            System.out.println("\n           HOT DOG");
            System.out.println("___________________________________");
            System.out.println("1. | DÍA 1 | ");
            System.out.println("-----------------------------------");
            System.out.println("2. | DÍA 2 | ");
            System.out.println("-----------------------------------");
            System.out.println("3. | DÍA 3 | ");
            System.out.println("-----------------------------------");
            System.out.println("4. | DÍA 4 |--|Bloqueado|");
            System.out.println("-----------------------------------");
            System.out.println("___________________________________");
            System.out.println("\n          PATATAS FRITAS");
            System.out.println("___________________________________");
            System.out.println("         | !PROXIMAMENTE! | ");
            System.out.println("-----------------------------------");
            System.out.println("Ingrese el nivel que desee realizar (1-4): ");
            

        }else if (desbloqueados==4){
            System.out.println("___________________________________");
            System.out.println("\n           HOT DOG");
            System.out.println("___________________________________");
            System.out.println("1. | DÍA 1 |");
            System.out.println("-----------------------------------");
            System.out.println("2. | DÍA 2 |");
            System.out.println("-----------------------------------");
            System.out.println("3. | DÍA 3 |");
            System.out.println("-----------------------------------");
            System.out.println("4. | DÍA 4 |");
            System.out.println("-----------------------------------");
            System.out.println("___________________________________");
            System.out.println("\n          PATATAS FRITAS");
            System.out.println("___________________________________");
            System.out.println("         | !PROXIMAMENTE! | ");
            System.out.println("-----------------------------------");
            System.out.println("Ingrese el nivel que desee realizar (1-4): ");
            
        }

        

        
        
        

    }

    public static void mostrarPantallaJuego(int cantidadHotDog,int cantidadSoda,String salsaElejida){

        System.out.println("_____________________________________________________________________________________________________________________________________________________________");
        System.out.println("|            | DÍA 1 |               |     |                                                                                                                |");
        System.out.println("|+--------------------------------+  |     |      .      .        .        .       .     .     .    +----------------------------------------------+  .     |");
         System.out.printf("||              MENÚ              |  |     |    .  .    .  .     .  .     .  .    .______________.  |   %1d x Hotdog -  %17s            | .  .   |%n",cantidadHotDog,salsaElejida);
         System.out.printf("|+--------------------------------+  |     |....    ....    .....    .....    ..../_/_/_/_/_/_/_/|..|   %1d x Soda                                   |.    ...|%n",cantidadSoda);
        System.out.println("||  HOTDOG                 1.50€  |  |     |                                     |_|_|_|_|_|_|_|_|  |                                              |        |");
        System.out.println("||  SODA                     50€  |  |     |                                     |_____________|_|  |                                              |        |");
        System.out.println("||                                |  |     |                                     |    >   <    | | <|                                              |        |");
        System.out.println("||                                |  |     |                                     |   ˶  ᵕ ˶    | |  |                                              |        |");
        System.out.println("||                                |  |     |                                     |_____________|/   +----------------------------------------------+        |");
        System.out.println("||                                |  |     |  /^   /^                          ________|__|_________                                                        |");
        System.out.println("||                                |  |     | |  | |  |                         |___|         |___|_|                                                        |");
        System.out.println("||                                |  |     | |  | |  |                         |   |         |   | |                                                        |");
        System.out.println("||                                |  |     +----------------------------------------------------------------------------------------------------------------|");
        System.out.println("||                                |  |    /   _______________                                                                                               |");
        System.out.println("||                                |  |   /   /.====. .====. /                                                                                               |");
        System.out.println("||                                |  |  /   /______________/                                                                                                |");
        System.out.println("||                                |  | +--------------------------------------------------------------------------------------------------------------------|");
        System.out.println("||                                |  | |     +··············+    +··············+     +··············+                                                      |");
        System.out.println("||                                |  | |    /.----. .----. /|   /.====. .====. /|    / _____ _____  /|                                                      |");
        System.out.println("||                                |  | |   /.----. .----. / |  /.====. .====. / |   /  |   | |   | / |                                                      |");
        System.out.println("||                                |  | |  +··············+  | +··············+  |  +··············+  |                                                      |");
        System.out.println("||                                |  | |  |              |  | |              |  |  |              |  |                                                      |");
        System.out.println("||                                |  | |  |  PAN-HOTDOG  |  | |  SALCHICHAS  |  |  |     VASOS    |  |                                                      |");
        System.out.println("|+--------------------------------+  | |  |              |  | |              |  |  |              |  |                                                      |");
        System.out.println("|____________________________________|_|____________________________________________________________________________________________________________________|");

    }

    public static void mostrarPantallaRealizarPedidoHotDog(int jugadorCantidadHotDog,Scanner sc,String salsaElejidaJugador){

        String ketchup="";
        String mostaza="";        
        do {
            
            
            for (int i2=0; i2 < jugadorCantidadHotDog; i2++) {
                System.out.println(" ___________________________");
                System.out.println("|-----HotDog-"+(i2++)+"--------------|");
                System.out.println("|___________________________|");
                System.out.print("Con Kétchup (si o no): ");
                ketchup=sc.nextLine().toLowerCase();
                System.out.print("Con Mostaza (si o no): ");
                mostaza=sc.nextLine().toLowerCase(); 
                System.out.println("____________________________");

                //con salsa o sin salsa
                if (ketchup=="si" && mostaza=="si") {
                    salsaElejidaJugador="Kétchup y Mostaza";   
                } else if (ketchup=="si" && mostaza=="no") {
                    salsaElejidaJugador="Solo Kétchup";
                } else if (ketchup=="no" && mostaza=="si") {
                    salsaElejidaJugador="Solo Mostaza";
                } else if (ketchup=="no" && mostaza=="no") {
                    salsaElejidaJugador="Sin salsa";
                } else {
                    System.out.println("Solo escribe si y no");
                }
            }
            
        } while (ketchup!="si"|ketchup!="no" && mostaza!="si" |mostaza!="no");


    }
    
    //SABOR SODA-PROXIMAMENTE
    /*
    public static void mostrarPantallaRealizarPedidoSoda(int jugadorCantidadSoda,Scanner sc){
    
    

        sabores de soda proximamente: cocacola y fanta

        if (jugadorCantidadSoda==1) {
        } else if (jugadorCantidadSoda==2) {
        } else if (jugadorCantidadSoda==3) {}
    
    }*/

    //----------------------------------------------------------------------------------------------------------------
    //HOTDOG DIA-1
    public static void jugarDia1(int PEDIDOS_TOTALES,Scanner sc,String[][] pedidoClienteHotDog,String[] pedidoClienteSoda,int desbloqueados,int cantidadHotDog,int cantidadSoda,String salsaElejida){
        //contador de turno completo
        int completo=0;
        //Arrays de pedidos del cliente
        String [][] pedidoHotDog=new String[3][1]; 
        String[] pedidoSoda=new String[3];
        //elementos del pedido  a realizar jugador
        int jugadorCantidadHotDog;
        int jugadorCantidadSoda;
        String salsaElejidaJugador="";
        

        for (int i = 1; i <= PEDIDOS_TOTALES; i++) {
            mostrarPantallaJuego(cantidadHotDog,cantidadSoda,salsaElejida);
            
            
            do {
                
                System.out.println(" ___________________________");
                System.out.println("|----REALIZA EL PEDIDO------|");
                System.out.println("|___________________________|");

                System.out.println("____________________________");
                System.out.print("Cuantos HotDog (0-3): ");
                jugadorCantidadHotDog=sc.nextInt();
                System.out.println("____________________________");
                

                //COMBINACION DE SALSA O SIN SALSA
                if (jugadorCantidadHotDog==1) {
                    
                    
                    mostrarPantallaRealizarPedidoHotDog(jugadorCantidadHotDog,sc,salsaElejidaJugador);
                    
                } else if (jugadorCantidadHotDog==2){
                    
                    
                    mostrarPantallaRealizarPedidoHotDog(jugadorCantidadHotDog,sc,salsaElejidaJugador);
                } else if (jugadorCantidadHotDog==3){
                    

                    mostrarPantallaRealizarPedidoHotDog(jugadorCantidadHotDog,sc,salsaElejidaJugador);
                }


                do {
                    System.out.println("____________________________");
                    System.out.print("Cuatas Sodas (0-3): ");
                    jugadorCantidadSoda=sc.nextInt();
                    System.out.println("____________________________");
                } while (jugadorCantidadSoda!=0|jugadorCantidadSoda!=1|jugadorCantidadSoda!=2|jugadorCantidadSoda!=3);

                //SABOR SODA-PROXIMAMENTE
                //mostrarPantallaRealizarPedidoSoda(jugadorCantidadSoda,sc);


                //----------------------------------------------------------------------------------------------------------------------
                
                
                //formar el pedido HotDog
                int salsa=1;
                for (int j = 0; j < jugadorCantidadHotDog ; j++) {

                    pedidoHotDog[j][0]="1 x HotDog";
                    for (int i1 = 0; i1 < salsa; i1++) {
                        
                        pedidoHotDog[j][i1]=salsaElejida;
                        
                    }

                }

                //formar el pedido Soda
                
                for (int j1 = 0; j1 < jugadorCantidadSoda ; j1++) {

                    pedidoSoda[j1]="1 x Soda";
                    

                }


                //----------------------------------------------------------------------------------------------------------------------

                
                //comparar pedido del cliente con el realizado

                if (pedidoHotDog.equals(pedidoClienteHotDog) && pedidoSoda.equals(pedidoClienteSoda)) {
                    System.out.println("CORRECTO");
                    completo++;
                } else {
                    System.out.println("INCORRECTO");           
                }

            } while (jugadorCantidadHotDog!=0|jugadorCantidadHotDog!=1|jugadorCantidadHotDog!=2|jugadorCantidadHotDog!=3);


        }

        if (completo==6) {
            desbloqueados=2;
        } 
        
                   
        
    }

    public static void main(String[] args) throws Exception {
        final int PEDIDOS_TOTALES = 6;
        int completo=0;
        //PARTE DECLARATIVA
        char opcionMenu;
        //nivelels disponibles
        int desbloqueados=1;
        
        
        Scanner sc =new Scanner(System.in);
        
        //CUERPO
        do {
            //menu
            mostrarPantallaMenu();
            opcionMenu=sc.next().charAt(0);
            switch (opcionMenu) {
                case '1':
                    //elegir el niveles a jugar
                    mostrarPantallaNiveles(PEDIDOS_TOTALES,sc,desbloqueados,completo);
                    
                    break;

                case '2':
                    
                    break;
            
                default:
                    System.out.println("ERROR-solo ingrese un numero (1 o 2)");
                    break;

            }
        } while (opcionMenu!='2');
       
        
        sc.close();


    }
}
