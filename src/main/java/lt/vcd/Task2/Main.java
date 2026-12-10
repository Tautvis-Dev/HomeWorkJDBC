package lt.vcd.Task2;

import java.sql.*;
import java.util.Scanner;


public class Main {
    static private Connection conn;
    static private Scanner in = new Scanner(System.in);
    static private int pasirinkimas;

    static void rodytiPrekes() throws SQLException {
        ResultSet res = conn.prepareStatement("SELECT * FROM prekiu_lentele").executeQuery();
        while (res.next()) {
            System.out.print(res.getInt("id") + "\t");
            System.out.print(res.getString("pavadinimas") + "\t");
            System.out.print(res.getDouble("kaina") + "\t");
            System.out.print(res.getInt("kiekis") + "\n");
        }
    };

    static void pridetiPrekes() throws SQLException {
        System.out.println("Iveskite pavadinima: ");
        String name = in.next();
        System.out.println("Iveskite kaina: ");
        Double price = in.nextDouble();
        System.out.println("Iveskite kieki: ");
        Integer qty = in.nextInt();
        PreparedStatement prSt = conn.prepareStatement("INSERT INTO prekiu_lentele (pavadinimas, kaina, kiekis) VALUES (?, ?, ?)");
        prSt.setString(1, name);
        prSt.setDouble(2, price);
        prSt.setInt(3, qty);
        prSt.executeUpdate();
    }

    static void atnaujintiPrekes() throws SQLException {
        System.out.println("Iveskite atnaujinamos prekes id: ");
        Integer id = in.nextInt();
        System.out.println("Iveskite atnaujinamos prekes pavadinima: ");
        String name = in.next();
        System.out.println("Iveskite atnaujinamos prekes kaina: ");
        Double price = in.nextDouble();
        System.out.println("Iveskite atnaujinamos prekes kieki: ");
        Integer qty = in.nextInt();
        PreparedStatement prSt = conn.prepareStatement("UPDATE prekiu_lentele SET pavadinimas = ?, kaina = ?,  kiekis= ? WHERE (id = ?)");
        prSt.setString(1, name);
        prSt.setDouble(2, price);
        prSt.setInt(3, qty);
        prSt.setInt(4, id);
        prSt.executeUpdate();
    }

    static void istrintiPrekes() throws SQLException {
        System.out.println("Iveskite istrinamos prekes id: ");
        Integer id = in.nextInt();
        PreparedStatement prSt = conn.prepareStatement("DELETE FROM prekiu_lentele WHERE (id = ?)");
        prSt.setInt(1, id);
        prSt.executeUpdate();
    }

    static void main() throws SQLException {

        String connURL = "jdbc:mysql://localhost:3306/prekes?serverTimezone=UTC";
        try {
            conn = DriverManager.getConnection(connURL, "YOUR_USER", "YOUR_PASSWORD");
            System.out.println("Sekmingai prisijungeme prie DB");
        } catch (SQLException e) {
            System.out.println(e);
        }

        do {
            System.out.println("--------------------------------");
            System.out.println("1. Rodyti prekes");
            System.out.println("2. Prideti preke");
            System.out.println("3. Atnaujinti preke");
            System.out.println("4. Istrinti preke");
            System.out.println("5. Baigti darba");
            System.out.println("Iveskite pasirinkima: ");

            pasirinkimas = in.nextInt();
            switch (pasirinkimas) {
                case 1:
                    rodytiPrekes();
                break;
                case 2:
                    pridetiPrekes();
                    break;
                case 3:
                    atnaujintiPrekes();
                    break;
                case 4:
                        istrintiPrekes();
                        break;
                case 5:
                    System.out.println("Darbas baigtas");
                    break;

            }
        } while(pasirinkimas != 5);

        conn.close();
        in.close();
    }

}
