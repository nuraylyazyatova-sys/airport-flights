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
                JButton mapButton = new JButton("Терминал схемасы");
        mapButton.addActionListener(e -> JOptionPane.showMessageDialog(null,
            new ImageIcon("resources/airport-terminal.png"), "Терминал схемасы", JOptionPane.PLAIN_MESSAGE));
        top.add(mapButton);

        JFrame frame = new JFrame("Әуежай: рейстер кестесі");
        frame.add(top, BorderLayout.NORTH);
                JTable table = new JTable(model);
        JButton boardButton = new JButton("Отырғызу");
        boardButton.addActionListener(e -> board(frame, table));
        frame.add(new JScrollPane(table), BorderLayout.CENTER);
        frame.add(boardButton, BorderLayout.SOUTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        
        StringBuilder news = new StringBuilder();
        for (Flight f : service.getAll()) {
            String message = new NotificationService().messageFor(f);
            if (!message.isEmpty()) {
                news.append(message).append(System.lineSeparator());
            }
        }
        JOptionPane.showMessageDialog(frame, news.toString(), "Хабарландыру", JOptionPane.INFORMATION_MESSAGE);
    }
        private static void board(JFrame frame, JTable table) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(frame, "Алдымен рейсті таңдаңыз");
            return;
        }
        Flight flight = service.search((String) table.getValueAt(row, 0)).get(0);

        JSpinner minutes = new JSpinner(new SpinnerNumberModel(60, 0, 600, 5));
        JCheckBox security = new JCheckBox("Қауіпсіздік тексеруінен өтті");
        Object[] fields = {"Ұшуға дейін қанша минут бұрын тіркелді:", minutes, security};
        int answer = JOptionPane.showConfirmDialog(frame, fields, "Отырғызу", JOptionPane.OK_CANCEL_OPTION);
        if (answer != JOptionPane.OK_OPTION) {
            return;
        }

        var checkInTime = flight.getDepartureTime().minusMinutes((Integer) minutes.getValue());
        boolean allowed = new BoardingService().canBoard(flight, checkInTime, security.isSelected());
        JOptionPane.showMessageDialog(frame, allowed ? "Отырғызуға рұқсат" : "Отырғызуға рұқсат жоқ");
    }
}