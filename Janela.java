import java.awt.BorderLayout;
import javax.swing.*;

public class Janela extends JFrame {
    public Janela () {
        setTitle("Consultador de Cep");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //add campo de buscar cep, botão de buscar e painel
        JTextField campoCep = new JTextField(15);
        JButton botaoBuscar = new JButton("Buscar");
        JPanel painelTopo = new JPanel();
        //add campo de buscar e botão no painel
        painelTopo.add(campoCep);
        painelTopo.add(botaoBuscar);
        add(painelTopo, BorderLayout.NORTH);
        setVisible(true);
    }
}
