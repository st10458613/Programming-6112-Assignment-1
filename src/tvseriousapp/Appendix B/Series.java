/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
// @auther Thando M
package tvseriousapp;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Series {
    private final ArrayList<SeriesModel> seriesList = new ArrayList<>();

    // Capture a new series
    public void CaptureSeries() {
    JOptionPane.showMessageDialog(null, "CAPTURE A NEW SERIES\n*******************************");

    String id = JOptionPane.showInputDialog("Enter the series id:");

    // ✅ Check if this ID already exists
    for (SeriesModel s : seriesList) {
        if (s.SeriesId.equals(id)) {
            JOptionPane.showMessageDialog(null, 
                "Series with ID " + id + " already exists! Please use a different ID.");
            return; // stop capture
        }
    }
        String name = JOptionPane.showInputDialog("Enter the series name:");

        // Validate age restriction
        String age;
        while (true) {
            age = JOptionPane.showInputDialog("Enter the series age restriction:");
            try {
                int ageNum = Integer.parseInt(age);
                if (ageNum >= 2 && ageNum <= 18) {
                    break;
                } else {
                    JOptionPane.showMessageDialog(null,
                            "You have entered an incorrect series age!!! Please re-enter the series age >>");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "You have entered an incorrect series age!!! Please re-enter the series age >>");
            }
        }

        String episodes = JOptionPane.showInputDialog("Enter the number of episodes for " + name + ":");

        SeriesModel newSeries = new SeriesModel(id, name, age, episodes);
        seriesList.add(newSeries);

        JOptionPane.showMessageDialog(null, "Series processed successfully!!!");
    }

    // Search for a series
    public void SearchSeries() {
        String searchId = JOptionPane.showInputDialog("Enter the series id to search:");
        boolean found = false;

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(searchId)) {
                String details = """
                                 -----------------------------------------
                                 SERIES ID: """ + s.SeriesId + "\n"
                        + "SERIES NAME: " + s.SeriesName + "\n"
                        + "SERIES AGE RESTRICTION: " + s.SeriesAge + "\n"
                        + "NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes + "\n"
                        + "-----------------------------------------";
                JOptionPane.showMessageDialog(null, details);
                found = true;
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(null,
                    "Series with Series Id: " + searchId + " was not found!");
        }
    }

    // Update series
    public void UpdateSeries() {
        String updateId = JOptionPane.showInputDialog("Enter the series id to update:");
        boolean updated = false;

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(updateId)) {

                // Validate new age
                String newAge;
                while (true) {
                    newAge = JOptionPane.showInputDialog("Enter the age restriction:", s.SeriesAge);
                    try {
                        int ageNum = Integer.parseInt(newAge);
                        if (ageNum >= 2 && ageNum <= 18) {
                            break;
                        } else {
                            JOptionPane.showMessageDialog(null,
                                    "You have entered an incorrect series age!!! Please re-enter the series age >>");
                        }
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null,
                                "You have entered an incorrect series age!!! Please re-enter the series age >>");
                    }
                }

                s.SeriesAge = newAge;

                JOptionPane.showMessageDialog(null, "Age restrictions has been updated successfully!");
                updated = true;
                break;
            }
        }

        if (!updated) {
            JOptionPane.showMessageDialog(null,
                    "Series with Series Id: " + updateId + " was not found!");
        }
    }

    // Delete a series
    public void DeleteSeries() {
        String deleteId = JOptionPane.showInputDialog("Enter the series id to delete:");
        SeriesModel toDelete = null;

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(deleteId)) {
                toDelete = s;
                break;
            }
        }

        if (toDelete != null) {
            String confirm = JOptionPane.showInputDialog(
                    "Are you sure you want to delete series " + deleteId + " from the system? Yes (y) to delete.");
            if (confirm != null && confirm.equalsIgnoreCase("y")) {
                seriesList.remove(toDelete);
                JOptionPane.showMessageDialog(null,
                        """
                        ----------------------------------------------
                        Series with Series Id: """ + deleteId + " WAS deleted!\n"
                                + "----------------------------------------------");
            } else {
                JOptionPane.showMessageDialog(null, "Delete cancelled.");
            }
        } else {
            JOptionPane.showMessageDialog(null,
                    "Series with Series Id: " + deleteId + " was not found!");
        }
    }

    // Print report of all series
    public void SeriesReport() {
        if (seriesList.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No series have been captured yet!");
            return;
        }

        StringBuilder report = new StringBuilder();
        int count = 1;
        for (SeriesModel s : seriesList) {
            report.append("Series ").append(count).append("\n")
                  .append("-------------------------------------------\n")
                  .append("SERIES ID: ").append(s.SeriesId).append("\n")
                  .append("SERIES NAME: ").append(s.SeriesName).append("\n")
                  .append("SERIES AGE RESTRICTION: ").append(s.SeriesAge).append("\n")
                  .append("NUMBER OF EPISODES: ").append(s.SeriesNumberOfEpisodes).append("\n")
                  .append("-------------------------------------------\n");
            count++;
        }

        JOptionPane.showMessageDialog(null, report.toString());
    }

    // Exit application
    public void ExitSeriesApplication() {
        JOptionPane.showMessageDialog(null, "Exiting application... Goodbye!");
        System.exit(0);
    }
        // ==== TEST METHODS =====

    // Directly add series (for testing only)
    public void testAddSeries(SeriesModel s) {
        seriesList.add(s);
    }

    // Search by ID without dialogs
    public SeriesModel testSearch(String id) {
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                return s;
            }
        }
        return null;
    }

    // Update series age without dialogs
    public boolean testUpdate(String id, String newAge) {
        try {
            int ageNum = Integer.parseInt(newAge);
            if (ageNum < 2 || ageNum > 18) return false;

            for (SeriesModel s : seriesList) {
                if (s.SeriesId.equals(id)) {
                    s.SeriesAge = newAge;
                    return true;
                }
            }
        } catch (NumberFormatException e) {
            return false;
        }
        return false;
    }

    // Delete by ID with a "yes/no" flag
    public boolean testDelete(String id, boolean confirm) {
        SeriesModel toDelete = null;
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                toDelete = s;
                break;
            }
        }
        if (toDelete != null && confirm) {
            seriesList.remove(toDelete);
            return true;
        }
        return false;
    }

    // Return a string report instead of dialog
    public String testReport() {
        StringBuilder report = new StringBuilder();
        for (SeriesModel s : seriesList) {
            report.append(s.SeriesName).append("\n");
        }
        return report.toString();
    }

}

    
        

