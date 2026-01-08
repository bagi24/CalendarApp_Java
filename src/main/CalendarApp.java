package main;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;

public class CalendarApp {

    private static List<Event> events = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== კალენდარის მენიუ ===");
            System.out.println("1. ახალი ივენთის დამატება");
            System.out.println("2. ივენთების ძიება თარიღით");
            System.out.println("3. ივენთის სტატუსის შეცვლა");
            System.out.println("4. ყველა ივენთის ნახვა (სორტირებით)");
            System.out.println("0. გასვლა");
            System.out.print("შეიყვანეთ არჩევანი: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": addEvent(); break;
                case "2": searchByDate(); break;
                case "3": changeStatus(); break;
                case "4": showAllEvents(); break;
                case "0": System.exit(0);
                default: System.out.println(" არასწორი არჩევანი! 🙇‍♂️");
            }
        }
    }

    private static void addEvent() {
        System.out.print("ტიპი (🏢 1-სამუშაო, 🥸 2-პირადი): ");
        String type = scanner.nextLine();
        System.out.print("ივენთის სახელი: ");
        String name = scanner.nextLine();
        System.out.print("აღწერა: ");
        String desc = scanner.nextLine();

        LocalDate date = null;
        while (date == null) {
            System.out.print("თარიღი (yyyy-MM-dd): ");
            try {
                date = LocalDate.parse(scanner.nextLine());
            } catch (DateTimeParseException e) {
                System.out.println("არასწორი ფორმატი! სცადეთ ასე: 2024-12-25");
            }
        }

        if (type.equals("1")) events.add(new WorkEvent(name, desc, date));
        else events.add(new PersonalEvent(name, desc, date));
        System.out.println("დაემატა! 👌");
    }
    private static void searchByDate() {
        System.out.print("შეიყვანეთ საძიებო თარიღი (yyyy-MM-dd): ");
        try {
            LocalDate searchDate = LocalDate.parse(scanner.nextLine());
            boolean found = false;
            for (Event e : events) {
                if (e.getDate().equals(searchDate)) {
                    System.out.println(e);
                    found = true;
                }
            }
            if (!found) System.out.println("ამ თარიღზე ივენთები არ არის. 😕");
        } catch (DateTimeParseException e) {
            System.out.println("არასწორი ფორმატი.👊");
        }
    }

    private static void changeStatus() {
        showAllEvents();
        if (events.isEmpty()) return;

        System.out.print("აირჩიეთ ივენთის ნომერი დასასრულებლად: 💭");
        try {
            int index = Integer.parseInt(scanner.nextLine()) - 1;

            if (index >= 0 && index < events.size()) {

                events.get(index).setDone(true);


                System.out.print("სტატუსი ახლდება..... 🔃");
                Thread.sleep(500);



                System.out.println("განახლებული ივენთი: " + events.get(index));

            } else {
                System.out.println("არასწორი ნომერი.");
            }
        } catch (InterruptedException e) {
            System.out.println("პაუზა შეწყდა.");
        } catch (NumberFormatException e) {
            System.out.println("შეიყვანეთ ვალიდური ციფრი... 🔢");
        }
    }
    private static void showAllEvents() {
        if (events.isEmpty()) {
            System.out.println("კალენდარი ცარიელია....😟 ");
            return;
        }

        try {
            System.out.print("მონაცემები სორტირდება და იტვირთება... 🔃");
            for (int i = 0; i < 3; i++) {
                Thread.sleep(500);
                System.out.print(".");
            }
            System.out.println();
        } catch (InterruptedException e) {
            System.out.println("შეფერხება მოხდა ჩატვირთვისას.... 💥");
        }

        Collections.sort(events);

        System.out.println("\n=== ყველა ივენთი (თარიღით სორტირებული) ===");
        for (int i = 0; i < events.size(); i++) {
            System.out.println((i + 1) + ". " + events.get(i));
        }
    }
}