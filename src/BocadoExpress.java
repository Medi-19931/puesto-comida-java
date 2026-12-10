import java.lang.reflect.Array;
import java.nio.charset.UnsupportedCharsetException;
import java.util.Scanner;

public class BocadoExpress {
    //pedidocliente
    private final int PEDIDOS_TOTALES=6;
    private int cantidadHotDog=(int) Math.random()*3;
    //jugador realiza el pedido
    //cantidad de comida a realizar(hotdog,...)
    private int jugadorCantidadHotDog;
    //con salsa o sin salsa
    private String ketchup;
    private String mostaza; 
    //elementos del pedido elejido
    private String salsaElejida;
    private int jugadorCantidadSoda;
    private String [][] pedido; 

    private Scanner sc =new Scanner(System.in);
    
    public static void mostrarPantalla(){
        System.out.println("___________________________________");
        System.out.println("\n          BOCADO EXPRESS");
        System.out.println("___________________________________");
        System.out.println("\n1.Niveles");
        System.out.println("___________________________________");
        System.out.println("\n2.Salir");
        System.out.println("___________________________________");
        System.out.print("\nIngrese la opcion elegida(1 o 2): ");
        
    }

    public static void niveles(int desbloqueados){
        if (desbloqueados==1) {
            System.out.println("___________________________________");
            System.out.println("\n           HOT DOG");
            System.out.println("___________________________________");
            System.out.println("1. | DÍA 1 | ");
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

        return desbloqueados;

        
        
        

    }

    public static void jugarDia1(int PEDIDOS_TOTALES,int jugadorCantidadHotDog,int cantidadHotDog,Scanner sc,String ketchup,String mostaza,String salsaElejida,String[][] pedido,int jugadorCantidadSoda){
        for (int i = 0; i < PEDIDOS_TOTALES; i++) {
            System.out.println("_____________________________________________________________________________________________________________________________________________________________");
            System.out.println("|            | DÍA 1 |               |     |                                                                                                                |");
            System.out.println("|+--------------------------------+  |     |      .      .        .        .       .     .     .    +----------------------------------------------+  .     |");
            System.out.println("||              MENÚ              |  |     |    .  .    .  .     .  .     .  .    .______________.  |   1 x Hotdog - Kétchup y Mostaza             | .  .   |");
            System.out.println("|+--------------------------------+  |     |....    ....    .....    .....    ..../_/_/_/_/_/_/_/|..|   1 x Soda                                   |.    ...|");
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

            //cuantos
            do {
                
                System.out.println(" ___________________________");
                System.out.println("|----REALIZA EL PEDIDO------|");
                System.out.println("|___________________________|");
                System.out.print("Cuantos HotDog (0-3): ");
                jugadorCantidadHotDog=sc.nextInt();
                System.out.println("____________________________");
                

                if (jugadorCantidadHotDog==1) {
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

                            if (ketchup=="si" && mostaza=="si") {
                                salsaElejida="Kétchup y Mostaza";   
                            } else if (ketchup=="si" && mostaza=="no") {
                                salsaElejida="Solo Kétchup";
                            } else if (ketchup=="no" && mostaza=="si") {
                                salsaElejida="Solo Mostaza";
                            } else if (ketchup=="no" && mostaza=="no") {
                                salsaElejida="Sin salsa";
                            } else {
                                System.out.println("Solo escribe si y no");
                            }
                        }
                        
                    } while (ketchup!="si"|ketchup!="no" && mostaza!="si" |mostaza!="no");

                    do {
                        System.out.println("____________________________");
                        System.out.print("Cuatas Sodas (0-9): ");
                        jugadorCantidadSoda=sc.nextInt();
                        System.out.println("____________________________");
                    } while (!jugadorCantidadSoda.equals(0|1|2|3|4|5|6|7|8|9|));

                    //forma el pedido
                    int hotdog=2;
                    for (int j = 0; j < hotdog ; j++) {
                        
                        
                        pedido[j][0]=String.valueOf(jugadorCantidadHotDog);
                        pedido[j][1]=salsaElejida;
                        pedido[j][2]=String.valueOf(jugadorCantidadSoda);

                        
                    }

                } else {
                    do {
                        System.out.println(" ___________________________");
                        System.out.println("|-----HotDog-1--------------|");
                        System.out.println("|___________________________|");
                        System.out.print("Con Kétchup (si o no): ");
                        ketchup=sc.nextLine().toLowerCase();
                        System.out.print("Con Mostaza (si o no): ");
                        mostaza=sc.nextLine().toLowerCase(); 
                        System.out.println("____________________________");

                        if (ketchup=="si" && mostaza=="si") {
                            salsaElejida="Kétchup y Mostaza";   
                        } else if (ketchup=="si" && mostaza=="no") {
                            salsaElejida="Solo Kétchup";
                        } else if (ketchup=="no" && mostaza=="si") {
                            salsaElejida="Solo Mostaza";
                        } else if (ketchup=="no" && mostaza=="no") {
                            salsaElejida="Sin salsa";
                        } else {
                            System.out.println("Solo escribe si y no");
                        }

                        
                    } while (ketchup!="si"|ketchup!="no" && mostaza!="si" |mostaza!="no");
                    
                }
                System.out.println("REALIZA EL PEDIDO ");
            } while (!jugadorCantidad.matches("[0-9]"));
            
        }
        sc.close();
                   
        
    }

    public static void main(String[] args) throws Exception {
        //PARTE DECLARATIVA
        char opcionMenu;
        //elegir el nivel a jugar
        char opcionNiveles;
        //nivelels disponibles
        int desbloqueados=1;
        //JUGADA
        //aleatorio pedido del cliente
        //int cantidadHotDog=(int) Math.random()*3;
        int cantidadSoda=(int) Math.random()*3;
        String [] salsas={"Kétchup y Mostaza","Kétchup","Mostaza","Sin salsa"};
        String salsaElejida=salsas[(int) Math.random()*3];
        //Realizar pedido

        Scanner sc =new Scanner(System.in);
        //final int PEDIDOS_TOTALES=6;
        //CUERPO
        mostrarPantalla();
        opcionMenu=sc.next().charAt(0);
        switch (opcionMenu) {
            case '1':
                niveles();
                opcionNiveles=sc.next().charAt(0);
                switch (opcionNiveles) {
                    case '1':
                        jugarDia1();
                        break;

                    case '2':
                        System.out.println("          | DÍA 2 |");
                        break;
                    
                    case '3':
                        System.out.println("          | DÍA 3 |");
                        break;
                    
                    case '4':
                        System.out.println("          | DÍA 4 |");
                        break;
                    default:
                        break;


                }
            
                
                break;

            case '2':
                
                break;
        
            default:
                System.out.println("ERROR-solo ingrese un numero (1 o 2)");
                break;

        }
        
        sc.close();






        
        

    }
}
