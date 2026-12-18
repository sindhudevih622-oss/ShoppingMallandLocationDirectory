package mallscape;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class MallGUI extends JFrame {
	private static final long serialVersionUID = 1L;
    // Existing MALLSCAPE colour palette — preserved.
    private static final Color BACKGROUND =
            new Color(234, 226, 248);
    private static final Color PALE_PINK =
            new Color(247, 231, 241);
    private static final Color LAVENDER =
            new Color(234, 226, 248);
    private static final Color SOFT_LILAC =
            new Color(216, 188, 235);
    private static final Color MAUVE =
            new Color(112, 69, 140);
    private static final Color PLUM =
            new Color(52, 34, 63);
    private static final Color WHITE = Color.WHITE;

    private Directory directory;

    private JTextField searchField;
    private JComboBox<String> categoryFilter;
    private JComboBox<String> mallFilter;
    private JComboBox<String> sortFilter;

    private DefaultTableModel storeTableModel;
    private JTable storeTable;

    private JComboBox<String> guideMallSelector;
    private JTextArea guideText;

    public MallGUI() {
        applyTheme();

        directory = new Directory();

        setTitle("MALLSCAPE - Shopping Mall Directory");
        setSize(1050, 680);
        setMinimumSize(new Dimension(850, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 14));
        tabs.setBackground(BACKGROUND);
        tabs.setForeground(PLUM);

        tabs.addTab("Home", createHomePanel());
        tabs.addTab("Explore Stores", createExplorePanel());
        tabs.addTab("Mall Guide", createMallGuidePanel());

        add(tabs, BorderLayout.CENTER);
    }

    private void applyTheme() {
        getContentPane().setBackground(BACKGROUND);
        getContentPane().setLayout(new BorderLayout());
    }

    private JLabel createHeading(String text) {
        JLabel heading = new JLabel(text);
        heading.setFont(new Font("SansSerif", Font.BOLD, 25));
        heading.setForeground(PLUM);
        heading.setAlignmentX(CENTER_ALIGNMENT);
        return heading;
    }

    private JPanel createCard(String heading, String value,
                              String description) {
        JPanel card = new JPanel(new GridLayout(3, 1, 4, 4));
        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(SOFT_LILAC, 2),
                BorderFactory.createEmptyBorder(15, 12, 15, 12)
        ));

        JLabel title = new JLabel(heading, SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 15));
        title.setForeground(MAUVE);

        JLabel number = new JLabel(value, SwingConstants.CENTER);
        number.setFont(new Font("SansSerif", Font.BOLD, 27));
        number.setForeground(PLUM);

        JLabel detail = new JLabel(description, SwingConstants.CENTER);
        detail.setFont(new Font("SansSerif", Font.PLAIN, 12));
        detail.setForeground(PLUM);

        card.add(title);
        card.add(number);
        card.add(detail);

        return card;
    }

    private JPanel createHomePanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 20));
        panel.setBackground(BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JPanel welcome = new JPanel(new GridLayout(3, 1, 5, 5));
        welcome.setBackground(BACKGROUND);

        JLabel title = createHeading("Welcome to MALLSCAPE");
        JLabel subtitle = new JLabel(
                "Your guide to shopping, stores and mall locations.",
                SwingConstants.CENTER
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 16));
        subtitle.setForeground(PLUM);

        JLabel instructions = new JLabel(
                "Find a store, check its category, floor and shop number.",
                SwingConstants.CENTER
        );
        instructions.setForeground(MAUVE);
        instructions.setFont(new Font("SansSerif", Font.PLAIN, 14));

        welcome.add(title);
        welcome.add(subtitle);
        welcome.add(instructions);

        JPanel cards = new JPanel(new GridLayout(1, 2, 18, 18));
        cards.setBackground(BACKGROUND);
        cards.add(createCard(
                "Shopping Malls",
                String.valueOf(directory.getMallCount()),
                "Available in this sample directory"
        ));
        cards.add(createCard(
                "Listed Stores",
                String.valueOf(directory.getStoreCount()),
                "Sample store entries"
        ));

        JPanel bottom = new JPanel(new GridLayout(2, 1, 5, 5));
        bottom.setBackground(PALE_PINK);
        bottom.setBorder(BorderFactory.createEmptyBorder(15, 12, 15, 12));

        JLabel note = new JLabel(
                "Explore stores by name, category or mall.",
                SwingConstants.CENTER
        );
        note.setFont(new Font("SansSerif", Font.BOLD, 15));
        note.setForeground(PLUM);

        JLabel disclaimer = new JLabel(
                "Store names and locations are illustrative sample data.",
                SwingConstants.CENTER
        );
        disclaimer.setForeground(PLUM);

        bottom.add(note);
        bottom.add(disclaimer);

        panel.add(welcome, BorderLayout.NORTH);
        panel.add(cards, BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createExplorePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 12));
        panel.setBackground(BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JLabel heading = createHeading("Explore Stores");

        searchField = new JTextField(15);
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 13));

        categoryFilter = new JComboBox<>(getCategories());
        mallFilter = new JComboBox<>(getMallNames());

        sortFilter = new JComboBox<>(new String[] {
                "Name A-Z",
                "Floor Low-High",
                "Category A-Z"
        });

        JButton searchButton = createButton("Search");
        JButton resetButton = createButton("Reset");

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        controls.setBackground(BACKGROUND);

        controls.add(new JLabel("Search:"));
        controls.add(searchField);
        controls.add(new JLabel("Category:"));
        controls.add(categoryFilter);
        controls.add(new JLabel("Mall:"));
        controls.add(mallFilter);
        controls.add(new JLabel("Sort:"));
        controls.add(sortFilter);
        controls.add(searchButton);
        controls.add(resetButton);

        String[] columns = {
                "Store Name", "Category", "Mall",
                "Floor", "Shop Number"
        };

        storeTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        storeTable = new JTable(storeTableModel);
        styleTable(storeTable);

        JScrollPane scrollPane = new JScrollPane(storeTable);
        scrollPane.getViewport().setBackground(WHITE);
        scrollPane.setBorder(BorderFactory.createLineBorder(SOFT_LILAC, 2));

        JLabel footer = new JLabel(
                "Select a store to view its floor and shop number.",
                SwingConstants.CENTER
        );
        footer.setForeground(PLUM);
        footer.setBorder(BorderFactory.createEmptyBorder(8, 4, 4, 4));

        JPanel top = new JPanel(new BorderLayout(5, 10));
        top.setBackground(BACKGROUND);
        top.add(heading, BorderLayout.NORTH);
        top.add(controls, BorderLayout.CENTER);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(footer, BorderLayout.SOUTH);

        searchButton.addActionListener(e -> refreshStoreTable());
        searchField.addActionListener(e -> refreshStoreTable());
        categoryFilter.addActionListener(e -> refreshStoreTable());
        mallFilter.addActionListener(e -> refreshStoreTable());
        sortFilter.addActionListener(e -> refreshStoreTable());

        resetButton.addActionListener(e -> {
            searchField.setText("");
            categoryFilter.setSelectedItem("All Categories");
            mallFilter.setSelectedItem("All Malls");
            sortFilter.setSelectedItem("Name A-Z");
            refreshStoreTable();
        });

        refreshStoreTable();

        return panel;
    }

    private String[] getCategories() {
        TreeSet<String> categories = new TreeSet<>();

        for (Store store : directory.getStores()) {
            categories.add(store.getCategory());
        }

        List<String> options = new ArrayList<>();
        options.add("All Categories");
        options.addAll(categories);

        return options.toArray(new String[0]);
    }

    private String[] getMallNames() {
        List<String> names = new ArrayList<>();
        names.add("All Malls");

        for (Mall mall : directory.getMalls()) {
            names.add(mall.getName());
        }

        return names.toArray(new String[0]);
    }

    private void refreshStoreTable() {
        if (storeTableModel == null) {
            return;
        }

        String query = searchField.getText().trim().toLowerCase();
        String category = (String) categoryFilter.getSelectedItem();
        String mall = (String) mallFilter.getSelectedItem();
        String sort = (String) sortFilter.getSelectedItem();

        List<Store> results = new ArrayList<>();

        for (Store store : directory.getStores()) {
            boolean matchesSearch =
                    store.getName().toLowerCase().contains(query)
                    || store.getCategory().toLowerCase().contains(query)
                    || store.getMallName().toLowerCase().contains(query)
                    || store.getShopNumber().toLowerCase().contains(query)
                    || String.valueOf(store.getFloor()).equals(query);

            boolean matchesCategory =
                    "All Categories".equals(category)
                    || store.getCategory().equals(category);

            boolean matchesMall =
                    "All Malls".equals(mall)
                    || store.getMallName().equals(mall);

            if (matchesSearch && matchesCategory && matchesMall) {
                results.add(store);
            }
        }

        if ("Floor Low-High".equals(sort)) {
            results.sort(Comparator.comparingInt(Store::getFloor)
                    .thenComparing(Store::getName));
        } else if ("Category A-Z".equals(sort)) {
            results.sort(Comparator.comparing(Store::getCategory)
                    .thenComparing(Store::getName));
        } else {
            results.sort(Comparator.comparing(Store::getName));
        }

        storeTableModel.setRowCount(0);

        for (Store store : results) {
            storeTableModel.addRow(new Object[] {
                    store.getName(),
                    store.getCategory(),
                    store.getMallName(),
                    store.getFloor(),
                    store.getShopNumber()
            });
        }
    }

    private JPanel createMallGuidePanel() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBackground(BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = createHeading("Mall Guide");

        guideMallSelector = new JComboBox<>(getMallNamesForGuide());
        guideMallSelector.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel selectorPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        selectorPanel.setBackground(BACKGROUND);
        selectorPanel.add(new JLabel("Choose a mall:"));
        selectorPanel.add(guideMallSelector);

        JPanel top = new JPanel(new BorderLayout(5, 10));
        top.setBackground(BACKGROUND);
        top.add(heading, BorderLayout.NORTH);
        top.add(selectorPanel, BorderLayout.CENTER);

        guideText = new JTextArea();
        guideText.setEditable(false);
        guideText.setFont(new Font("SansSerif", Font.PLAIN, 14));
        guideText.setForeground(PLUM);
        guideText.setBackground(WHITE);
        guideText.setMargin(new java.awt.Insets(15, 15, 15, 15));
        guideText.setLineWrap(true);
        guideText.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(guideText);
        scrollPane.setBorder(BorderFactory.createLineBorder(SOFT_LILAC, 2));
        scrollPane.getViewport().setBackground(WHITE);

        JLabel note = new JLabel(
                "Locations show floor and shop number only.",
                SwingConstants.CENTER
        );
        note.setForeground(MAUVE);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(note, BorderLayout.SOUTH);

        guideMallSelector.addActionListener(e -> updateMallGuide());
        updateMallGuide();

        return panel;
    }

    private String[] getMallNamesForGuide() {
        List<String> names = new ArrayList<>();

        for (Mall mall : directory.getMalls()) {
            names.add(mall.getName());
        }

        return names.toArray(new String[0]);
    }

    private void updateMallGuide() {
        if (guideText == null || guideMallSelector == null) {
            return;
        }

        String selectedMall = (String) guideMallSelector.getSelectedItem();

        if (selectedMall == null) {
            return;
        }

        StringBuilder text = new StringBuilder();

        for (Mall mall : directory.getMalls()) {
            if (mall.getName().equals(selectedMall)) {
                text.append(mall.getName()).append("\n");
                text.append("City: ").append(mall.getCity()).append("\n\n");
                text.append(mall.getDescription()).append("\n\n");
                text.append("STORES IN THIS MALL\n");
                text.append("===================\n\n");
                break;
            }
        }

        for (Store store : directory.getStoresForMall(selectedMall)) {
            text.append(store.getName()).append("\n");
            text.append("Category: ").append(store.getCategory()).append("\n");
            text.append("Location: ").append(store.getLocation()).append("\n\n");
        }

        guideText.setText(text.toString());
        guideText.setCaretPosition(0);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(WHITE);
        button.setBackground(MAUVE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(7, 12, 7, 12));
        return button;
    }

    private void styleTable(JTable table) {
        table.setBackground(WHITE);
        table.setForeground(PLUM);
        table.setGridColor(SOFT_LILAC);
        table.setSelectionBackground(LAVENDER);
        table.setSelectionForeground(PLUM);
        table.setRowHeight(30);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setBackground(LAVENDER);
        header.setForeground(PLUM);
        header.setFont(new Font("SansSerif", Font.BOLD, 13));
        header.setPreferredSize(new Dimension(100, 32));
    }
}