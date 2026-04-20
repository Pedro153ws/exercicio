package javaapplication8;

import javax.swing.JOptionPane;

public class exercicio_vetores0 {
    public static void main(String[] args) {

        String[] nomes = new String[100]; // vetor para armazenar os nomes
        double[] notas = new double[100]; // vetor para armazenar as notas

        int n; // quantidade de alunos
        double soma = 0; // para calcular a média

        // Entrada da quantidade de alunos
        n = Integer.parseInt(JOptionPane.showInputDialog("Informe a quantidade de alunos (máx 100):"));

        // Validação simples
        if (n > 100) {
            JOptionPane.showMessageDialog(null, "Número máximo de alunos é 100!");
            return;
        }

        // Entrada dos dados
        for (int i = 0; i < n; i++) {
            nomes[i] = JOptionPane.showInputDialog("Digite o nome do aluno " + (i + 1) + ":");
            notas[i] = Double.parseDouble(JOptionPane.showInputDialog("Digite a nota final de " + nomes[i] + ":"));

            soma += notas[i]; // soma das notas
        }

        // Monta a lista para exibição
        String resultado = "Lista de alunos:\n\n";

        for (int i = 0; i < n; i++) {
            resultado += "Aluno: " + nomes[i] + " | Nota: " + notas[i] + "\n";
        }

        // Cálculo da média
        double media = soma / n;

        resultado += "\nMédia da turma: " + media;

        // Exibição final
        JOptionPane.showMessageDialog(null, resultado);
    }
}
