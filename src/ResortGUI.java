package src;
import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.time.LocalDate;

public class ResortGUI extends JFrame implements ActionListener {

    private JTabbedPane tabbedPane;
    //Data arraylists to hold instances
    private ArrayList<Accommodation> accommodations;
    private ArrayList<Customer> customers;
    private ArrayList<TravelPackage> travelPackages;
    //Important components for the Accommodations Tab
    private JTextArea accommodationDisplayArea;
    private JButton displayAllAccommodationsBtn, displayAvailableAccommodationsBtn;
    //Important components for the Customers Tab
    private JTextArea customerDisplayArea;
    private JButton addCustomerBtn, listCustomersBtn, deleteCustomerBtn;
    private JButton saveCustomersBtn, loadCustomersBtn;
    private JTextField customerNameField;
    //Important components for the Travel Packages Tab
    private JTextArea packageDisplayArea;
    private JButton createPackageBtn, listPackagesBtn, addLiftPassBtn, addLessonFeesBtn, deletePackageBtn;
    private JButton savePackagesBtn, loadPackagesBtn;
    //Quit Button
    private JButton quitBtn;
    //Combo Box for the Skiing Level
    private JComboBox<String> skiingLevelComboBox; 
    private static final String FILE_NAME1 = "travel_packages.dat"; //File used to save the packages
    private static final String FILE_NAME2 = "customer.dat"; //File used to save the customers


    public ResortGUI() {
        //Setting for the programs window
        setTitle("Resort Management System");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //To initialize the three lists
        accommodations = new ArrayList<>();
        customers = new ArrayList<>();
        travelPackages = new ArrayList<>();
        
        populateLists();
        tabbedPane = new JTabbedPane();        
        //Create tabs
        createAccommodationsTab();
        createCustomersTab();
        createTravelPackageTab();
        //Add Quit button
        quitBtn = new JButton("Quit");
        quitBtn.addActionListener(this);

        //Layout setup for the program
        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());
        contentPane.add(tabbedPane, BorderLayout.CENTER);
        contentPane.add(quitBtn, BorderLayout.SOUTH);       
        setVisible(true);
    }
    //Method to pre-populate the system with default accommodations and customers
    private void populateLists() {
        //Array of default accommodations
        Accommodation[] arrOfAccommodations = {
            new Accommodation(101, "Apartment", 50),
            new Accommodation(102, "Apartment", 50), 
            new Accommodation(103, "Apartment", 50), 
            new Accommodation(104, "Apartment", 70), 
            new Accommodation(105, "Apartment", 70),
            new Accommodation(106, "Hotel", 100), 
            new Accommodation(107, "Hotel", 100), 
            new Accommodation(108, "Hotel", 125),
            new Accommodation(109, "Lodge", 175), 
            new Accommodation(110, "Lodge", 200)
        };
        //Array of default customers
        Customer[] arrOfCustomers = {
            new Customer("Natasha", "Beginner"), 
            new Customer("Jeff", "Expert"), 
            new Customer("Sam", "Intermediate")
        };
        //Loop used to add each element into the accommodations list
        for (Accommodation accommodation : arrOfAccommodations) {
            accommodations.add(accommodation);
        }
        for (Customer customer : arrOfCustomers) {
            customers.add(customer);
        }
    }
    //Save customers to the ctustomer.dat file
    public void saveCustomersToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME2))) {
            oos.writeObject(customers);
            System.out.println("Customers have been saved to " + FILE_NAME2);
        } catch (IOException e) {
            System.out.println("Error saving customers: " + e.getMessage());
        }
    }
    //Read customers from file
    @SuppressWarnings("unchecked")
    public void readCustomersFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME2))) {
            customers = (ArrayList<Customer>) ois.readObject();
            System.out.println("Customers have been read from " + FILE_NAME2);
            listCustomers(); //Display customers after reading
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + FILE_NAME2);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading customers: " + e.getMessage()); 
        }
    }
    //Method to create the Accommodations Tab
    private void createAccommodationsTab() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        //Create the text area and buttons
        accommodationDisplayArea = new JTextArea();
        Font textAreaFont = new Font("Segoe UI", Font.PLAIN, 15); //Font for the JTextArea
        accommodationDisplayArea.setFont(textAreaFont);
        accommodationDisplayArea.setEditable(false); //Prevent user from editing the output
        displayAllAccommodationsBtn = new JButton("Display All Accommodations");
        displayAvailableAccommodationsBtn = new JButton("Display Available Accommodations");
        //Displays the data when button is clicked
        displayAllAccommodationsBtn.addActionListener(this);
        displayAvailableAccommodationsBtn.addActionListener(this);

        panel.add(new JScrollPane(accommodationDisplayArea), BorderLayout.CENTER);
        //Adding panels to the main panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(displayAllAccommodationsBtn);
        buttonPanel.add(displayAvailableAccommodationsBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        //Tab title
        tabbedPane.add("Accommodations", panel);
    }
    //Method to create the Customers Tab
    private void createCustomersTab() {
        JPanel customersPanel = new JPanel();
        customersPanel.setLayout(new BorderLayout());   
        //Input panel for adding customers
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new FlowLayout());    
        customerNameField = new JTextField(15);
        skiingLevelComboBox = new JComboBox<>(new String[]{"Beginner", "Intermediate", "Expert"});
        //Buttons for the Customers Tab
        addCustomerBtn = new JButton("Add Customer");
        addCustomerBtn.addActionListener(this);        
        listCustomersBtn = new JButton("List Customers");
        listCustomersBtn.addActionListener(this);        
        deleteCustomerBtn = new JButton("Delete Customer");
        deleteCustomerBtn.addActionListener(this);
        //Additional buttons to save and load customers
        saveCustomersBtn = new JButton("Save Customers to File");
        loadCustomersBtn = new JButton("Load Customers from File");
        saveCustomersBtn.addActionListener(this);
        loadCustomersBtn.addActionListener(this);       
        //Add components to input panel
        inputPanel.add(new JLabel("Customer Name:"));
        inputPanel.add(customerNameField);
        inputPanel.add(new JLabel("Skiing Level:"));
        inputPanel.add(skiingLevelComboBox);
        inputPanel.add(addCustomerBtn);
        //Create a panel for the action buttons
        JPanel actionPanel = new JPanel();
        actionPanel.add(listCustomersBtn);
        actionPanel.add(deleteCustomerBtn);
        actionPanel.add(saveCustomersBtn);
        actionPanel.add(loadCustomersBtn);        
        //Create display area where text will go
        customerDisplayArea = new JTextArea(10, 30);
        Font textAreaFont = new Font("Segoe UI", Font.PLAIN, 15); //Font for the JTextArea
        customerDisplayArea.setFont(textAreaFont);
        customerDisplayArea.setEditable(false); //Prevent user from editing the output
        //Add input panel and display area to customers panel
        customersPanel.add(inputPanel, BorderLayout.NORTH);
        customersPanel.add(actionPanel, BorderLayout.SOUTH);
        customersPanel.add(new JScrollPane(customerDisplayArea), BorderLayout.CENTER);  
        //Tab title      
        tabbedPane.addTab("Customers", customersPanel);
    }
    //Method to create the Travel Package Tab
    private void createTravelPackageTab() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        //Create the text area and buttons
        packageDisplayArea = new JTextArea();
        Font textAreaFont = new Font("Segoe UI", Font.PLAIN, 15); //Font for the JTextArea
        packageDisplayArea.setFont(textAreaFont);
        packageDisplayArea.setEditable(false); //Prevent user from editing the output
        //Buttons for the Travel Package Tab
        createPackageBtn = new JButton("Create Package");
        listPackagesBtn = new JButton("List Packages");
        addLiftPassBtn = new JButton("Add Lift Pass to Package");
        addLessonFeesBtn = new JButton("Add Lesson Fees to Package");
        deletePackageBtn = new JButton("Delete Package");
        savePackagesBtn = new JButton("Save Packages to File");
        loadPackagesBtn = new JButton("Load Packages from File");
        //Action Listeners for the buttons
        createPackageBtn.addActionListener(this);
        listPackagesBtn.addActionListener(this);
        addLiftPassBtn.addActionListener(this);
        addLessonFeesBtn.addActionListener(this);
        deletePackageBtn.addActionListener(this);
        savePackagesBtn.addActionListener(this);
        loadPackagesBtn.addActionListener(this);
    
        panel.add(new JScrollPane(packageDisplayArea), BorderLayout.CENTER);    
        //Panel for the top buttons
        JPanel topButtonPanel = new JPanel();
        topButtonPanel.add(createPackageBtn);
        topButtonPanel.add(listPackagesBtn);
        topButtonPanel.add(addLiftPassBtn);
        topButtonPanel.add(addLessonFeesBtn);    
        //Panel for the bottom buttons
        JPanel bottomButtonPanel = new JPanel();
        bottomButtonPanel.add(deletePackageBtn);
        bottomButtonPanel.add(savePackagesBtn);
        bottomButtonPanel.add(loadPackagesBtn);    
        //Adding both panels to the main panel
        JPanel buttonPanel = new JPanel(new BorderLayout());
        buttonPanel.add(topButtonPanel, BorderLayout.NORTH);
        buttonPanel.add(bottomButtonPanel, BorderLayout.SOUTH);   
        panel.add(buttonPanel, BorderLayout.SOUTH);
        //Tab title
        tabbedPane.add("Travel Packages", panel);
    }
    //Program actions for the Action Listeners in the other methods
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == displayAllAccommodationsBtn) {
            displayAllAccommodations();
        } else if (e.getSource() == displayAvailableAccommodationsBtn) {
            displayAvailableAccommodations();
        } else if (e.getSource() == addCustomerBtn) {
            addCustomer();
        } else if (e.getSource() == listCustomersBtn) {
            listCustomers();
        } else if (e.getSource() == deleteCustomerBtn) {
            deleteCustomer();
        } else if (e.getSource() == createPackageBtn) {
            createPackage();
        } else if (e.getSource() == listPackagesBtn) {
            listPackages();
        } else if (e.getSource() == addLiftPassBtn) {
            addLiftPassToPackage();
        } else if (e.getSource() == addLessonFeesBtn) {
            addLessonFeesToPackage();
        } else if (e.getSource() == deletePackageBtn) {
            deletePackage();
        } else if (e.getSource() == savePackagesBtn) {
            savePackages();
        } else if (e.getSource() == loadPackagesBtn) {
            loadPackages();
        } else if (e.getSource() == saveCustomersBtn) {
            saveCustomers();
        } else if (e.getSource() == loadCustomersBtn) {
            loadCustomers();
        } else if (e.getSource() == quitBtn) {
            quit();
        }
    }
    //Method to display all accommodations (including the unavailable ones)
    private void displayAllAccommodations() {
        StringBuilder displayText = new StringBuilder();       
        for (Accommodation accommodation : accommodations) {
            displayText.append(accommodation.toString()).append("\n\n");
        }
        accommodationDisplayArea.setText(displayText.toString());
    }
    //Method to display available accommodations (only available)
    private void displayAvailableAccommodations() {
        StringBuilder displayText = new StringBuilder();
        for (Accommodation accommodation : accommodations) {
            //Checks accommodation availability
            if (accommodation.isAvailable()) {
                displayText.append(accommodation.toString()).append("\n\n");
            }
        }
        //If no accommodations are found
        if (displayText.length() == 0) {
            displayText.append("No available accommodations.");
        }
        accommodationDisplayArea.setText(displayText.toString());
    }
    //Method to add customers to the program
    private void addCustomer() {
        //Gets the customer's name and skiing level
        String customerName = customerNameField.getText();
        String skiingLevel = skiingLevelComboBox.getSelectedItem().toString();
        //Ensures there is a name and skiing level slected
        if (!customerName.isEmpty() && skiingLevel != null) {
            customers.add(new Customer(customerName, skiingLevel));
            customerNameField.setText("");
            customerDisplayArea.setText("Customer added: " + customerName);
        } else {
            customerDisplayArea.setText("Customer name cannot be empty.");
        }
    }
    //Method to display all customers
    private void listCustomers() {
        StringBuilder customerList = new StringBuilder();
        for (Customer customer : customers) {
            customerList.append(customer.toString()).append("\n\n");
        }
        customerDisplayArea.setText(customerList.toString());
    }
    //Method to delete customers from the program
    private void deleteCustomer() {
        int customerId = -1;
        while (customerId == -1) {
        //Prompt the user to enter the Customer ID using a dialog box
        String inputCustomerId = JOptionPane.showInputDialog(this, "Enter customer ID of the customer to remove (e.g. 101):");
        //If dialog is cancelled
        if (inputCustomerId == null) {
            return;
        }
        //If input is empty
        if (inputCustomerId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Customer ID cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            continue;  //Continue the loop to ask for input again
        }
        //Validate to make sure input is an integer
            try {
                customerId = Integer.parseInt(inputCustomerId);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please enter a valid integer for Customer ID.", "Error", JOptionPane.ERROR_MESSAGE);
                customerId = -1; //Reset the ID to continue asking the user              
            }
        }
        //Search for the customer by ID
        Customer customerToRemove = null;
        for (Customer c : customers) {
            if (c.getId() == customerId) {
                customerToRemove = c;
                break;
            }
        }
        //If the customer has been found, remove them from list
        if (customerToRemove != null) {
            customers.remove(customerToRemove);
            JOptionPane.showMessageDialog(this, "Customer with ID " + customerId + " has been removed.");
            //If no customers have been found
        } else {
            JOptionPane.showMessageDialog(this, "No customer found with ID: " + customerId, "Error", JOptionPane.ERROR_MESSAGE);
            customerId = -1; //Reset the ID to continue asking the user  
        }
    }
    //Method to create packages
    private void createPackage() {
        int custId = -1;
        while (custId == -1) {
        //Prompt the user to enter the Customer ID using a dialog box
        String inputCustomerId = JOptionPane.showInputDialog(this, "Enter Customer ID (e.g. 101):");
        //If dialog is cancelled
        if (inputCustomerId == null) {
            return;
        }
        //If input is empty
        if (inputCustomerId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Customer ID cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            continue;  //Continue the loop to ask for input again
        }
            try {
                custId = Integer.parseInt(inputCustomerId);            
                //Check if the customer ID exists in the system
                Customer customer = findCustomerById(custId);
                if (customer == null) { //Customer ID does not exist
                    JOptionPane.showMessageDialog(this, "Customer ID not found. Please enter a valid ID.", "Error", JOptionPane.ERROR_MESSAGE);
                    custId = -1; //Reset the ID to continue asking the user
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please enter a valid integer for Customer ID.", "Error", JOptionPane.ERROR_MESSAGE);        
                custId = -1; //Reset the ID to continue asking the user
            }
        }
        int duration = -1;
        while (duration == -1) {
        //Input duration of stay using a dialog box
        String inputDuration = JOptionPane.showInputDialog(this, "Enter duration of stay (in days):");
        //If dialog is cancelled
        if (inputDuration == null) {
            return;
        }
        //If input is empty
        if (inputDuration.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Duration cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            continue;
        }
            try {
                duration = Integer.parseInt(inputDuration);
                //Validate to make sure input is an integer
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please enter a valid integer for duration.", "Error", JOptionPane.ERROR_MESSAGE);
                duration = -1;
            }
        }
        //Provides the local date
        LocalDate today = LocalDate.now();
        LocalDate date = null;

        while (date == null) {
            //Create JComboBoxes for day, month, and year
            JComboBox<Integer> dayComboBox = new JComboBox<>();
            JComboBox<String> monthComboBox = new JComboBox<>(new String[]{"January", "February", "March", "April", "May", "June",
                    "July", "August", "September", "October", "November", "December"});
            JComboBox<Integer> yearComboBox = new JComboBox<>();
            //Populate year JComboBox (next 5 years cause it feels more realistic, change if needed)
            for (int i = today.getYear(); i <= today.getYear() + 5; i++) {
            yearComboBox.addItem(i);
            }
            //Populate day JComboBox based on selected month and year
            updateDays(dayComboBox, (Integer) yearComboBox.getSelectedItem(), monthComboBox.getSelectedIndex() + 1);
            //Add ActionListeners to update the day options when month or year changes
            monthComboBox.addActionListener(e -> updateDays(dayComboBox, (Integer) yearComboBox.getSelectedItem(), monthComboBox.getSelectedIndex() + 1));
            yearComboBox.addActionListener(e -> updateDays(dayComboBox, (Integer) yearComboBox.getSelectedItem(), monthComboBox.getSelectedIndex() + 1));
            //Create a JPanel to hold the date selection components
            JPanel datePanel = new JPanel();
            datePanel.add(new JLabel("Day:"));
            datePanel.add(dayComboBox);
            datePanel.add(new JLabel("Month:"));
            datePanel.add(monthComboBox);
            datePanel.add(new JLabel("Year:"));
            datePanel.add(yearComboBox);
            //Ask the user to select a date using a dialog box
            int result = JOptionPane.showConfirmDialog(this, datePanel, "Select Date", JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (result != JOptionPane.OK_OPTION) {
                return; //If user canceled the operation
            }
            //Get selected date
            int day = (int) dayComboBox.getSelectedItem();
            int month = monthComboBox.getSelectedIndex() + 1;
            int year = (int) yearComboBox.getSelectedItem();
            //Create the LocalDate
            date = LocalDate.of(year, month, day);
            //Check if the selected date is in the future (cause you can't book a hotel in the past)
            if (date.isBefore(today)) {
                JOptionPane.showMessageDialog(this, "The selected date cannot be in the past. Please choose a future date.", "Error", JOptionPane.ERROR_MESSAGE);
                date = null; //Reset date to prompt again
            }
        }
            //Create the new TravelPackage
            TravelPackage travelPackage = new TravelPackage(custId, date, duration);
            //Create a ComboBox to list available accommodations
            JComboBox<String> accommodationBox = new JComboBox<>();
            for (Accommodation a : accommodations) {
                if (a.isAvailable()) {
                    accommodationBox.addItem("ID: " + a.getId() + " - Type: " + a.getType() + " - Price: $" + a.getPrice());
            }
        }
            //If no accommodations are available
            if (accommodationBox.getItemCount() == 0) {
                JOptionPane.showMessageDialog(this, "No available accommodations.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
        }
        //Ask the user to select an accommodation using a dialog box
        int accomResult = JOptionPane.showConfirmDialog(this, accommodationBox, "Select Accommodation", JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (accomResult == JOptionPane.OK_OPTION) {
            //Get the selected accommodation
            String selectedAccommodation = (String) accommodationBox.getSelectedItem();
            int accomId = Integer.parseInt(selectedAccommodation.split(" ")[1]); //Extract the ID from the string
            //Checks accommodation availability
            Accommodation selectedAccom = null;
            for (Accommodation a : accommodations) {
                if (a.getId() == accomId && a.isAvailable()) {
                    selectedAccom = a;
                    a.setAvailable(false); //Mark as unavailable
                    travelPackage.setAccommodation(a);
                    break;
                }
            }
            if (selectedAccom != null) {
                //Add the package to the list of packages
                travelPackages.add(travelPackage);
                JOptionPane.showMessageDialog(this, "Package created successfully for Customer ID " + custId + ".");
            } else {
                JOptionPane.showMessageDialog(this, "Accommodation not available.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    //Method to update the days JComboBox based on selected month and year
    private void updateDays(JComboBox<Integer> dayComboBox, int year, int month) {
        dayComboBox.removeAllItems();
        int daysInMonth = LocalDate.of(year, month, 1).lengthOfMonth(); //Get the number of days in the month
        //Populate day JComboBox with valid days
        for (int i = 1; i <= daysInMonth; i++) {
            dayComboBox.addItem(i);
        }
    }
    //Method to list packages
    private void listPackages() {
        StringBuilder packageList = new StringBuilder();
        for (TravelPackage t : travelPackages) {
            packageList.append(t.toString()).append("\n\n");
        }
        packageDisplayArea.setText(packageList.toString());
    }
    //Method to add lift pass to package
    private void addLiftPassToPackage() {
        int customerId = -1;
        TravelPackage selectedPackage = null;
        while (selectedPackage == null) {
            //Prompt the user to enter the Customer ID using a dialog box
            String inputCustomerId = JOptionPane.showInputDialog(this, "Enter Customer ID (e.g. 101):");
            //If dialog is cancelled
            if (inputCustomerId == null) {
                return;
            }
            //If input is empty
            if (inputCustomerId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Customer ID cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            continue; //Continue the loop to ask for input again
            }
            try {
                customerId = Integer.parseInt(inputCustomerId);
                //Search for the package by customer ID
                selectedPackage = searchPackageByCustomerId(customerId);
                if (selectedPackage == null) {
                    JOptionPane.showMessageDialog(this, "No package found for the customer. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please enter a valid integer for Customer ID.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
            //Create a JList for selecting the lift pass option
            String[] options = { "Add Lift Pass by Days", "Full Season Lift Pass [$200]" };
            JList<String> liftPassOptionsList = new JList<>(options);
            liftPassOptionsList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

            boolean liftPassAdded = false;
            while (!liftPassAdded) { //Loop until a valid lift pass is added
            int result = JOptionPane.showConfirmDialog(this, new JScrollPane(liftPassOptionsList), "Select Lift Pass", JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
            String selectedOption = liftPassOptionsList.getSelectedValue();

            if (selectedOption != null && selectedOption.equals("Add Lift Pass by Days")) {
                boolean validInput = false;

            while (!validInput) {
                //Input the number of days for the lift pass using a dialog box
                String inputDays = JOptionPane.showInputDialog(this, "Enter the number of days you want the lift pass for:");
                int days = -1;
                try {
                    days = Integer.parseInt(inputDays);
                    validInput = true;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Invalid input. Please enter a valid number of days.", "Error", JOptionPane.ERROR_MESSAGE);
                    //Invalid input, loop back to ask for input again
                }
                if (validInput) {
                    //Calculate the total cost based on the number of days
                    double costPerDay = 26.0;
                    double totalCost = costPerDay * days;
                    //Apply a 10% discount if 5 or more days are selected
                    if (days >= 5) {
                        totalCost *= 0.9; //10% discount
                        JOptionPane.showMessageDialog(this, "A 10% discount has been applied for purchasing 5 or more days.");
                    }
                    //Add the lift pass to the package and show the total cost
                    selectedPackage.addLiftPass(totalCost);
                    JOptionPane.showMessageDialog(this, "Added Lift Pass for " + days + " days. Total cost: $" + totalCost);
                    liftPassAdded = true; //Mark that a lift pass has been successfully added
                }
        }           
            } else if (selectedOption != null && selectedOption.equals("Full Season Lift Pass [$200]")) {
                //200 dollars for the season pass
                selectedPackage.addLiftPass(200);
                JOptionPane.showMessageDialog(this, "Added Full Season Lift Pass. Total cost: $200");
                liftPassAdded = true; //Mark that a lift pass has been successfully added
            } else {
                JOptionPane.showMessageDialog(this, "No lift pass option selected. Please select a valid option.", "Error", JOptionPane.ERROR_MESSAGE);
            }
            } else {
                JOptionPane.showMessageDialog(this, "Lift pass addition cancelled.", "Info", JOptionPane.INFORMATION_MESSAGE);
                break; //Exit the loop if the user cancels
            }
        }
    }
    //Helper Method used to find the Package using the Customer ID
    public TravelPackage searchPackageByCustomerId(int customerId) {
    for (TravelPackage travelPackage : travelPackages) {
        if (travelPackage.getCustomerId() == customerId) {
            return travelPackage;
        }
    }
    return null; //Return null if no package is found for the given customer ID   
    }
    //Helper Method used to find the Customer by ID
    private Customer findCustomerById(int customerId) {
        for (Customer customer : customers) {
            if (customer.getId() == customerId) {
                return customer;
            }
        }
        return null; //Return null if not found
    }
    //Helper Method used to find the Skiing Level using the Customer ID
    private String getSkiingLevelByCustomerId(int customerId) {
        //Go tthrough the customer list to find the matching ID
        for (Customer customer : customers) {
            if (customer.getId() == customerId) {
                return customer.getSkiingLevel();
            }
        }
        return null;  // Return null or a default value if no customer with the ID is found
    }
    //Method to add lesson fees to package
    private void addLessonFeesToPackage() {
    int customerId = -1;
    TravelPackage selectedPackage = null;
    //Loop until a valid customer ID with a package is found
    while (selectedPackage == null) {
        //Prompt the user to enter the Customer ID using a dialog box
        String inputCustomerId = JOptionPane.showInputDialog(this, "Enter Customer ID (e.g. 101):");
        //If dialog is cancelled
        if (inputCustomerId == null) {
            return;
        }
        //If input is empty
        if (inputCustomerId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Customer ID cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            continue;  //Continue the loop to ask for input again
        }
            try {
                customerId = Integer.parseInt(inputCustomerId);
                //Search for the package by customer ID
                selectedPackage = searchPackageByCustomerId(customerId);
                //If no package has been found
                if (selectedPackage == null) {
                    JOptionPane.showMessageDialog(this, "No package found for the customer. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                //If input is invalid
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please enter a valid integer for Customer ID.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        //Lesson options
        String[] lessons = { "Beginner Lesson [$25]", "Intermediate Lesson [$20]", "Expert Lesson [$15]" };
        //Create checkboxes for multiple selections
        JCheckBox beginnerLesson = new JCheckBox(lessons[0]);
        JCheckBox intermediateLesson = new JCheckBox(lessons[1]);
        JCheckBox expertLesson = new JCheckBox(lessons[2]);
        //Get Skiing Level from customer
        String skiingLevel = getSkiingLevelByCustomerId(customerId);
        //Display a text to help guide the user
        JLabel instructionLabel = new JLabel("The customer's skiing level is " + skiingLevel + ", it is best to choose the appropriate lesson(s).");
        //Group checkboxes into a panel for display
        JPanel lessonPanel = new JPanel();
        lessonPanel.setLayout(new BoxLayout(lessonPanel, BoxLayout.Y_AXIS));
        lessonPanel.add(instructionLabel);
        lessonPanel.add(beginnerLesson);
        lessonPanel.add(intermediateLesson);
        lessonPanel.add(expertLesson); 
    
        boolean lessonSelected = false;
        while (!lessonSelected) { //Loop until a lesson is selected
        int result = JOptionPane.showConfirmDialog(this, lessonPanel, "Select Lesson", JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
                //Check if any lessons were selected
                if (beginnerLesson.isSelected()) {
                    selectedPackage.addLessonFee(25);
                    JOptionPane.showMessageDialog(this, "Added Beginner Lesson for $25.");
                    lessonSelected = true; //Mark that a lesson was selected
                }
                if (intermediateLesson.isSelected()) {
                    selectedPackage.addLessonFee(20);
                    JOptionPane.showMessageDialog(this, "Added Intermediate Lesson for $20.");
                    lessonSelected = true; //Mark that a lesson was selected
                }
                if (expertLesson.isSelected()) {
                    selectedPackage.addLessonFee(15);
                    JOptionPane.showMessageDialog(this, "Added Expert Lesson for $15.");
                    lessonSelected = true; //Mark that a lesson was selected
                }
                //If no lessons were selected, show a message and loop back
                if (!lessonSelected) {
                    JOptionPane.showMessageDialog(this, "No lessons were selected. Please select at least one lesson.", "Info", JOptionPane.INFORMATION_MESSAGE);
                } 
            } else {
                JOptionPane.showMessageDialog(this, "Lesson addition cancelled.", "Info", JOptionPane.ERROR_MESSAGE);
                break; //Exit the loop if the user cancels
            }
        }
    }
    //Method to delete packages
    private void deletePackage() {
        int customerId = -1;
        while (customerId == -1) {
        //Prompt the user to enter the Customer ID using a dialog box
        String inputCustomerId = JOptionPane.showInputDialog(this, "Enter Customer ID of the package to remove (e.g. 101):");
        //If dialog is cancelled
        if (inputCustomerId == null) {
            return;
        }
        //If input is empty
        if (inputCustomerId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Customer ID cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            continue; //Continue the loop to ask for input again
        }
        try {
            customerId = Integer.parseInt(inputCustomerId);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid input. Please enter a valid integer for Customer ID.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
    //Search for the package by customer ID
    TravelPackage packageToRemove = searchPackageByCustomerId(customerId);
    if (packageToRemove != null) {
        //Get the accommodation that is associated with the package
        Accommodation accom = packageToRemove.getAccommodation();
        if (accom != null) {
            //Make that accommodation available again
            accom.setAvailable(true);
        }
        //Remove the package from the list
        travelPackages.remove(packageToRemove);
        JOptionPane.showMessageDialog(this, "Package with Customer ID " + customerId + " has been removed.");
            } else {
                //If no package found with the given customer ID
                JOptionPane.showMessageDialog(this, "No package found with Customer ID " + customerId + ".", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    //Method to save packages to travel_packages.dat file
    private void savePackages() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME1))) {
            oos.writeObject(travelPackages);
            JOptionPane.showMessageDialog(this, "Packages have been saved to " + FILE_NAME1);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving packages: " + e.getMessage());
        }
    }
    //Method to load/read packages from travel_packages.dat file
    @SuppressWarnings("unchecked")
    private void loadPackages() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME1))) {
            travelPackages = (ArrayList<TravelPackage>) ois.readObject();
            JOptionPane.showMessageDialog(this, "Packages have been read from " + FILE_NAME1);  
            //Reset all accommodations to available initially
            for (Accommodation accommodation : accommodations) {
                accommodation.setAvailable(true);
            }    
            //Mark accommodations in the loaded packages as unavailable
            for (TravelPackage travelPackage : travelPackages) {
                Accommodation packageAccommodation = travelPackage.getAccommodation();
                if (packageAccommodation != null) {
                    //Find the accommodation in the accommodations list and mark it unavailable
                    for (Accommodation accommodation : accommodations) {
                        if (accommodation.getId() == packageAccommodation.getId()) {
                            accommodation.setAvailable(false); //Set as unavailable
                            break;
                        }
                    }
                }
            }   
            //Display the packages after reading
            listPackages();
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "File not found: " + FILE_NAME1);
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Error reading packages: " + e.getMessage());
        }
    }
    //Method to save customers to customer.dat file
    private void saveCustomers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME2))) {
            oos.writeObject(customers);
            JOptionPane.showMessageDialog(this, "Customers have been saved to " + FILE_NAME2);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving customers: " + e.getMessage());
        }
    }
    //Method to load/read customers from customer.dat file
    @SuppressWarnings("unchecked")
    private void loadCustomers() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME2))) {
            customers = (ArrayList<Customer>) ois.readObject();
            JOptionPane.showMessageDialog(this, "Customers have been read from " + FILE_NAME2);   
            //Display the packages after reading
            listCustomers();
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "File not found: " + FILE_NAME2);
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Error reading customers: " + e.getMessage());
        }
    }
    //Method to quit/stop program
    private void quit() {
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to exit?",
            "Exit Resort Management System",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
    //Main method (kinda like the admin)
    public static void main(String[] args) {
        new ResortGUI();
    }
}