package com.grupobyw.compilador;

/**
 *
 * @author Bruno, Yuri e William
 */
public class Compilador {

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new CompiladorApp().setVisible(true);
        });
    }
}
