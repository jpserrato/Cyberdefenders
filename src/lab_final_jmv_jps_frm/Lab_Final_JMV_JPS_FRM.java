/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package lab_final_jmv_jps_frm;

import javax.swing.JOptionPane;
import javax.swing.JFrame;
import java.util.Scanner;

public class Lab_Final_JMV_JPS_FRM {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 3) {
            System.out.println("=== CYBERDEFENDERS ===");
            System.out.println("1. Miscelánea de Juegos");
            System.out.println("2. Procesos Matemáticos");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            String entrada = sc.nextLine();
            while (entrada.trim().length() == 0) {
                entrada = sc.nextLine();
            }
            int valido = validarEntero(entrada);
            if (valido == 1) {
                try {
                    opcion = Integer.parseInt(entrada);
                } catch (Exception e) {
                    opcion = 0;
                }
            } else {
                opcion = 0;
            }

            if (opcion == 1) {
                menuJuegos();
            }
            if (opcion == 2) {
                menuProcesos(sc);
            }
            if (opcion == 3) {
                System.out.println("Gracias por usar CyberDefenders.");
            }
            if (opcion < 1 || opcion > 3) {
                System.out.println("Opción no válida.");
            }
        }

        sc.close();
    }

    // Valida que la cadena sea un entero no vacío 
    static int validarEntero(String txt) {
        if (txt == null || txt.length() == 0) return 0;
        int largo = txt.length();
        int i = 0;
        while (i < largo) {
            char c = txt.charAt(i);
            if (c < '0' || c > '9') return 0;
            i++;
        }
        return 1;
    }

    // Valida que la cadena represente un número real 
    static int validarDouble(String txt) {
        if (txt == null || txt.length() == 0) return 0;
        int largo = txt.length();
        int i = 0;
        int puntos = 0;
        if (txt.charAt(0) == '-' && largo > 1) {
            i = 1; // permitir signo negativo al inicio
        }
        while (i < largo) {
            char c = txt.charAt(i);
            if (c == '.') {
                puntos++;
                if (puntos > 1) return 0;
            } if (c < '0' || c > '9') {
                return 0;
            }
            i++;
        }
        return 1;
    }

    // MISCELÁNEA DE JUEGOS
    static void menuJuegos() {
    JFrame top = new JFrame();
    top.setAlwaysOnTop(true);
    top.setLocationRelativeTo(null);

    int op = 0;
    while (op != 4) {
        String menu = "--- MISCELÁNEA DE JUEGOS ---\n"
                + "1. Conteniendo Virus\n"
                + "2. Punto y Fama\n"
                + "3. La Margarita\n"
                + "4. Regresar\n"
                + "Seleccione una opción:";

        // Para que siempre quede por encima
        String entrada = JOptionPane.showInputDialog(top, menu);

        if (entrada == null) entrada = "4";

        int valido = validarEntero(entrada);
        if (valido == 1) op = Integer.parseInt(entrada);
        else op = 0;

        if (op == 1) conteniendoVirus();
        if (op == 2) puntoFama();
        if (op == 3) laMargarita();
        if (op == 4) JOptionPane.showMessageDialog(top, "Regresando al menú principal...");
        if (op < 1 || op > 4) JOptionPane.showMessageDialog(top, "Opción inválida.");
    }
}
    // CONTENIENDO VIRUS 
    static void conteniendoVirus() {

    JOptionPane.showMessageDialog(null,
        "Bienvenido al juego 'Conteniendo Virus'");

    int jugadores = 0;
    int valido = 0;

    while (valido == 0) {
        String entrada = JOptionPane.showInputDialog("Ingrese cantidad de jugadores (2 a 4):");

        if (entrada == null) {
            JOptionPane.showMessageDialog(null, "Acción cancelada. Volviendo al menú principal.");
            return;  // ← volver al menú
        }

        if (entrada.length() > 0) {
            if (entrada.equals("2")) { jugadores = 2; valido = 1; }
            else if (entrada.equals("3")) { jugadores = 3; valido = 1; }
            else if (entrada.equals("4")) { jugadores = 4; valido = 1; }
            else {
                JOptionPane.showMessageDialog(null, "Ingrese un valor válido (2 a 4).");
            }
        }
    }

    int v1 = 0, v2 = 0, v3 = 0, v4 = 0;

    while (v1 < 1) {
        String entrada = JOptionPane.showInputDialog("Virus para jugador 1 (mínimo 1, máximo 5):");

        if (entrada == null) {
            JOptionPane.showMessageDialog(null, "Acción cancelada. Volviendo al menú principal.");
            return;
        }

        if (entrada.length() > 0) {
            if (entrada.equals("1")) v1 = 1;
            if (entrada.equals("2")) v1 = 2;
            if (entrada.equals("3")) v1 = 3;
            if (entrada.equals("4")) v1 = 4;
            if (entrada.equals("5")) v1 = 5;
        }
    }

    while (v2 < 1) {
        String entrada = JOptionPane.showInputDialog("Virus para jugador 2 (mínimo 1, máximo 5):");

        if (entrada == null) {
            JOptionPane.showMessageDialog(null, "Acción cancelada. Volviendo al menú principal.");
            return;
        }

        if (entrada.length() > 0) {
            if (entrada.equals("1")) v2 = 1;
            if (entrada.equals("2")) v2 = 2;
            if (entrada.equals("3")) v2 = 3;
            if (entrada.equals("4")) v2 = 4;
            if (entrada.equals("5")) v2 = 5;
        }
    }

    if (jugadores >= 3) {
        while (v3 < 1) {
            String entrada = JOptionPane.showInputDialog("Virus para jugador 3 (mínimo 1, máximo 5):");

            if (entrada == null) {
                JOptionPane.showMessageDialog(null, "Acción cancelada. Volviendo al menú principal.");
                return;
            }

            if (entrada.length() > 0) {
                if (entrada.equals("1")) v3 = 1;
                if (entrada.equals("2")) v3 = 2;
                if (entrada.equals("3")) v3 = 3;
                if (entrada.equals("4")) v3 = 4;
                if (entrada.equals("5")) v3 = 5;
            }
        }
    }

    if (jugadores == 4) {
        while (v4 < 1) {
            String entrada = JOptionPane.showInputDialog("Virus para jugador 4 (mínimo 1, máximo 5):");

            if (entrada == null) {
                JOptionPane.showMessageDialog(null, "Acción cancelada. Volviendo al menú principal.");
                return;
            }

            if (entrada.length() > 0) {
                if (entrada.equals("1")) v4 = 1;
                if (entrada.equals("2")) v4 = 2;
                if (entrada.equals("3")) v4 = 3;
                if (entrada.equals("4")) v4 = 4;
                if (entrada.equals("5")) v4 = 5;
            }
        }
    }

    int s1 = 0, s2 = 0, s3 = 0, s4 = 0, s5 = 0, s6 = 0;

    int c1 = 1, c2 = 2, c3 = 3, c4 = 4, c5 = 5;

    int turno = 1;
    boolean jugando = true;

    while (jugando) {

        if (turno == 1 && v1 == 0) turno++;
        if (turno == 2 && v2 == 0) turno++;
        if (turno == 3 && jugadores >= 3 && v3 == 0) turno++;
        if (turno == 4 && jugadores == 4 && v4 == 0) turno++;

        if (turno > jugadores) turno = 1;

        int dado = (int) (Math.random() * 6) + 1;
        JOptionPane.showMessageDialog(null, "Jugador " + turno + " lanzó: " + dado);

        int capacidad = 0;
        int servidor = 0;

        if (dado == 1) { capacidad = c1; servidor = s1; }
        if (dado == 2) { capacidad = c2; servidor = s2; }
        if (dado == 3) { capacidad = c3; servidor = s3; }
        if (dado == 4) { capacidad = c4; servidor = s4; }
        if (dado == 5) { capacidad = c5; servidor = s5; }

        if (dado == 6) {
            s6++;
            if (turno == 1) v1--;
            if (turno == 2) v2--;
            if (turno == 3) v3--;
            if (turno == 4) v4--;
            JOptionPane.showMessageDialog(null, "Virus almacenado en servidor 6 (infinito)");
        }

        if (dado != 6) {

            if (servidor < capacidad) {
                servidor++;

                if (turno == 1) v1--;
                if (turno == 2) v2--;
                if (turno == 3) v3--;
                if (turno == 4) v4--;

            } else {

                if (turno == 1) v1 += servidor;
                if (turno == 2) v2 += servidor;
                if (turno == 3) v3 += servidor;
                if (turno == 4) v4 += servidor;

                servidor = 0;
                JOptionPane.showMessageDialog(null, "Servidor colapsó y los virus se devolvieron al jugador. Pierde el turno.");
                turno++;
            }

            if (dado == 1) s1 = servidor;
            if (dado == 2) s2 = servidor;
            if (dado == 3) s3 = servidor;
            if (dado == 4) s4 = servidor;
            if (dado == 5) s5 = servidor;
        }

        String estado = "Estado:\nJugador1: " + v1 + "\nJugador2: " + v2
                + "\nJugador3: " + v3 + "\nJugador4: " + v4
                + "\nServidor1: " + s1 + "/" + c1
                + "\nServidor2: " + s2 + "/" + c2
                + "\nServidor3: " + s3 + "/" + c3
                + "\nServidor4: " + s4 + "/" + c4
                + "\nServidor5: " + s5 + "/" + c5
                + "\nServidor6: " + s6 + " (infinito)";
        JOptionPane.showMessageDialog(null, estado);

        if (v1 == 0 || v2 == 0 || (jugadores >= 3 && v3 == 0) || (jugadores == 4 && v4 == 0)) {
            JOptionPane.showMessageDialog(null, "¡Un jugador ha quedado sin virus! Fin del juego.");
            jugando = false;
        } else {
            turno++;
            if (turno > jugadores) turno = 1;
        }
    }
}

    // PUNTO Y FAMA
    static void puntoFama() {
    JOptionPane.showMessageDialog(null, "Bienvenido a Punto y Fama\nAdivina el código secreto de 4 dígitos diferentes.");

    // Para pedir cuantos jugadores participarán
    String jugadoresTxt = JOptionPane.showInputDialog("¿Cuántos jugadores participarán? (1 a 8)");

    // Para que al cancelar vuelva al menú
    if (jugadoresTxt == null) {
        return;
    }

    int jugadores = 1;
    if (jugadoresTxt != null) {
        if (jugadoresTxt.equals("1")) {
            jugadores = 1;
        }
        if (jugadoresTxt.equals("2")) {
            jugadores = 2;
        }
        if (jugadoresTxt.equals("3")) {
            jugadores = 3;
        }
        if (jugadoresTxt.equals("4")) {
            jugadores = 4;
        }
        if (jugadoresTxt.equals("5")) {
            jugadores = 5;
        }
        if (jugadoresTxt.equals("6")) {
            jugadores = 6;
        }
        if (jugadoresTxt.equals("7")) {
            jugadores = 7;
        }
        if (jugadoresTxt.equals("8")) {
            jugadores = 8;
        }
    }

    // Generación de código aleatorio de 4 dígitos diferentes
    int c1 = (int) (Math.random() * 10);
    int c2 = (int) (Math.random() * 10);
    while (c2 == c1) {
        c2 = (int) (Math.random() * 10);
    }
    int c3 = (int) (Math.random() * 10);
    while (c3 == c1 || c3 == c2) {
        c3 = (int) (Math.random() * 10);
    }
    int c4 = (int) (Math.random() * 10);
    while (c4 == c1 || c4 == c2 || c4 == c3) {
        c4 = (int) (Math.random() * 10);
    }

    int intentos = 0;
    int acertado = 0;
    int turno = 1;

    while (acertado == 0) {

        if (turno > jugadores) {
            turno = 1;
        } // Reinicio de turnos

        // Pedir los 4 dígitos uno por uno
        String s1 = JOptionPane.showInputDialog("Jugador " + turno + " → Dígito 1:");
        if (s1 == null) return; 

        String s2 = JOptionPane.showInputDialog("Jugador " + turno + " → Dígito 2:");
        if (s2 == null) return; 

        String s3 = JOptionPane.showInputDialog("Jugador " + turno + " → Dígito 3:");
        if (s3 == null) return; 

        String s4 = JOptionPane.showInputDialog("Jugador " + turno + " → Dígito 4:");
        if (s4 == null) return; 

        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int valido = 1;

        if (s1 != null && s2 != null && s3 != null && s4 != null) {

            // validar s1
            if (s1.equals("0")) {
                i1 = 0;
            }
            if (s1.equals("1")) {
                i1 = 1;
            }
            if (s1.equals("2")) {
                i1 = 2;
            }
            if (s1.equals("3")) {
                i1 = 3;
            }
            if (s1.equals("4")) {
                i1 = 4;
            }
            if (s1.equals("5")) {
                i1 = 5;
            }
            if (s1.equals("6")) {
                i1 = 6;
            }
            if (s1.equals("7")) {
                i1 = 7;
            }
            if (s1.equals("8")) {
                i1 = 8;
            }
            if (s1.equals("9")) {
                i1 = 9;
            }
            if (valido == 1) {
                if (!s2.equals("0") && !s2.equals("1") && !s2.equals("2") && !s1.equals("3")
                        && !s1.equals("4") && !s1.equals("5") && !s1.equals("6") && !s1.equals("7")
                        && !s1.equals("8") && !s1.equals("9")) {
                    valido = 0;
                }
            }

            // validar s2
            if (s2.equals("0")) {
                i2 = 0;
            }
            if (s2.equals("1")) {
                i2 = 1;
            }
            if (s2.equals("2")) {
                i2 = 2;
            }
            if (s2.equals("3")) {
                i2 = 3;
            }
            if (s2.equals("4")) {
                i2 = 4;
            }
            if (s2.equals("5")) {
                i2 = 5;
            }
            if (s2.equals("6")) {
                i2 = 6;
            }
            if (s2.equals("7")) {
                i2 = 7;
            }
            if (s2.equals("8")) {
                i2 = 8;
            }
            if (s2.equals("9")) {
                i2 = 9;
            }
            if (!s2.equals("0") && !s2.equals("1") && !s2.equals("2") && !s2.equals("3")
                    && !s2.equals("4") && !s2.equals("5") && !s2.equals("6") && !s2.equals("7")
                    && !s2.equals("8") && !s2.equals("9")) {
                valido = 0;
            }

            // validar s3
            if (s3.equals("0")) {
                i3 = 0;
            }
            if (s3.equals("1")) {
                i3 = 1;
            }
            if (s3.equals("2")) {
                i3 = 2;
            }
            if (s3.equals("3")) {
                i3 = 3;
            }
            if (s3.equals("4")) {
                i3 = 4;
            }
            if (s3.equals("5")) {
                i3 = 5;
            }
            if (s3.equals("6")) {
                i3 = 6;
            }
            if (s3.equals("7")) {
                i3 = 7;
            }
            if (s3.equals("8")) {
                i3 = 8;
            }
            if (s3.equals("9")) {
                i3 = 9;
            }
            if (valido == 1) {
                if (!s3.equals("0") && !s3.equals("1") && !s3.equals("2") && !s3.equals("3")
                        && !s3.equals("4") && !s3.equals("5") && !s3.equals("6") && !s3.equals("7")
                        && !s3.equals("8") && !s3.equals("9")) {
                    valido = 0;
                }
            }

            // validar s4
            if (s4.equals("0")) {
                i4 = 0;
            }
            if (s4.equals("1")) {
                i4 = 1;
            }
            if (s4.equals("2")) {
                i4 = 2;
            }
            if (s4.equals("3")) {
                i4 = 3;
            }
            if (s4.equals("4")) {
                i4 = 4;
            }
            if (s4.equals("5")) {
                i4 = 5;
            }
            if (s4.equals("6")) {
                i4 = 6;
            }
            if (s4.equals("7")) {
                i4 = 7;
            }
            if (s4.equals("8")) {
                i4 = 8;
            }
            if (s4.equals("9")) {
                i4 = 9;
            }
            if (valido == 1) {
                if (!s4.equals("0") && !s4.equals("1") && !s4.equals("2") && !s4.equals("3")
                        && !s4.equals("4") && !s4.equals("5") && !s4.equals("6") && !s4.equals("7")
                        && !s4.equals("8") && !s4.equals("9")) {
                    valido = 0;
                }
            }

            if (i1 == i2 || i1 == i3 || i1 == i4 || i2 == i3 || i2 == i4 || i3 == i4) {
                valido = 0;
            }

        } else {
            valido = 0;
        }

        if (valido == 1) {
            intentos = intentos + 1;

            int famas = 0;
            int puntos = 0;

            // Calcular famas
            if (i1 == c1) {
                famas = famas + 1;
            }
            if (i2 == c2) {
                famas = famas + 1;
            }
            if (i3 == c3) {
                famas = famas + 1;
            }
            if (i4 == c4) {
                famas = famas + 1;
            }

            // Calcular puntos
            if (i1 == c2 || i1 == c3 || i1 == c4) {
                puntos = puntos + 1;
            }
            if (i2 == c1 || i2 == c3 || i2 == c4) {
                puntos = puntos + 1;
            }
            if (i3 == c1 || i3 == c2 || i3 == c4) {
                puntos = puntos + 1;
            }
            if (i4 == c1 || i4 == c2 || i4 == c3) {
                puntos = puntos + 1;
            }

            JOptionPane.showMessageDialog(null, "Jugador " + turno + " → Intento #" + intentos
                    + "\nFamas: " + famas + "\nPuntos: " + puntos);

            if (famas == 4) {
                acertado = 1;
                String seguridad = "";
                if (intentos >= 1 && intentos <= 3) {
                    seguridad = "Muy inseguro";
                }
                if (intentos >= 4 && intentos <= 6) {
                    seguridad = "Débil";
                }
                if (intentos >= 7 && intentos <= 10) {
                    seguridad = "Moderado";
                }
                if (intentos >= 11 && intentos <= 20) {
                    seguridad = "Seguro";
                }
                if (intentos >= 21) {
                    seguridad = "Muy seguro";
                }

                JOptionPane.showMessageDialog(null, "¡Felicidades, Jugador " + turno
                        + "! Has adivinado el código."
                        + "\nNúmero de intentos: " + intentos
                        + "\nNivel de seguridad del código: " + seguridad);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Entrada inválida. Ingresa 4 dígitos diferentes.");
        }

        turno = turno + 1;
    }
}


        
        
    // LA MARGARITA 
    static void laMargarita() {
    JOptionPane.showMessageDialog(null, "Bienvenido a 'La Margarita' 🌼\nTurnos para dos jugadores, elige tu pétalo y gana!");

    int p1 = 0, p2 = 0, p3 = 0, p4 = 0, p5 = 0, p6 = 0, p7 = 0, p8 = 0, p9 = 0;
    int turno = 1;
    int jugadas = 0;
    int ganador = 0;

    while (ganador == 0 && jugadas < 9) {
        String flor = ""
                + "      (1) - (2) - (3)\n"
                + "         |     |     |\n"
                + "      (4) - (5) - (6)\n"
                + "         |     |     |\n"
                + "      (7) - (8) - (9)\n";

        String entrada = JOptionPane.showInputDialog(
                flor + "\nJugador " + turno + ", elige un pétalo (1-9) o dos contiguos (12,23,...,89):");

        int valido = 0;
        if (entrada == null) {
            JOptionPane.showMessageDialog(null, "Juego cancelado.");
            return; 
        }
        // --------------------------------------------------------------------

        // Movimiento de un solo digito
        if (entrada.equals("1") && p1 == 0) { p1 = turno; valido = 1; jugadas++; }
        if (entrada.equals("2") && p2 == 0) { p2 = turno; valido = 1; jugadas++; }
        if (entrada.equals("3") && p3 == 0) { p3 = turno; valido = 1; jugadas++; }
        if (entrada.equals("4") && p4 == 0) { p4 = turno; valido = 1; jugadas++; }
        if (entrada.equals("5") && p5 == 0) { p5 = turno; valido = 1; jugadas++; }
        if (entrada.equals("6") && p6 == 0) { p6 = turno; valido = 1; jugadas++; }
        if (entrada.equals("7") && p7 == 0) { p7 = turno; valido = 1; jugadas++; }
        if (entrada.equals("8") && p8 == 0) { p8 = turno; valido = 1; jugadas++; }
        if (entrada.equals("9") && p9 == 0) { p9 = turno; valido = 1; jugadas++; }

        //Movimiento para dos digitos
        if (entrada.equals("12") && p1 == 0 && p2 == 0) { p1 = turno; p2 = turno; valido = 1; jugadas += 2; }
        if (entrada.equals("23") && p2 == 0 && p3 == 0) { p2 = turno; p3 = turno; valido = 1; jugadas += 2; }
        if (entrada.equals("34") && p3 == 0 && p4 == 0) { p3 = turno; p4 = turno; valido = 1; jugadas += 2; }
        if (entrada.equals("45") && p4 == 0 && p5 == 0) { p4 = turno; p5 = turno; valido = 1; jugadas += 2; }
        if (entrada.equals("56") && p5 == 0 && p6 == 0) { p5 = turno; p6 = turno; valido = 1; jugadas += 2; }
        if (entrada.equals("67") && p6 == 0 && p7 == 0) { p6 = turno; p7 = turno; valido = 1; jugadas += 2; }
        if (entrada.equals("78") && p7 == 0 && p8 == 0) { p7 = turno; p8 = turno; valido = 1; jugadas += 2; }
        if (entrada.equals("89") && p8 == 0 && p9 == 0) { p8 = turno; p9 = turno; valido = 1; jugadas += 2; }

        if (valido == 1) {

            // Si todos los pétalos están llenos entonces hay ganador por llenado total
            if (p1 != 0 && p2 != 0 && p3 != 0 && p4 != 0 && p5 != 0 && p6 != 0 && p7 != 0 && p8 != 0 && p9 != 0) {
                ganador = turno;
            }

            if (ganador == 0 && jugadas < 9) {
                turno = 3 - turno; 
            }
        } else {
            JOptionPane.showMessageDialog(null, "Posición inválida o ya ocupada. Intenta de nuevo.");
        }
    }

    if (ganador != 0) {
        JOptionPane.showMessageDialog(null, "¡Felicidades! Jugador " + ganador + " gana la partida.");
    } else {
        JOptionPane.showMessageDialog(null, "Empate. No hay ganador.");
    }
}

    //PROCESOS MATEMÁTICOS
    static void menuProcesos(Scanner sc) {
        int op = 0;
        while (op != 5) {
            System.out.println("--- PROCESOS MATEMÁTICOS ---");
            System.out.println("1. Multiplicación Rusa");
            System.out.println("2. Clave de un Número");
            System.out.println("3. Series de Taylor (Sen/Cos)");
            System.out.println("4. Conversión de hexadecimal a decimal");
            System.out.println("5. Regresar");
            System.out.print("Seleccione una opción: ");

            String entrada = sc.nextLine();
            while (entrada.trim().length() == 0) {
                entrada = sc.nextLine();
            }
            int valido = validarEntero(entrada);
            if (valido == 1) op = Integer.parseInt(entrada);
            else op = 0;

            if (op == 1) multiplicacionRusa(sc);
            if (op == 2) claveNumero(sc);
            if (op == 3) seriesTaylor(sc);
            if (op == 4) conversionHexDecimal(sc);
            if (op < 1 || op > 5) System.out.println("Opción inválida.");
        }
    }
    // MULTIPLICACION RUSA
    static void multiplicacionRusa(Scanner sc) {
        System.out.print("Ingrese el multiplicador (enteros positivos): ");
        String a = sc.nextLine();
        System.out.print("Ingrese el multiplicando (enteros positivos): ");
        String b = sc.nextLine();

        if (validarEntero(a) == 0 || validarEntero(b) == 0) {
            System.out.println("Entrada inválida. Deben ser enteros positivos.");
            return;
        }

        int x = Integer.parseInt(a);
        int y = Integer.parseInt(b);
        int suma = 0;

        while (x >= 1) {
            if (x % 2 == 1) suma = suma + y;
            x = x / 2;
            y = y * 2;
        }

        System.out.println("Resultado: " + suma);
    }
    
    // NUMERO CLAVE

    static void claveNumero(Scanner sc) {
        System.out.print("Ingrese un número entero: ");
        String n = sc.nextLine();
        if (n == null || n.length() == 0) {
            System.out.println("Entrada inválida.");
            return;
        }

        int negativo = 0;
        if (n.charAt(0) == '-') negativo = 1;

        String dig = n;
        if (negativo == 1) {
            dig = n.substring(1); 
        }

        if (validarEntero(dig) == 0) {
            System.out.println("Entrada inválida.");
            return;
        }

        if (negativo == 1) {
            System.out.println("Clave = -1");
            return;
        }

        int largo = dig.length();
        int i = largo - 1;
        int mult = 2;
        int suma = 0;

        while (i >= 0) {
            int d = dig.charAt(i) - '0';
            suma = suma + (d * mult);
            mult = mult + 1;
            i = i - 1;
        }

        int clave = suma % 10;
        System.out.println("Clave = " + clave);
    }
    
        // Lo de Taylor

    static void seriesTaylor(Scanner sc) {
        System.out.print("Ingrese x (en radianes, por ejemplo 1.5708 para PI/2): ");
        String xs = sc.nextLine();
        System.out.print("Ingrese límite de la serie (entero positivo, por ejemplo 5 ó 10): ");
        String ls = sc.nextLine();

        if (validarDouble(xs) == 0) {
            System.out.println("Entrada inválida para x.");
            return;
        }
        if (validarEntero(ls) == 0) {
            System.out.println("Entrada inválida para el límite (debe ser entero).");
            return;
        }

        double x = Double.parseDouble(xs);
        int n = Integer.parseInt(ls);

        double sen = 0.0;
        double cos = 0.0;

        int k = 0;
        while (k < n) {
            double numSen = potencia(x, 2 * k + 1);
            double denSen = factorial(2 * k + 1);
            double termSen = numSen * ( (signo(k) == 1) ? 1.0 : -1.0 ) / denSen;
            sen = sen + termSen;

            double numCos = potencia(x, 2 * k);
            double denCos = factorial(2 * k);
            double termCos = numCos * ( (signo(k) == 1) ? 1.0 : -1.0 ) / denCos;
            cos = cos + termCos;

            k = k + 1;
        }

        System.out.println("Sen(x) ≈ " + sen);
        System.out.println("Cos(x) ≈ " + cos);
    }


    static double potencia(double b, int e) {
        double r = 1.0;
        int i = 0;
        while (i < e) {
            r = r * b;
            i = i + 1;
        }
        return r;
    }


    static double factorial(int n) {
        if (n < 0) return 1.0; 
        double r = 1.0;
        int i = 1;
        while (i <= n) {
            r = r * i;
            i = i + 1;
        }
        return r;
    }


    static int signo(int k) {
        if (k % 2 == 0) {
            return 1;
        } else {
            return -1;
        }
    }
    static void conversionHexDecimal(Scanner sc) {
    System.out.print("Ingrese un número en base 16 (Hexadecimal): ");
    String hex = sc.nextLine();
    int valido = 1;
    if (hex == null || hex.length() == 0) valido = 0;
    int i = 0;
    while (i < hex.length() && valido == 1) {
        char c = hex.charAt(i);
        if (!((c >= '0' && c <= '9') || (c >= 'A' && c <= 'F'))) valido = 0;
        i++;
    }
    if (valido == 0) {
        System.out.println("Entrada inválida. Use dígitos 0-9 y A-F.");
        return;
    }

    int decimal = 0, potencia = 1;
    int j = hex.length() - 1;
    while (j >= 0) {
        char c = hex.charAt(j);
        int valor = 0;
        if (c == '0') valor = 0; if (c == '1') valor = 1; if (c == '2') valor = 2;
        if (c == '3') valor = 3; if (c == '4') valor = 4; if (c == '5') valor = 5;
        if (c == '6') valor = 6; if (c == '7') valor = 7; if (c == '8') valor = 8;
        if (c == '9') valor = 9; if (c == 'A') valor = 10; if (c == 'B') valor = 11;
        if (c == 'C') valor = 12; if (c == 'D') valor = 13; if (c == 'E') valor = 14;
        if (c == 'F') valor = 15;

        decimal += valor * potencia;
        potencia *= 16;
        j--;
    }

    System.out.println("Número Hexadecimal: " + hex);
    System.out.println("Convertido a Decimal: " + decimal);
}
}

