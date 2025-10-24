import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class weryfikacja extends JFrame {

    private JTextField poleWieku;
    private JCheckBox checkBox;
    private JButton submit;

    public weryfikacja(){

        setTitle("Formularz");
        setSize(300,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Podaj wiek: "));
        poleWieku = new JTextField(10);
        checkBox = new JCheckBox("Akceptuje regulamin");
        submit = new JButton("Zatwierdź");


        add(poleWieku);
        add(checkBox);
        add(submit);


        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    int wiek = Integer.parseInt(poleWieku.getText());

                    if(wiek >= 18 && checkBox.isSelected()){
                        JOptionPane.showMessageDialog(null, "Rejestracja zakończona sukcesem");

                    } else {
                        JOptionPane.showMessageDialog(null, "masz poniżej 18 lat");
                    }
                }  catch (NumberFormatException ex){
                    JOptionPane.showMessageDialog(null, JOptionPane.ERROR_MESSAGE);
                }
            }
        });


        setVisible(true);


        }


    public static void main(String[] args){
        new weryfikacja();
    }

    }




