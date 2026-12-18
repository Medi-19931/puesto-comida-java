
import java.util.Scanner;
import java.util.Arrays;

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

    public static int[] mostrarPantallaNiveles(int PEDIDOS_TOTALES,Scanner sc,int desbloqueados,int completoDia1,int completoDia2){
        
        
        
        
        //nivel a jugar-------------------------------------------------------------------------------------------
        char opcionNiveles;

        if (desbloqueados==1) {
            System.out.println("___________________________________");
            System.out.println("\n           HOT DOG");
            System.out.println("___________________________________");
            System.out.println("1. | DÍA 1 | "+completoDia1 +"/6");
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
                            int[] resultado =jugarDia1(PEDIDOS_TOTALES,sc,desbloqueados);
                            desbloqueados = resultado[0];
                            completoDia1 = resultado[1];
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
            System.out.println("1. | DÍA 1 | "+completoDia1+"/6");
            System.out.println("-----------------------------------");
            System.out.println("2. | DÍA 2 | "+completoDia2+"/6");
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
                            int[] resultado =jugarDia1(PEDIDOS_TOTALES,sc,desbloqueados);
                            desbloqueados = resultado[0];
                            completoDia2 = resultado[1];
                            break;

                        case '2':
                            System.out.println("\n          | DÍA 2 |");
                            System.out.println("En proceso creativo");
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
        int [] nivelesJugables={desbloqueados,completoDia1,completoDia2};
        return nivelesJugables;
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
        System.out.println("||                                |  |     |                                     |   0  _ 0    | |  |                                              |        |");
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

    public static String mostrarPantallaRealizarPedidoHotDog(int jugadorCantidadHotDog,Scanner sc,String salsaElejidaJugador){

        String ketchup="";
        String mostaza=""; 
        for (int i2=0; i2 < jugadorCantidadHotDog; i2++) {
            do {
             
            
                System.out.println(" ___________________________");
                System.out.println("|-----HotDog-"+(i2+1)+"--------------|");
                System.out.println("|___________________________|");
                System.out.print("Con Kétchup (si o no): ");
                ketchup=sc.nextLine().toLowerCase();
                System.out.print("\nCon Mostaza (si o no): ");
                mostaza=sc.nextLine().toLowerCase(); 
                System.out.println("____________________________");

                //con salsa o sin salsa
                if (ketchup.equals("si") && mostaza.equals("si")) {
                    salsaElejidaJugador="Kétchup y Mostaza";
                    System.out.println("Kétchup y Mostaza");   
                } else if (ketchup.equals("si") && mostaza.equals("no")) {
                    salsaElejidaJugador="Kétchup";
                    System.out.println("Solo Kétchup");
                } else if (ketchup.equals("no") && mostaza.equals("si")) {
                    salsaElejidaJugador="Mostaza";
                    System.out.println("Solo Mostaza");
                } else if (ketchup.equals("no") && mostaza.equals("no")) {
                    salsaElejidaJugador="Sin salsa";
                    System.out.println("Sin salsa");
                } else {
                    System.out.println("Solo escribe si y no");
                }
            
            
            } while (!ketchup.equals("si")&& !ketchup.equals("no") || !mostaza.equals("si") && !mostaza.equals("no"));
        }
        return  salsaElejidaJugador;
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
    public static int [] jugarDia1(int PEDIDOS_TOTALES,Scanner sc,int desbloqueados){
        //Jugada jugador
        //contadorTurno
        int turno=0;
        //contador de turno completo
        int completo=0;

        for (int i = 1; i <= PEDIDOS_TOTALES; i++) {
            //contadorTurno
            turno=turno+1;
            //jugador
            //Arrays de pedidos del cliente echos por el jugador
            String [][] pedidoHotDog=new String[3][2]; 
            String[] pedidoSoda=new String[3];
            //elementos del pedido para jugador
            int jugadorCantidadHotDog;
            int jugadorCantidadSoda;
            String salsaElejidaJugador ="";
            //pedido cliente
            //aleatorio pedido del cliente -soda-hotdog
            int cantidadHotDog=(int) (Math.random()*4);
            int cantidadSoda=(int) (Math.random()*4);
            String [] salsas={"Kétchup y Mostaza","Kétchup","Mostaza","Sin salsa"};
            String salsaElejida=salsas[(int)(Math.random()*salsas.length)];

            //Guardar pedido cliente
            String [][] pedidoClienteHotDog=new String[3][2];
            String [] pedidoClienteSoda=new String[3];

            //-------------------------------------------------------------------------------------------------------
            //cliente forma su pedido
            //FORMAR PEDIDO CLIENTE
            int salsa=2;
            for (int j = 0; j < cantidadHotDog ; j++) {

                pedidoClienteHotDog[j][0]="1 x HotDog";
                for (int i1 = 1; i1 < salsa; i1++) {
                    
                    pedidoClienteHotDog[j][i1]=salsaElejida;
                    
                }

            }

            for (int j1 = 0; j1 < cantidadSoda ; j1++) {
                pedidoClienteSoda[j1]="1 x Soda";
                        

            }
            
            //-------------------------------------------------------------------------------------------------------
            System.out.println(" ___________________________");
            System.out.println("          TURNO "+(turno));
            System.out.println(" ___________________________");
            mostrarPantallaJuego(cantidadHotDog,cantidadSoda,salsaElejida);

            do {
                
                System.out.println(" ___________________________");
                System.out.println("|----REALIZA EL PEDIDO------|");
                System.out.println("|___________________________|");

                System.out.println("____________________________");
                System.out.print("Cuantos HotDog (0-3): ");
                jugadorCantidadHotDog=sc.nextInt();
                sc.nextLine();
                System.out.println("____________________________");
                

                //COMBINACION DE SALSA O SIN SALSA
                if (jugadorCantidadHotDog==1) {
                    salsaElejidaJugador=mostrarPantallaRealizarPedidoHotDog(jugadorCantidadHotDog,sc,salsaElejidaJugador);
                    
                } else if (jugadorCantidadHotDog==2){
                    salsaElejidaJugador=mostrarPantallaRealizarPedidoHotDog(jugadorCantidadHotDog,sc,salsaElejidaJugador);
                } else if (jugadorCantidadHotDog==3){
                    salsaElejidaJugador=mostrarPantallaRealizarPedidoHotDog(jugadorCantidadHotDog,sc,salsaElejidaJugador);
                } else if (jugadorCantidadHotDog==0){
                    salsaElejidaJugador=salsaElejida;
                    System.out.println("____________________________");
                    System.out.println("  Ningun hotdog");
                    System.out.println("____________________________");

                }else{
                    System.out.println("____________________________");
                    System.out.println("  Solo numeros del (0-3)");
                    System.out.println("____________________________");
                }


                do {
                    System.out.println("____________________________");
                    System.out.print("Cuatas Sodas (0-3): ");
                    jugadorCantidadSoda=sc.nextInt();
                    System.out.println("____________________________");
                } while (jugadorCantidadSoda<0||jugadorCantidadSoda>3);

                if (jugadorCantidadSoda==0){
                    System.out.println("____________________________");
                    System.out.println("  Ninguna soda");
                    System.out.println("____________________________");

                }

                //SABOR SODA-PROXIMAMENTE
                //mostrarPantallaRealizarPedidoSoda(jugadorCantidadSoda,sc);


                //----------------------------------------------------------------------------------------------------------------------
                
                //jugador forma el pedido para el cliente
                //formar el pedido HotDog
                int salsa1=2;
                for (int j = 0; j < jugadorCantidadHotDog ; j++) {

                    pedidoHotDog[j][0]="1 x HotDog";
                    for (int i1 = 1; i1 < salsa1; i1++) {
                        
                        pedidoHotDog[j][i1]=salsaElejidaJugador;
                        
                        
                    }

                }

                //formar el pedido Soda
                
                for (int j1 = 0; j1 < jugadorCantidadSoda ; j1++) {

                    pedidoSoda[j1]="1 x Soda";
                    

                }


                
                

            } while (jugadorCantidadHotDog<0||jugadorCantidadHotDog>3);

            //----------------------------------------------------------------------------------------------------------------------
            if (jugadorCantidadHotDog==0 && jugadorCantidadSoda==0) {
                System.out.println("NO ORDENO NADA,automaticamente te llevas el punto de este turno");
                completo++;
                System.out.println(" ___________________________");
                System.out.printf("%13d / 6%n",completo);
                System.out.println(" ___________________________");
            } else {
                //comparar pedido del cliente con el realizado

                if (Arrays.deepEquals(pedidoHotDog,pedidoClienteHotDog) && Arrays.equals(pedidoSoda,pedidoClienteSoda)) {
                    System.out.println(" ___________________________");
                    System.out.println("CORRECTO");
                    completo++;
                    System.out.printf("%13d / 6%n",completo);
                    System.out.println(" ___________________________");
                } else {
                    System.out.println(" ___________________________");
                    System.out.println("INCORRECTO"); 
                    System.out.printf("%13d / 6%n",completo);  
                    System.out.println(" ___________________________");        
                }

            }

        }

        if (completo==6) {
            desbloqueados=2;
        } 
        
        int [] resultado= {desbloqueados,completo};        
       return resultado ; 
    }

    public static void main(String[] args) throws Exception {
        final int PEDIDOS_TOTALES = 6;
        //PARTE DECLARATIVA
        char opcionMenu;
        //nivelels disponibles
        int desbloqueados=1;
        int completoDia1=0;
        int completoDia2=0;
        
        
        Scanner sc =new Scanner(System.in);
        
        //CUERPO
        do {
            //menu
            mostrarPantallaMenu();
            opcionMenu=sc.next().charAt(0);
            switch (opcionMenu) {
                case '1':
                    //elegir el niveles a jugar
                    int [] nivelJugable=mostrarPantallaNiveles(PEDIDOS_TOTALES,sc,desbloqueados,completoDia1,completoDia2);
                    desbloqueados = nivelJugable[0];
                    completoDia1 = nivelJugable[1];
                    completoDia2 = nivelJugable[2];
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
