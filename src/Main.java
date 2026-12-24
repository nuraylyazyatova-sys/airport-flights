import java.awt.BorderLayout;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

public class Main {
    private static final FlightService service = new FlightService();
    private static final DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::createWindow);
    }

    private static void createWindow() {
        String[] columns = {"Рейс", "Бағыт", "Ұшу уақыты", "Мәртебе", "Терминал", "Кешігу (мин)"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTextField searchField = new JTextField(20);
        JCheckBox delayedOnly = new JCheckBox("Тек кешіккен рейстер");

        Runnable refresh = () -> {
            List<Flight> delayed = service.findDelayed();
            model.setRowCount(0);
            for (Flight f : service.search(searchField.getText())) {
                if (delayedOnly.isSelected() && !delayed.contains(f)) {
                    continue;
                }
                model.addRow(new Object[]{
                    f.getNumber(),
                    f.getDestination(),
                    f.getDepartureTime().format(format),
                    f.getStatus(),
                    f.getTerminal(),
                    f.getDelayMinutes()
                });
            }
        };

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { refresh.run(); }
            public void removeUpdate(DocumentEvent e) { refresh.run(); }
            public void changedUpdate(DocumentEvent e) { refresh.run(); }
        });
        delayedOnly.addActionListener(e -> refresh.run());
        refresh.run();

        JPanel top = new JPanel();
        top.add(new JLabel("Іздеу:"));
        top.add(searchField);
        top.add(delayedOnly);

        JFrame frame = new JFrame("Әуежай: рейстер кестесі");
        frame.add(top, BorderLayout.NORTH);
        frame.add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}