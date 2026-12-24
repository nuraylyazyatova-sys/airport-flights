import java.awt.BorderLayout;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::createWindow);
    }

    private static void createWindow() {
        FlightService service = new FlightService();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        String[] columns = {"Рейс", "Бағыт", "Ұшу уақыты", "Мәртебе", "Терминал"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (Flight f : service.getAll()) {
            model.addRow(new Object[]{
                f.getNumber(),
                f.getDestination(),
                f.getDepartureTime().format(format),
                f.getStatus(),
                f.getTerminal()
            });
        }

        JFrame frame = new JFrame("Әуежай: рейстер кестесі");
        frame.add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}