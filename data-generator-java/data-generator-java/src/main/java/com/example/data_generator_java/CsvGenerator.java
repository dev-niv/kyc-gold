package com.example.data_generator_java;

import java.io.FileWriter;
import java.util.Random;
import java.util.UUID;

public class CsvGenerator {

    static String[] companies = {
            "Acme Corp","Globex","Initech","Umbrella","Wayne Enterprises"
    };

    static String[] countries = {
            "India","USA","UK","Germany","France"
    };

    static String[] risk = {"HIGH","MEDIUM","LOW"};

    public static void generate() {

        try {
            Random random = new Random();
            int rows = 1000;

            FileWriter fenergo = new FileWriter("fenergo.csv");
            FileWriter gears = new FileWriter("gears.csv");

            fenergo.write("kyc_unified_id,customer_name,risk_rating,country,snapshot_date\n");
            gears.write("kyc_unified_id,transaction_count,total_amount,status\n");

            for (int i = 0; i < rows; i++) {

                String kycId = "KYC-" + UUID.randomUUID().toString().substring(0,8);

                fenergo.write(
                        kycId + "," +
                                companies[random.nextInt(companies.length)] + "," +
                                risk[random.nextInt(risk.length)] + "," +
                                countries[random.nextInt(countries.length)] + "," +
                                "2026-02-01\n"
                );

                gears.write(
                        kycId + "," +
                                random.nextInt(2000) + "," +
                                String.format("%.2f", 1000 + random.nextDouble() * 50000) + "," +
                                "A\n"
                );
            }

            fenergo.close();
            gears.close();

            System.out.println("CSV files generated successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
