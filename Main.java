package Hije;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        int[][] Motel = new int[7][5];
        int choice = 0;

        while (choice != 4) {

            String menu = "1. View Rooms\n"
                        + "2. Check In\n"
                        + "3. Check Out\n"
                        + "4. Exit\n"
                        + "Enter choice:";

            choice = Integer.parseInt(JOptionPane.showInputDialog(menu));

            if (choice == 1) {
                String display = "";

                for (int i = 6; i >= 0; i--) {
                    display += "Floor " + (i + 1) + ": ";
                    for (int j = 0; j < 5; j++) {
                        display += "[" + Motel[i][j] + "]";
                    }
                    display += "\n";
                }

                JOptionPane.showMessageDialog(null, display);
            }

            if (choice == 2) {
                int f = Integer.parseInt(JOptionPane.showInputDialog("Enter Floor:")) - 1;
                int r = Integer.parseInt(JOptionPane.showInputDialog("Enter Room:")) - 1;

                if (Motel[f][r] == 0) {
                    Motel[f][r] = 1;
                    JOptionPane.showMessageDialog(null, "Check In Successful!");
                } else {
                    JOptionPane.showMessageDialog(null, "Room already occupied.");
                }
            }

            if (choice == 3) {
                int f = Integer.parseInt(JOptionPane.showInputDialog("Enter Floor:")) - 1;
                int r = Integer.parseInt(JOptionPane.showInputDialog("Enter Room:")) - 1;

                if (Motel[f][r] == 1) {
                    Motel[f][r] = 0;
                    JOptionPane.showMessageDialog(null, "Check Out Successful!");
                } else {
                    JOptionPane.showMessageDialog(null, "Room empty.");
                }
            }
        }

        JOptionPane.showMessageDialog(null, "Program exited.");
    }
}