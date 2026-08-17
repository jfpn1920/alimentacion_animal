import java.util.Scanner;
public class alimentacion_animal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] animales = new String[10];
        String[] especies = new String[10];
        String[] alimentos = new String[10];
        double[] cantidades = new double[10];
        int[] comidasDiarias = new int[10];
        double[] costosKg = new double[10];
        String[] fechas = new String[10];
        String[] estados = new String[10];
        int total = 0;
        int opcion;
        //-------------------------------------------//
        //--|menu_principal_de_alimentacion_animal|--//
        //-------------------------------------------//
        do {
            System.out.println("menu principal de alimentacion animal");
            System.out.println("1) Registrar alimentacion");
            System.out.println("2) Editar alimentacion");
            System.out.println("3) Listar alimentaciones");
            System.out.println("4) Buscar alimentacion");
            System.out.println("5) Eliminar alimentacion");
            System.out.println("6) Mostrar resumen alimenticio");
            System.out.println("7) Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                //----------------------------//
                //--|registrar_alimentacion|--//
                //----------------------------//
                case 1:
                    if (total >= animales.length) {
                        System.out.println("No hay espacio para registrar mas alimentaciones.");
                        break;
                    }
                    int id = total + 1;
                    System.out.println("registro de alimentacion animal");
                    System.out.println("id de la alimentacion a registrar: " + id);
                    System.out.print("nombre del animal: ");
                    animales[total] = entrada.nextLine();
                    System.out.print("especie: ");
                    especies[total] = entrada.nextLine();
                    System.out.print("tipo de alimento: ");
                    alimentos[total] = entrada.nextLine();
                    System.out.print("cantidad suministrada (kg): ");
                    cantidades[total] = entrada.nextDouble();
                    System.out.print("numero de comidas diarias: ");
                    comidasDiarias[total] = entrada.nextInt();
                    System.out.print("costo por kg: ");
                    costosKg[total] = entrada.nextDouble();
                    entrada.nextLine();
                    System.out.print("fecha de alimentacion: ");
                    fechas[total] = entrada.nextLine();
                    System.out.print("estado del animal: ");
                    estados[total] = entrada.nextLine();
                    System.out.println("Alimentacion registrada correctamente.");
                    total++;
                    break;
                //-------------------------//
                //--|editar_alimentacion|--//
                //-------------------------//
                case 2:
                    if (total == 0) {
                        System.out.println("No existen registros de alimentacion.");
                        break;
                    }
                    System.out.println("Datos de las alimentaciones");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Animal: " + animales[i] + " | Especie: " + especies[i] + " | Alimento: " + alimentos[i] + " | Cantidad: " + cantidades[i] + " kg | Comidas: " + comidasDiarias[i] + " | Costo kg: " + costosKg[i] + " | Fecha: " + fechas[i] + " | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID de la alimentacion: ");
                    int idBuscar = entrada.nextInt();
                    entrada.nextLine();
                    if (idBuscar >= 1 && idBuscar <= total) {
                        int posicion = idBuscar - 1;
                        System.out.println("Editar el dato de la alimentacion");
                        System.out.print("Nuevo nombre del animal: ");
                        animales[posicion] = entrada.nextLine();
                        System.out.print("Nueva especie: ");
                        especies[posicion] = entrada.nextLine();
                        System.out.print("Nuevo tipo de alimento: ");
                        alimentos[posicion] = entrada.nextLine();
                        System.out.print("Nueva cantidad suministrada (kg): ");
                        cantidades[posicion] = entrada.nextDouble();
                        System.out.print("Nuevo numero de comidas diarias: ");
                        comidasDiarias[posicion] = entrada.nextInt();
                        System.out.print("Nuevo costo por kg: ");
                        costosKg[posicion] = entrada.nextDouble();
                        entrada.nextLine();
                        System.out.print("Nueva fecha de alimentacion: ");
                        fechas[posicion] = entrada.nextLine();
                        System.out.print("Nuevo estado del animal: ");
                        estados[posicion] = entrada.nextLine();
                        System.out.println("Alimentacion actualizada correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //---------------------------//
                //--|listar_alimentaciones|--//
                //---------------------------//
                case 3:
                    if (total == 0) {
                        System.out.println("No existen registros de alimentacion.");
                    } else {
                        System.out.println("Lista de alimentaciones");
                        for (int i = 0; i < total; i++) {
                            System.out.println("ID: " + (i + 1) + " | Animal: " + animales[i] + " | Especie: " + especies[i] + " | Alimento: " + alimentos[i] + " | Cantidad: " + cantidades[i] + " kg | Comidas: " + comidasDiarias[i] + " | Costo kg: " + costosKg[i] + " | Fecha: " + fechas[i] + " | Estado: " + estados[i]);
                        }
                    }
                    break;
                //-------------------------//
                //--|buscar_alimentacion|--//
                //-------------------------//
                case 4:
                    if (total == 0) {
                        System.out.println("No existen registros de alimentacion.");
                        break;
                    }
                    System.out.println("busqueda de alimentacion");
                    System.out.print("ingresa la id para buscar alimentacion: ");
                    int idBusqueda = entrada.nextInt();
                    entrada.nextLine();
                    if (idBusqueda >= 1 && idBusqueda <= total) {
                        int posicion = idBusqueda - 1;
                        System.out.println("Datos de la alimentacion encontrada:");
                        System.out.println("ID: " + idBusqueda + " | Animal: " + animales[posicion] + " | Especie: " + especies[posicion] + " | Alimento: " + alimentos[posicion] + " | Cantidad: " + cantidades[posicion] + " kg | Comidas: " + comidasDiarias[posicion] + " | Costo kg: " + costosKg[posicion] + " | Fecha: " + fechas[posicion] + " | Estado: " + estados[posicion]);
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //---------------------------//
                //--|eliminar_alimentacion|--//
                //---------------------------//
                case 5:
                    if (total == 0) {
                        System.out.println("No existen registros de alimentacion.");
                        break;
                    }
                    System.out.println("Datos de las alimentaciones");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Animal: " + animales[i] + " | Especie: " + especies[i] + " | Alimento: " + alimentos[i] + " | Cantidad: " + cantidades[i] + " kg | Comidas: " + comidasDiarias[i] + " | Costo kg: " + costosKg[i] + " | Fecha: " + fechas[i] + " | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID de la alimentacion a eliminar: ");
                    int idEliminar = entrada.nextInt();
                    entrada.nextLine();
                    if (idEliminar >= 1 && idEliminar <= total) {
                        int posicion = idEliminar - 1;
                        for (int i = posicion; i < total - 1; i++) {
                            animales[i] = animales[i + 1];
                            especies[i] = especies[i + 1];
                            alimentos[i] = alimentos[i + 1];
                            cantidades[i] = cantidades[i + 1];
                            comidasDiarias[i] = comidasDiarias[i + 1];
                            costosKg[i] = costosKg[i + 1];
                            fechas[i] = fechas[i + 1];
                            estados[i] = estados[i + 1];
                        }
                        total--;
                        System.out.println("Alimentacion eliminada correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //---------------------------------//
                //--|mostrar_resumen_alimenticio|--//
                //---------------------------------//
                case 6:
                    if (total == 0) {
                        System.out.println("No existen registros de alimentacion.");
                        break;
                    }
                    double cantidadTotal = 0;
                    double costoTotal = 0;
                    double mayorCantidad = cantidades[0];
                    int posicionMayor = 0;
                    int saludables = 0;
                    int tratamiento = 0;
                    int otrosEstados = 0;
                    for (int i = 0; i < total; i++) {
                        cantidadTotal += cantidades[i];
                        costoTotal += cantidades[i] * costosKg[i];
                        if (cantidades[i] > mayorCantidad) {
                            mayorCantidad = cantidades[i];
                            posicionMayor = i;
                        }
                        if (estados[i].equalsIgnoreCase("Saludable")) {
                            saludables++;
                        } else if (estados[i].equalsIgnoreCase("En tratamiento")) {
                            tratamiento++;
                        } else {
                            otrosEstados++;
                        }
                    }
                    double promedioCantidad = cantidadTotal / total;
                    System.out.println("resumen de alimentacion animal");
                    System.out.println("Registros: " + total);
                    System.out.println("Alimento suministrado: " + cantidadTotal + " kg");
                    System.out.println("Costo total: " + costoTotal);
                    System.out.println("Promedio de alimento: " + promedioCantidad + " kg");
                    System.out.println("Mayor cantidad: " + animales[posicionMayor] + " - " + mayorCantidad + " kg");
                    System.out.println("Alimento mas utilizado:");
                    String alimentoMayor = alimentos[0];
                    int cantidadAlimentoMayor = 0;
                    for (int i = 0; i < total; i++) {
                        int cantidadAlimento = 0;
                        for (int j = 0; j < total; j++) {
                            if (alimentos[i].equalsIgnoreCase(alimentos[j])) {
                                cantidadAlimento++;
                            }
                        }
                        if (cantidadAlimento > cantidadAlimentoMayor) {
                            cantidadAlimentoMayor = cantidadAlimento;
                            alimentoMayor = alimentos[i];
                        }
                    }
                    System.out.println(alimentoMayor);
                    System.out.println("Animales saludables: " + saludables);
                    System.out.println("En tratamiento: " + tratamiento);
                    System.out.println("Otros estados: " + otrosEstados);
                    break;
                //------------------------------//
                //--|salir_del_menu_principal|--//
                //------------------------------//
                case 7:
                    System.out.println("Gracias por utilizar Alimentacion Animal.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 7);
        entrada.close();
    }
}