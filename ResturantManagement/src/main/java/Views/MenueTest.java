/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Views;

import BusnessLogic.ClsMeal;
import Models.Meal;
import Models.Order;
import Models.Status;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
/**
 *
 * @author Moha
 */
public class MenueTest extends javax.swing.JPanel {

    private List<Meal> lstOriginalMeal;
    private List<Meal> lstSelectedMeal;
    private int number;
    private JPanel mealPanel;
    private JScrollPane scrollPane;
    private JButton saveButton;
    private Map<JCheckBox, Meal> checkBoxMealMap;
    private Map<Meal,JComboBox<Integer>> comboBoxMealMap;
    
    private List<Order> lstOrders;
    
    // Main container for orders (scrollable)
    private JPanel ordersContainer;
    private JScrollPane ordersScrollPane;

    public MenueTest() {
        initComponents();
//        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
//        this.setBackground(Color.PINK);
//        this.setBorder(new EmptyBorder(10, 10, 10, 10));
         lstOriginalMeal=new ClsMeal().ReadAll();
        lstSelectedMeal=new ArrayList<>();
        number=0;
        checkBoxMealMap =new HashMap<>();
        comboBoxMealMap=new HashMap<>();
        lstOrders=new ArrayList<>();
        
        
  // Setup scrollable container for orders
    ordersContainer = new JPanel();
    ordersContainer.setLayout(new BoxLayout(ordersContainer, BoxLayout.Y_AXIS));
    ordersContainer.setBackground(Color.WHITE);

    ordersScrollPane = new JScrollPane(ordersContainer);
    ordersScrollPane.setPreferredSize(new Dimension(500, 200)); // Adjust size as needed
       
       setupScrollingPanel();  // Add the scrollable functionality here
        
         // Add the orders scroll pane to the bottom of the MenueTest panel
    this.add(ordersScrollPane, BorderLayout.SOUTH);
    }

    public void setupScrollingPanel() {
    // Create a new JPanel to hold the meal components
    mealPanel = new JPanel();
    mealPanel.setLayout(new BoxLayout(mealPanel, BoxLayout.Y_AXIS));  // Set the layout for the meal panel

    // Add meal components (This part is where your meal components are populated)
    createMealComponents(mealPanel);  // Pass the new panel to the method that adds components

    // Create a JScrollPane to make the mealPanel scrollable
    scrollPane = new JScrollPane(mealPanel);  // Scroll over the new mealPanel
    scrollPane.setPreferredSize(new Dimension(500, 400));  // Adjust this size as needed

    // Add the scrollPane to the current MenueTest panel
    this.setLayout(new BorderLayout());  // Change to BorderLayout to accommodate JScrollPane
    this.add(scrollPane, BorderLayout.CENTER);  // Add the scroll pane in the center

    // Create and set up the save button at the bottom
    saveButton = new JButton("Save");
    saveButton.setFont(new Font("Arial", Font.BOLD, 14));
    saveButton.setBackground(new Color(34, 139, 34));
    saveButton.setForeground(Color.WHITE);
    saveButton.setPreferredSize(new Dimension(300, 40));

    // Add the save button's action listener to trigger the save event
    saveButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            EventBehinedSave();  // Call the save method when button is clicked
        }
    });

    // Add the save button to the bottom of the panel
    this.add(saveButton, BorderLayout.WEST);
}

    public void createMealComponents(JPanel mealPanel) {
    // Create the components (meals)
    for (Meal meal : lstOriginalMeal) {
        JPanel mealItemPanel = new JPanel(new BorderLayout());
        mealItemPanel.setPreferredSize(new Dimension(500, 60));
        mealItemPanel.setBackground(new Color(245, 245, 245));
        mealItemPanel.setBorder(new EmptyBorder(5, 10, 5, 10));

        // Create and add a checkbox for the meal
        JCheckBox mealCheckBox = new JCheckBox(meal.getName());
        mealCheckBox.setFont(new Font("Arial", Font.BOLD, 14));
        mealCheckBox.setBackground(new Color(245, 245, 245));
        mealItemPanel.add(mealCheckBox, BorderLayout.WEST);

        // Create and add a combo box for offer selection
        JComboBox<Integer> offerDropdown = new JComboBox<>();
        for (int i = 1; i <= meal.getOfferNumber(); i++) {
            offerDropdown.addItem(i);
        }
        offerDropdown.setFont(new Font("Arial", Font.PLAIN, 12));
        offerDropdown.setPreferredSize(new Dimension(100, 25));
        mealItemPanel.add(offerDropdown, BorderLayout.CENTER);

        // Add a price label for the meal
        JLabel priceLabel = new JLabel(String.format("$%.2f", meal.getPrice()));
        priceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        priceLabel.setForeground(new Color(34, 139, 34));
        mealItemPanel.add(priceLabel, BorderLayout.EAST);

        // Add the meal item panel to the main meal panel
        mealPanel.add(mealItemPanel);

        // Store references for later processing
        checkBoxMealMap.put(mealCheckBox, meal);
        comboBoxMealMap.put(meal, offerDropdown);

        // Add a separator label between meal items
        JLabel separator = new JLabel();
        separator.setPreferredSize(new Dimension(500, 5));
        mealPanel.add(separator);
    }
}

 
    public void EventBehinedSave() {
    int i = -1;

    // Loop through the meal checkboxes and process the selections
    for (JCheckBox checkBox : checkBoxMealMap.keySet()) {
        
        if (checkBox.isSelected()) {
            // Get the original meal object from the checkBoxMealMap
            Meal originalMeal = checkBoxMealMap.get(checkBox);
            // Create a new Meal object for the selected one
            Meal m = new Meal(originalMeal.getName(), originalMeal.getOfferNumber(), originalMeal.getPrice());
            m.setID(originalMeal.getID());

            // Get the selected offer from the comboBox
            JComboBox<Integer> comboBox = comboBoxMealMap.get(originalMeal); 
            int selectedOffer = (Integer) comboBox.getSelectedItem();
            m.setOfferNumber(selectedOffer);

            // Update the original meal offer number based on the selection
            int t = originalMeal.getOfferNumber();
            Meal updatedMeal = new Meal(originalMeal.getName(), t - selectedOffer, originalMeal.getPrice());
            updatedMeal.setID(originalMeal.getID());

            // Replace the updated meal in the original list
            i=lstOriginalMeal.indexOf(originalMeal);
            lstOriginalMeal.set(i, updatedMeal);
            // Add the selected meal to the selected list
            lstSelectedMeal.add(m);
        }   
    }

    // Create the order with selected meals
    Order order = new Order();
    order.setLstMeals(lstSelectedMeal);
    float totalPrice = 0;
    for (Meal m : lstSelectedMeal) {
        totalPrice += m.getOfferNumber() * m.getPrice();
    }
    order.setTotalPrice(totalPrice);
    order.setState(Status.Running);
    lstOrders.add(order);
    
    // Refresh the meal panel and order list panel
    mealPanel.removeAll();
    checkBoxMealMap.clear();
    comboBoxMealMap.clear();
    lstSelectedMeal.clear();
    createMealComponents(mealPanel);    
    displayOrders();
 
}
   

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 371, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    
    public void displayOrders() {
    // Clear the orders container before rendering
    ordersContainer.removeAll();

    for (Order order : lstOrders) {
        // Create a panel for each order
        JPanel orderPanel = new JPanel(new BorderLayout());
        orderPanel.setPreferredSize(new Dimension(500, 60));
        orderPanel.setBackground(new Color(240, 240, 240));
        orderPanel.setBorder(new EmptyBorder(5, 10, 5, 10));

        // Display order status
        JLabel statusLabel = new JLabel("Status: " + order.getState().toString());
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        orderPanel.add(statusLabel, BorderLayout.WEST);

        // Display total price
        JLabel totalPriceLabel = new JLabel(String.format("Total Price: $%.2f", order.getTotalPrice()));
        totalPriceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        totalPriceLabel.setForeground(new Color(34, 139, 34));
        orderPanel.add(totalPriceLabel, BorderLayout.CENTER);

        // Add a cancel button
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Arial", Font.PLAIN, 12));
        cancelButton.setBackground(Color.RED);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setPreferredSize(new Dimension(80, 30));

        // Add action listener to remove the order on cancel
        cancelButton.addActionListener(new ActionListener() {
    @Override
    public void  actionPerformed(ActionEvent e) {
        
        Meal temp;
        // Update lstOriginalMeal with canceled meal offers
        for (int i=0;i<lstOriginalMeal.size();i++) {
            for (Meal item1 : order.getLstMeals()) {
                if (item1.getID() == lstOriginalMeal.get(i).getID()) {
                    
                    temp = new Meal(lstOriginalMeal.get(i).getName(), lstOriginalMeal.get(i).getOfferNumber() + item1.getOfferNumber(), lstOriginalMeal.get(i).getPrice());
                    temp.setID(lstOriginalMeal.get(i).getID());
                    lstOriginalMeal.set(i, temp);
                }
            }
        }

        // Remove the canceled order from the list
        lstOrders.remove(order);

        // Refresh meal components
        mealPanel.removeAll();
        checkBoxMealMap.clear();
        comboBoxMealMap.clear();
        lstSelectedMeal.clear();
        createMealComponents(mealPanel);

        // Ensure the scroll pane and parent container are updated
        scrollPane.revalidate();
        scrollPane.repaint();
        MenueTest.this.revalidate();
        MenueTest.this.repaint();

        // Refresh orders
        displayOrders();
    }
});


      // Add a cancel button
        JButton SavB = new JButton("SaveOrder");
        SavB.setFont(new Font("Arial", Font.PLAIN, 10));
        SavB.setBackground(Color.ORANGE);
        SavB.setForeground(Color.WHITE);
        SavB.setPreferredSize(new Dimension(80, 30));
        SavB.addActionListener(new ActionListener() {
    @Override
    public void  actionPerformed(ActionEvent e) {
        
    }});
        
        orderPanel.add(SavB,BorderLayout.NORTH);
        orderPanel.add(cancelButton, BorderLayout.EAST);

        // Add the order panel to the orders container
        ordersContainer.add(orderPanel);

        // Add a separator between orders
        JLabel separator = new JLabel();
        separator.setPreferredSize(new Dimension(500, 5));
        ordersContainer.add(separator);
        
        System.out.println("Order");
    }

    // Refresh the orders container and repaint
    ordersContainer.revalidate();
    ordersContainer.repaint();
    
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
