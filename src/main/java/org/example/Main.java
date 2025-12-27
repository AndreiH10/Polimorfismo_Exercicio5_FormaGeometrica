package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        List<Forma> formas = new ArrayList<>();
        double total = 0;

        for(int i=0; i<10; i++){
            formas.add(new Quadrado(i));
            formas.add(new Circulo(i));
        }

        for(Forma f: formas){
            System.out.println(f.calcularArea());
            total += f.calcularArea();
        }

        System.out.println("Total: "+ total);
    }
}
