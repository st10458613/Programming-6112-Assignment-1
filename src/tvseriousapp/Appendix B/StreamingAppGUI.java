package tvseriousapp;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// @auther Thando M
import javax.swing.JOptionPane;

public class StreamingAppGUI {
    public static void main(String[] args) {
        Series seriesManager = new Series();

        JOptionPane.showMessageDialog(null,
            "LATEST SERIES - 2025\n*****************************************\nEnter (1) to launch menu or any other key to exit");

        String choice = JOptionPane.showInputDialog("Enter your choice: ");

        if (choice != null && choice.equals("1")) {
            while (true) {
                String menu = """
                              Please select one of the following menu items:
                              (1) Capture a new series.
                              (2) Search for a series.
                              (3) Update series age restriction.
                              (4) Delete a series.
                              (5) Print series report - 2025.
                              (6) Exit Application.
                              """;

                String menuChoice = JOptionPane.showInputDialog(menu);

                switch (menuChoice) {
                    case "1" -> seriesManager.CaptureSeries();
                    case "2" -> seriesManager.SearchSeries();
                    case "3" -> seriesManager.UpdateSeries();
                    case "4" -> seriesManager.DeleteSeries();
                    case "5" -> seriesManager.SeriesReport();
                    case "6" -> seriesManager.ExitSeriesApplication();
                    default -> JOptionPane.showMessageDialog(null, "Invalid option. Please try again.");
                }

                String again = JOptionPane.showInputDialog("Enter (1) to launch menu or any other key to exit");
                if (!"1".equals(again)) {
                    seriesManager.ExitSeriesApplication();
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Exiting application... Goodbye!");
        }
    }
}


