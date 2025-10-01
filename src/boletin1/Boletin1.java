package boletin1;

import java.util.Scanner;

public class Boletin1 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("Que ejercicio quieres comprobar");
        int numEjer = in.nextInt();

        switch (numEjer) {

            case 4:
                
                char letraA = 'a';
                char letraZ = 'z';

                System.out.println((int) letraA);
                System.out.println((int) letraZ);
                System.out.println("Hay estas letras en el abecedario: " + ((int) ++letraZ - (int) letraA));
                
                break;

            case 5:
                int a = 7;
                int b = 115;

                System.out.println("El valor de a es: " + a);
                System.out.println("El valor de b es: " + b);

                a = a + b;
                b = a - b;
                a = a - b;

                System.out.println("El valor de a es: " + a);
                System.out.println("El valor de b es: " + b);

                break;

            case 6:
                
                char e = 'e';
                
                System.out.println(e);
                
                e = 101;
                
                System.out.println(e);
                
                e = '\u0065';
                
                System.out.println(e);

                break;

            case 7:
               
                int i1 = 10;
                int i2 = 3;

                double d1 = 12.5;
                double d2 = 2.0;

                System.out.println(i1 / i2);
                System.out.println(i1 % i2);
                System.out.println(d1 / d2);
                System.out.println(d1 % d2);
                System.out.println(d1 / i2);
                System.out.println(d1 % i2);

//Si el número contiene un double en la operacion pasa a ser double porque es mas grande
                break;

            case 8:
                int q = 2;
                int n = 10;

                System.out.println(q);
                System.out.println(n);

                q = ++n * 3;

                System.out.println(q);

                n = 10;
                q = n++ * 3;

                System.out.println(q);
                //darian lo mismo si no se resetea el valor de n 

                break;

            case 9:
                //a) -6*7+2*3/4-8

                System.out.println("Primero hace las multiplicaciones y las divisiones quedando -42 + 1.5 -8 se tendria que hacer con double o float por los decimales");
                System.out.println("En el siguiente paso hara sumas y restas de derecha a izquierda y el resultado seria -48.5 si no hacemos un cast quedaria en 49 por aproximacion de decimales");
                System.out.println(-6 * 7 + 2 * 3 / 4 - 8);

                //b) ((3+2)%2-15)/2*5
                System.out.println("Primero va a quitar los parentesis quedando (6%2-15)/2*5 despues hara los mismo quedando -15/2*5 y por útimo las multiplicaciones y divisiones quedando -35");
                System.out.println(((3 + 2) % 2 - 15) / 2 * 5);

                //c) 3+6*14%3
                System.out.println("Primero hara la multiplicacion y despues el modulo del resultado que da 0+3 son 3");
                System.out.println(3 + 6 * 14 % 3);

                //d)8+7*3+4*6/2%4
                System.out.println("Primero hace multiplicaciones divisionexs y el modulo de izq a derecha quedando 8+21+0 luego hace la suma dad 29");
                System.out.println(8 + 7 * 3 + 4 * 6 / 2 % 4);

                break;

            case 10:

                double x = 1;
                double y = 4;
                double z = 10;
                final double pi = 3.1416;

                //a 2*x+0.5+y-1/5*z
                System.out.println("Primero cambiara las variables por sus respecivos valores quedando 2*1+0.5+4-1/5*10 luego hace las operaciones siguiendo el orden de prioridad");
                System.out.println(2 * x + 0.5 + y - 1 / 5 * z);

                //b 4/y+pi*x/z
                System.out.println("Primero cambia las variables por sus valores quedando 4 / 4 + pi * 1 / 10 luego hace las operaciones siguiendo");
                System.out.println(4 / y + pi * x / z);

                //c) y-2/z+4*y/2
                System.out.println("Primero cambia las variables por sus respectivos valores quedando 4-2/10+4/2 y luego opera siguiendo la prioridad de operaciones");
                System.out.println(y - 2 / z + 4 * y / 2);

                break;

            case 11:

                int ej11 = 50;
                ej11 = ej11 << 3;

                System.out.println("50 * 8 es= " + ej11);

                ej11 = (byte) ej11;

                System.out.println(ej11);

                break;

            case 12:

                int miInt = 9;
                double miDoble = miInt;

                System.out.println(miDoble);
                System.out.println(miInt);
                System.out.println("Funciona porque se vuelca el contenido de un entero a un doble");

                break;

            case 13:

                double mDoble = 9.78d;
                int mInt = (int) mDoble;   // No se puede volcar porque tiene decimales en un numero entero

                System.out.println(mDoble);
                System.out.println(mInt);

                break;

            case 14:

                int segTot = 186455;
                int minTot = segTot / 60;
                int hTot = minTot / 60;
                int dTot = hTot / 24;

                System.out.println(segTot);
                System.out.println(minTot);
                System.out.println(hTot);
                System.out.println(dTot);

                int segD = segTot % 60;

                System.out.println(segD); // de aqui sacas los seg

                int minD = minTot % 60;

                System.out.println(minD); // los min

                int horD = hTot % 24;

                System.out.println(horD); // las horas

                int diaD = dTot % 24;

                System.out.println(diaD); // los dias
                System.out.println("hay " + diaD + " Dias " + horD + " Horas " + minD + " minutos " + segD + "segundos");

                break;

            case 15:

                int cuatroCifras = 1234;
                int millares = cuatroCifras / 1000;
                int centenas = (cuatroCifras % 1000) / 100;
                int decenas = (cuatroCifras % 100) / 10;
                int unidades = cuatroCifras % 10;

                System.out.println(millares + "millares");
                System.out.println(centenas + "centenas");
                System.out.println(decenas + "decenas");
                System.out.println(unidades + "unidad");

                break;

            case 16:

                int contador = 8;
                contador = ++contador % 10;
                System.out.println(contador);

                break;

            case 17:

                int n17 = 10,
                 p17 = 4,
                 q17 = 2;

                double z17;

                System.out.println(z17 = n17 / p17); // opera con enteros entonces no da decimales
                System.out.println(z17 = (double) n17 / p17); //hace un cast entoces da decimales
                System.out.println(z17 = (double) (n17 / p17)); //hace primero la operacion entoces no coje el cast
                System.out.println(z17 += n17); // a z se le suma n
                System.out.println(q17 *= z17); // a q se le multiplica z
                System.out.println(z17 += 2); //a z se le suma 2

                break;

            case 18:

                int a18 = 4;
                int b18 = 5;
                int c18 = 6;
                int d18 = 7;

                System.out.println(a18 + b18 + c18 + d18);
                System.out.println(a18 * 100);
                System.out.println((double) b18 / 3);
                System.out.println(c18 / d18);
                System.out.println(a18 % d18);

                break;

            case 19:

                double a19 = 4;
                double b19 = 5;
                double c19 = 6;
                double d19 = 7;

                System.out.println(a19 + b19 + c19 + d19);
                System.out.println(a19 * 100);
                System.out.println((double) b19 / 3);
                System.out.println(c19 / d19);
                System.out.println(a19 % d19);

                break;

            case 20:

                int nota1 = 5;
                int nota2 = 9;
                int nota3 = 7;
                int media = (nota1 + nota2 + nota3) / 3;
                System.out.println(media);

                break;

            case 21:

                double nota4 = 5;
                double nota5 = 5.6;
                double nota6 = 4.9;
                double media21 = (nota4 + nota5 + nota6) / 3;
                System.out.println(media21);

                break;

            case 22:
                double ladoCua = 0.5;
                System.out.println("Area = " + ladoCua * 2);
                System.out.println("Perimetro = " + ladoCua * 4);

                break;

            case 23:

                double ingreso = 5000;
                int interes = 6;
                System.out.println("Dentro de un año tendras = " + (ingreso + (ingreso % interes)));

                break;

            case 24:

                double longTablero = 25;
                double longCasilla = 2;

                double numCasillas = longTablero / longCasilla;
                System.out.println("Esto es lo que mide el tablero " + numCasillas);

                break;

            case 25:

                double m25 = 2;
                double n25 = 10;
                double p25 = 8;
                double q25 = 6;
                double x25 = 11;
                double y25 = 18;
                double a25 = 5;
                double b25 = 3;

                System.out.println(m25 / n25 * (p25 + q25));
                System.out.println(m25 / n25 + 1);
                System.out.println((m25 + 1) / n25);
                System.out.println(((x25 + y25) + (x25 + y25)) * (a25 - b25));

                break;

            case 26:
                double pie = 5;
                double yarda = pie / 3;
                double pulgadas = pie * 12;
                double cm = pulgadas * 2.54;
                double metros = cm / 100;

                System.out.println("En yarda " + yarda);
                System.out.println("En pulgadas " + pulgadas);
                System.out.println("En centimetros " + cm);
                System.out.println("En metros " + metros);

                break;

            case 27:

                final double pi27 = 3.1415;
                double x27 = pi27 / 180;
                double radianes = 60;

                System.out.println(x27 * radianes);

                break;

            case 28:

                int a28 = 2;
                int b28 = 10;
                int c28 = 2;
                int resultado28 = b28 - b28 - b28 + (b28 * b28 - 4 * a28 * c28) / (2 * a28) + b28 / a28;
                System.out.println(resultado28);

                break;

            case 29:

                double masa1 = 100;
                double masa2 = 250;
                double distancia = 350;
                final double g29 = 6.673 * Math.pow(10, -11);
                double f29 = g29 * ((masa1 * masa2) / (distancia * distancia));
                System.out.println(f29);

                break;

            case 30:

                double masa30 = 10;
                double c30 = 2.9977925 * Math.pow(10, 10);
                double e30 = masa30 * Math.pow(c30, 2);
                System.out.println(e30);

                break;

            case 31:

                int inversion31 = 10000;
                int inversion1ano = ((inversion31 * 10) / 100) + inversion31;
                int inversion2ano = inversion1ano - 500;
                int inversion3ano = ((inversion2ano * 12) / 100) + inversion2ano;

                System.out.println("Lo que tiene el 1 año = " + inversion1ano);
                System.out.println("Lo que tiene el 2 año = " + inversion2ano);
                System.out.println("Lo que tiene el 3 año = " + inversion3ano);

                break;

            case 32:

                int x32 = 86;
                int y32 = 33;

                int gc = ((x32 - 32) / 9) * 5;
                int fh = y32 * (9 / 5) + 32;
                System.out.println(gc);
                System.out.println(fh);

                break;

            case 33:

                double parcial1 = 5;
                double parcial2 = 4;
                double parcial3 = 6;
                double exFinal = 6.5;
                double trabajoFinal = 8.2;
                double notaFinal = ((((parcial1 + parcial2 + parcial3) / 3) * 1.55) + (exFinal * 1.30) + (trabajoFinal * 1.15)) / 3;

                System.out.println(notaFinal);

                break;

            case 34:

                int hombres = 22;
                int mujeres = 3;
                int persones = hombres + mujeres;

                double porMujeres = (mujeres * 100) / persones;
                double porHombres = (hombres * 100) / persones;

                System.out.println(porMujeres);
                System.out.println(porHombres);

                break;

            case 35:

                int a35 = 2;
                int x35 = 3;
                int b35 = 4;
                double resolucion35 = a35 * x35 - b35;

                System.out.println(resolucion35);

                break;

            case 36:

                int hora36 = 14;
                int minutos36 = 30;
                final int medianoche = 24;
                final int min36 = 60;
                int horasRestantes = medianoche - hora36;
                int minRestantes = min36 - minutos36;
                int segRestantes = (horasRestantes * 3600) + (minRestantes * 60);

                System.out.println("Faltan " + segRestantes + "segundos");

                break;

            case 37:

                int presuHospital = 2000000;

                System.out.println("El presupuesto de Ginecologia es de " + presuHospital * 0.40);
                System.out.println("El presupuesto de Pediatría es de " + presuHospital * 0.30);
                System.out.println("El presupuesto de Traumatologia es de " + presuHospital * 0.30);

                break;

            case 38:
                int precioObjeto = 26484;

                System.out.println("Deberia venderlo a " + precioObjeto * 1.30);

                break;

            case 39:

                double sueldoFijo = 1850;
                double imporVentas = 500;
                double comision = imporVentas * 0.05;
                double kmRecorridos = 33;
                double pagoKm = kmRecorridos * 0.19;
                double diaDesplazado = 15;
                double dietas39 = diaDesplazado * 30;
                double sueldoLiquido = sueldoFijo + comision + pagoKm + dietas39;
                double retencion = sueldoLiquido * 0.19;
                double sueldoRetenciones = sueldoLiquido - retencion;

                System.out.println(sueldoRetenciones - 150);

                break;
                
            
                
              
                
                

        }
    }

}
