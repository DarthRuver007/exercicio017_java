package com.mycompany.exercicio017_java;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        String prof = JOptionPane.showInputDialog("""
                                    Escolha uma opção para completar a frase abaixo:
                                    
                                        A profissão de Tibúrcio é:
                                        
                                        1 - Engenheiro
                                        2 - Médico
                                        3 - Designer
                                        4 - Programador
                                        5 - Advogado
                                                  
                                    """);
        char profCHAR = prof.charAt(0);
        switch (profCHAR) {
            case '1':
                JOptionPane.showMessageDialog(null, "A profissão de Tibúrcio é engenheiro.");
                break;
            case '2':
                JOptionPane.showMessageDialog(null, "A profissão de Tibúrcio é médico.");
                break;
            case '3':
                JOptionPane.showMessageDialog(null, "A profissão de Tibúrcio é designer.");
                break;
            case '4':
                JOptionPane.showMessageDialog(null, "A profissão de Tibúrcio é programador.");
                break;
            case '5':
                JOptionPane.showMessageDialog(null, "A profissão de Tibúrcio é advogado.");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Tibúrcio é desempregado");
                break;
        }

    }
}
