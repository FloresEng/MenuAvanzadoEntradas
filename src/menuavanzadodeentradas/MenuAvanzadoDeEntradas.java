
package menuavanzadodeentradas;

import java.util.ArrayList;
import java.util.Scanner;

public class MenuAvanzadoDeEntradas {

    static int totalEntradasVendidas;
    static double totalIngresos;
    static int capacidadTotal = 200;
    static ArrayList<Entrada> listaEntradas = new ArrayList<>();
    
    static class Entrada {
        int numeroAsiento;
        String sectorText;
        double precioAsiento;
        String tipoDescuento;
        
        //constructor para buscar y mostrar info de entrada
        Entrada (int numeroAsiento, String sectorText, double precioAsiento, String tipoDescuento) {
            this.numeroAsiento = numeroAsiento;
            this.sectorText = sectorText;
            this.precioAsiento = precioAsiento;
            this.tipoDescuento = tipoDescuento;
        }
    }
    
    public static void main(String[] args) {
        
        double valorEntrada = 0;
        double dctoEst = 0.9;
        double dctoTer = 0.85;
        double dctoMul = 0.85;
        double totalAPagar = 0;       
        boolean continuar = true;        
        int cantidadEntradas = 0;
        int entradasDisponibles;
        String sectorText = null;        
        double precioAsiento;
               
        Scanner sc = new Scanner(System.in);
        
        while (continuar) {
            System.out.println("Bienvenido/a al Teatro Moro!");
            System.out.println("");
            System.out.println("----- Menu de Opciones -----");
            System.out.println("");
            System.out.println("Seleccione accion a realizar:");
            System.out.println("1. Promociones."
                    + "\n2. Venta de Entradas."
                    + "\n3. Busqueda de Entradas."
                    + "\n4. Eliminacion de Entradas."
                    + "\n5. Salir.");
            
               int opcion = 0;
                    try {//validamos que usuario solo ingrese numeros y no letras o simbolos
                        opcion = sc.nextInt();
                    } catch (Exception e) {
                        System.out.println("Entrada invalida. Debe ingresar un numero.");
                        sc.nextLine();//evita que programa entre en bucle
                        continue;
                    }
            
            switch (opcion) {
                case 1:
                    System.out.println("--- Promociones Disponibles ---");
                    System.out.println("Descuento para Estudiantes (6-18 anios): 10% de dcto. ");
                    System.out.println("Descuento para Adulto Mayor (60+ anios): 15% de dcto. ");
                    System.out.println("Descuento adicional por comprar 3 o mas entradas (maximo 4 entradas): 15% de dcto. ");
                    break;
                    
                case 2:
                    System.out.println("--- Menu de Compra ---");
                    System.out.println("Seleccione sector de preferencia:"
                            + "\n1. VIP."
                            + "\n2. Platea."
                            + "\n3. Galeria.");
                    
                    int sector = 0;
                    try {
                        sector = sc.nextInt();
                    } catch (Exception e) {
                        System.out.println("Entrada invalida. Debe ingresar un numero.");
                        sc.nextLine();
                        continue;
                    }                    
                    
                    switch (sector) {
                        case 1:
                            valorEntrada = 20000;
                            sectorText = "VIP";
                            break;
                        case 2:
                            valorEntrada = 15000;
                            sectorText = "Platea";
                            break;
                        case 3: 
                            valorEntrada = 10000;
                            sectorText = "Galeria";
                            break;
                        default:
                            System.out.println("Sector no valido. Intente de nuevo.");
                            continue;                                                                          
                        }//fin switch sector
                    //entradas a comprar
                    String tipoDescuento = "Sin Descuento";//al colocarlo aquí se reinicia su valor en cada compra
                    System.out.println("Cuantas entradas desea comprar?(4 entradas maximo por cliente)");
                    try {
                       cantidadEntradas = sc.nextInt(); 
                    } catch (Exception e){
                        System.out.println("Entrada invalida. Debe ingresar un número.");
                        sc.nextLine();
                        continue;
                    }
                    
                    if (cantidadEntradas <= 0 || cantidadEntradas >=5) {//tiene que ser un entero positivo
                        System.out.println("Cantidad invalida. Intente de nuevo.");
                        continue;
                    }
                    //Validamos cantidad de entradas disponibles
                    entradasDisponibles = (capacidadTotal - totalEntradasVendidas);
                    if (cantidadEntradas > entradasDisponibles) {
                        System.out.println("Entradas insuficientes. Quedan: "+entradasDisponibles);
                        continue;
                    }
                    int [] asientos = new int [cantidadEntradas];//almecenamos asientos elegidos
                    
                    //bucle para elegir los asientos
                    for (int a = 0; a < cantidadEntradas; a++) {//a de asiento
                        boolean asientoValido = false;//inicializamos en false para entrar al bucle while
                        while (!asientoValido) {
                            System.out.println("Escoja asiento numero "+(a+1)+" (1-200)");
                            int asientoElegido = 0;
                            try {
                                asientoElegido = sc.nextInt();
                            } catch (Exception e) {
                                System.out.println("Asiento invalido. Debe ingresar un numero entre 1 y 200.");
                                sc.nextLine();
                                continue;
                            }
                        if (asientoElegido < 1 || asientoElegido > 200) {//validamos que numero escogido esté en el rango
                        System.out.println("Numero de asiento invalido. Debe ingresar un numero entre 1 y 200.");
                        continue;                                
                        }//fin if
                        //verificamos si asiento ya fue escogido
                        boolean repetido = false;
                        for (int r = 0; r < a; r++) {//r de repetido
                            if (asientos [r] == asientoElegido){
                                repetido = true;
                                break;                                
                            }
                        }//fin for 2
                        if (repetido) {
                            System.out.println("Este asiento ya fue seleccionado. Favor eliga otro.");
                        } else {
                            asientos [a] = asientoElegido;
                            asientoValido = true;
                            }//fin if
                        }//fin while                   
                    }//fin for 1
                    
                    //asientos seleccionados
                    System.out.print("Asientos seleccionados: ");
                    for (int s = 0; s < asientos.length; s++) {//s de seleccionados
                    System.out.print(asientos[s] + " ");
                    }
                    System.out.println("");
                    System.out.println("");
                                        
                    System.out.println("Ingrese su edad para obtener descuentos.");
                    int edad = 0;
                    try {
                        edad = sc.nextInt();
                    } catch (Exception e) {
                        System.out.println("Entrada invalida. Debe ingresar un numero.");
                        sc.nextLine();
                        continue;
                    }
                    //Operacion de total a pagar
                    double subTotal = valorEntrada * cantidadEntradas;
                    totalAPagar = subTotal;
                    System.out.println(""
                            + "");
                    //Calculo de dctos
                    if (edad >= 6 && edad <= 18) {//edad escolar
                        System.out.println("10% de Descuento aplicado");
                        totalAPagar *= dctoEst;
                        tipoDescuento = "Estudiante 10% de Dcto.";
                        } else if (edad >= 60) {//3ra edad
                            System.out.println("15% de Descuento aplicado");
                            tipoDescuento = "Adulto Mayor 15% de Dcto.";
                            totalAPagar *= dctoTer; 
                            } else {
                                System.out.println("Edad no aplica para Descuento");
                    }//fin if edad
                    if (cantidadEntradas >= 3) {//dcto por entrada múltiple                        
                        totalAPagar *= dctoMul;
                        if (tipoDescuento.equals("Sin Descuento")) {
                            tipoDescuento = "Compra multiple: 15% de Dcto adicional.";//sin dcto por edad + dcto por cantidad de entradas
                        } else {
                            tipoDescuento += " + 15% de Dcto adicional por compra multiple.";//dcto por edad + dcto por cantidad de entradas
                        }
                        System.out.println("15% de Descuento adicional por comprar 3 o mas entradas!");
                    }
                    System.out.println(""
                            + "-------------------------");
                        System.out.println("Total a pagar: "+totalAPagar);
                        System.out.println("");
                        System.out.println("Disfrute la funcion!");
                        
                      
                    precioAsiento = totalAPagar / cantidadEntradas;    
                    //actualizar datos de venta e ingresos
                    totalEntradasVendidas += cantidadEntradas;
                    totalIngresos += totalAPagar;
                    //almacenamos y acumulamos numero de entrada, sector, tipo de descuento y precio final
                    for (int e = 0; e < cantidadEntradas; e++) {// e de entrada
                        Entrada nueva = new Entrada (asientos[e], sectorText, precioAsiento, tipoDescuento);
                        listaEntradas.add(nueva);
                    }
                    break;
                    
                case 3:
                    System.out.println("--- Busqueda de Entradas ---");
                    System.out.println("");
                    System.out.println("Total de entradas vendidas: "+totalEntradasVendidas);
                    System.out.println("Asientos vendidos: ");
                    for (Entrada e : listaEntradas) {//mostrador de asientos vendidos
                        System.out.print(e.numeroAsiento+ " ");
                    }
                    System.out.println("");
                    System.out.println("Total de ingresos: "+totalIngresos);
                    System.out.println("");
                    System.out.println("Seleccione parametro de busqueda:"
                            + "\n1. Numero de asiento."
                            + "\n2. Sector."
                            + "\n3. Tipo de Descuento.");
                    
                    int buscar = 0;
                    try {
                        buscar = sc.nextInt();
                    } catch (Exception e) {
                        System.out.println("Seleccion invalida. Debe ingresar un numero.");
                        sc.nextLine();
                        break;
                    }
                    
                    switch (buscar) {
                        case 1: 
                            System.out.println("Ingrese numero de asiento:");
                            int asientoBuscado = sc.nextInt();
                            boolean encontrado = false; //entramos bucle for
                            for (Entrada e : listaEntradas) {//bucle para buscar entradas
                                if (e.numeroAsiento == asientoBuscado) {
                                    System.out.println("--------------------" +
                                            "\nAsiento: "+ e.numeroAsiento +
                                            "\nSector: "+ e.sectorText +
                                            "\nPrecio: " + e.precioAsiento +
                                            "\nDescuento: " + e.tipoDescuento +
                                            "\n--------------------");
                                    encontrado = true;                                    
                                }
                            }
                            if (!encontrado)
                                System.out.println("Entrada no encontrada.");
                            break;
                            
                        case 2:
                            sc.nextLine();//evita que haya problemos por leer int y luego string
                            System.out.println("Ingrese sector (VIP, Platea, Galeria)");
                            String sectorBuscado = sc.nextLine();
                            encontrado = false; //entramos bucle for
                            for (Entrada e : listaEntradas) {
                                if (e.sectorText.equalsIgnoreCase(sectorBuscado)) {
                                    System.out.println("--------------------" +
                                            "\nAsiento: "+ e.numeroAsiento +
                                            "\nSector: "+ e.sectorText +
                                            "\nPrecio: " + e.precioAsiento +
                                            "\nDescuento: " + e.tipoDescuento +
                                            "\n--------------------");
                                    encontrado = true;                                   
                                }
                            }
                            if (!encontrado)
                                System.out.println("No se encontraron entradas en ese sector.");
                            break;
                            
                        case 3:
                            sc.nextLine();
                            System.out.println("Ingrese sector tipo de descuento (Estudiante o Adulto Mayor)");
                            String descuentoBuscado = sc.nextLine();
                            encontrado = false; //entramos bucle for
                            for (Entrada e : listaEntradas) {
                                if (e.tipoDescuento.toLowerCase().contains(descuentoBuscado.toLowerCase())) {
                                    //se utiliza toLowerCase().contains() para buscar la palabra dentro de todos los parámetros
                                    //equalsIgnoreCase te pide que seas preciso con lo que estás buscando
                                    System.out.println("--------------------" +
                                            "\nAsiento: "+ e.numeroAsiento +
                                            "\nPrecio: " + e.precioAsiento +
                                            "\nDescuento: " + e.tipoDescuento +
                                            "\n--------------------");
                                    encontrado = true;                                    
                                }
                            }
                            if (!encontrado)
                                System.out.println("No se encontraron entradas con ese tipo de decuento.");
                            break;
                            
                        default:
                            System.out.println("Seleccion invalida. Intente de nuevo");
                            continue;
                    }
                    break;
                    
                    case 4:
                        System.out.println("--- Menu de Eliminacion de Entradas ---");
                        if (listaEntradas.isEmpty()) {//permite al programa continuar si no hay entradas registradas
                            System.out.println("");
                            System.out.println("No hay entradas registradas para eliminar.");
                            break;
                        }
                        boolean eliminado = false; //declaramos falso para entrar en el bucle de eliminación
                        while (!eliminado) { //bucle que se repite hasta eliminar o cancelar
                            System.out.println("");
                            System.out.println("Ingrese el numero de asiento que desea eliminar (o 0 para cancelar):");

                            int asientoEliminar = 0;
                            try {
                                asientoEliminar = sc.nextInt();
                            } catch (Exception e) {
                                System.out.println("Error. Debe ingresar un numero.");
                                sc.nextLine(); //limpia el buffer en caso de error
                                continue; //regresa al inicio del bucle sin salir al menú principal
                            }
                             //opción para cancelar la eliminación
                            if (asientoEliminar == 0) {
                                System.out.println("Accion cancelada. Volviendo al Menu Principal.");
                                System.out.println("");
                                System.out.println("Total de entradas vendidas: " + totalEntradasVendidas);
                                System.out.println("Total de ingresos: " + totalIngresos);
                                break; //salimos del while y volvemos al menú principal
                            }
                            boolean encontrado = false; //inicializamos en falso para buscar dentro de la lista
                            for (int b = 0; b < listaEntradas.size(); b++) {//.size() devuelve el número total de elementos en la lista. Se utiliza como límite para los elementos a recorrer.
                                Entrada e = listaEntradas.get(b);//.get() arroja el elemento en la posición b dentro del listado. Se asigna a e para usar sus datos (numeroAsiento, precioAsiento, etc.)
                                if (e.numeroAsiento == asientoEliminar) {
                                    //reducción de datos tras eliminación de entrada
                                    totalEntradasVendidas--;
                                    totalIngresos -= e.precioAsiento;
                                    listaEntradas.remove(b);//elimina la entrada encontrada de la lista

                                    System.out.println("Entrada con numero de asiento " + asientoEliminar + " ha sido eliminada correctamente.");
                                    System.out.println("");
                                    System.out.println("Total de entradas vendidas: " + totalEntradasVendidas);
                                    System.out.println("Total de ingresos: " + totalIngresos);

                                    eliminado = true; //cambiamos a true para salir del while
                                    encontrado = true; //marcamos como encontrada
                                    break;
                                }
                            }
                            if (!encontrado) {
                            //si no se encuentra el bucle continúa y vuelve a pedir número de asiento
                            System.out.println("No se encontro ninguna entrada con ese numero de asiento. Intente nuevamente.");
                            }           
                        }
                        break;
                    case 5:
                        System.out.println("Gracias por visitar el Teatro Moro");
                        continuar = false;
                        break;
                    default:
                        System.out.println("Opcion no valida. Intente de nuevo");
                        System.out.println("");
                        break;
            }//fin switch opcion            
        }//fin while
        sc.close();
    }
    }



    

