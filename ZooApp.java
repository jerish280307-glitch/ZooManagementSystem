import java.util.*;
import java.awt.*;
import java.awt.event.*;

class Zoo {
    String name;
    String location;
    String openingHours;

    public Zoo(String name, String location, String openingHours) {
        this.name = name;
        this.location = location;
        this.openingHours = openingHours;
    }

    public void zooInfo() {
        System.out.println("\n===== Welcome to " + name + " =====");
        System.out.println("Location : " + location);
        System.out.println("Opening Hours 🕰️: " + openingHours);
        System.out.println("==================================\n");
    }
}

class Animal {
    String name;
    String species;
    String emoji;
    String sound;

    Animal(String name, String species, String emoji, String sound) {
        this.name = name;
        this.species = species;
        this.emoji = emoji;
        this.sound = sound;
    }

    void showDetails() {
        System.out.println("🐾 Animal Name: " + emoji + " " + name);
        System.out.println("🔬 Species: " + species);
        System.out.println("🎤 Sound: " + sound);
        System.out.println();
    }
}

class FeedingSchedule {
    String animalName, foodType, feedingTime;

    FeedingSchedule(String name, String food, String time) {
        animalName = name;
        foodType = food;
        feedingTime = time;
    }

    void display() {
        System.out.println("Animal: " + animalName);
        System.out.println("Food: " + foodType);
        System.out.println("Feeding Time: " + feedingTime + "\n");
    }
}

class feeding{
    Scanner sc = new Scanner(System.in);
    ArrayList<FeedingSchedule> schedules = new ArrayList<>();

    void run() {
        while (true) {
            showMenu();
            int choice = getChoice();
            if (choice == 1) addSchedule();
            else if (choice == 2) showLast();
            else if (choice == 3) showAll();
            else if (choice == 4) break;
            else System.out.println("Invalid choice.\n");
        }
        System.out.println("Goodbye!");
    }

    void showMenu() {
        System.out.println("--- Zoo Feeding Schedule ---");
        System.out.println("1. Add Schedule\n2. Show Last\n3. Show All\n4. Exit");
        System.out.print("Choice: ");
    }

    int getChoice() {
        int choice = -1;
        try { choice = sc.nextInt(); } catch (Exception e) {}
        sc.nextLine(); // clear buffer
        return choice;
    }

    void addSchedule() {
        // Default animal ID or Name
        String defaultAnimalName = "Lion";
        System.out.print("Animal Name (default: Lion): ");
        String name = sc.nextLine();
        if (name.isEmpty()) {
            name = defaultAnimalName;
        }
        System.out.print("Food Type: ");
        String food = sc.nextLine();
        System.out.print("Feeding Time: ");
        String time = sc.nextLine();
        schedules.add(new FeedingSchedule(name, food, time));
        System.out.println("Schedule added!\n");
    }

    void showLast() {
        if (schedules.isEmpty()) System.out.println("No schedule found.\n");
        else {
            System.out.println("\n--- Last Feeding Schedule ---");
            schedules.get(schedules.size() - 1).display();
        }
    }

    void showAll() {
        if (schedules.isEmpty()) System.out.println("No schedules available.\n");
        else {
            System.out.println("\n--- All Feeding Schedules ---");
            for (int i = 0; i < schedules.size(); i++) {
                System.out.println("Schedule " + (i + 1) + ":");
                schedules.get(i).display();
            }
        }
    }
}

class AnimalHealthRecord {
    String animalID;
    String species;
    String healthStatus;
    String lastCheckupDate;

    public AnimalHealthRecord(Scanner input) {
        System.out.println("🐾 Please enter animal details below:");

        System.out.print("🆔 Enter Animal ID: ");
        animalID = input.nextLine();

        System.out.print("🦓 Enter Species: ");
        species = input.nextLine();

        System.out.print("❤️ Enter Health Status: ");
        healthStatus = input.nextLine();

        System.out.print("📅 Enter Last Checkup Date (e.g., 2025-04-13): ");
        lastCheckupDate = input.nextLine();
    }

    public void showRecord() {
        System.out.println("\n📋 Animal Health Record:");
        System.out.println("🔹------------------------------🔹");
        System.out.println("🆔 Animal ID        : " + animalID);
        System.out.println("🦓 Species          : " + species);
        System.out.println("❤️ Health Status    : " + healthStatus);
        System.out.println("📅 Last Checkup Date : " + lastCheckupDate);
        System.out.println("🔹------------------------------🔹");
    }
}

class TICKET implements ActionListener {
    Frame f;
    TextField t1, t2, result;
    Button addBtn;

    public TICKET() {
        f = new Frame("🌿🎟️ TICKET MANAGEMENT SYSTEM 🎟️🌿");
        f.setLayout(new FlowLayout());
        f.setSize(400, 200);

        f.add(new Label("🧔‍♂️Adults (₹150)"));
        t1 = new TextField(30);
        f.add(t1);

        f.add(new Label("🧒 Kids (₹100)"));
        t2 = new TextField(30);
        f.add(t2);

        addBtn = new Button("💰 Calculate Total");
        f.add(addBtn);

        f.add(new Label("📊 Total Amount:"));
        result = new TextField(20);
        result.setEditable(false);
        f.add(result);

        addBtn.addActionListener(this);

        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double num1 = Double.parseDouble(t1.getText());
            double num2 = Double.parseDouble(t2.getText());
            double total = (num1 * 150) + (num2 * 100);
            result.setText("₹" + total + " 🧾");
            System.out.println("👨‍👩‍👧 Ticket Summary 🎫");
            System.out.println("🧔‍♂️ Adults: " + (int)num1 + " x ₹150");
            System.out.println("🧒 Kids:   " + (int)num2 + " x ₹100");
            System.out.println("💵 Total Amount: ₹" + total + " ✅");
            System.out.println("🧾 Thank you for using the system! 🌟");
        } catch (Exception ex) {
            System.out.println("❌ Invalid input. Please enter numbers only.");
        }
    }
}

public class ZooApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Zoo myZoo = new Zoo("🌿RAMACHANDRA ZOOLOGICAL PARK🍄", "PORUR, CHENNAI", "9:00 AM - 6:00 PM");
        Animal[] animals = {
                new Animal("Dog", "Canis lupus familiaris", "🐶", "Woof! 🐾"),
                new Animal("Lion", "Panthera leo", "🦁", "Roarrr! 👑"),
                new Animal("Zebra", "Equus quagga", "🦓", "Neigh! 🌾"),
                new Animal("Hippo", "Hippopotamus amphibius", "🦛", "Grunt! 🌊"),
                new Animal("Elephant", "Loxodonta africana", "🐘", "Trumpet! 🎺"),
                new Animal("Eagle", "Aquila chrysaetos", "🦅", "Screech! ☁️"),
                new Animal("Parrot", "Psittaciformes", "🦜", "Hello! 🗣️"),
                new Animal("Snake", "Serpentes", "🐍", "Sssss! 🐍"),
                new Animal("Turtle", "Testudines", "🐢", "Crawl... 🐢"),
                new Animal("Fox", "Vulpes vulpes", "🦊", "Yip! 🌲")
        };

        boolean running = true;
        AnimalHealthRecord animal = null;  // Declare animal here to be accessible in all cases

        while (running) {
            System.out.println("\n--- Zoo Management System ---");
            System.out.println("1. Zoo Information");
            System.out.println("2. Animal Details");
            System.out.println("3. Animal Feeding Schedule");
            System.out.println("4. Animal Health Record");
            System.out.println("5. Ticket Management");
            System.out.println("6. Display All");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    myZoo.zooInfo();
                    break;

                case 2:
                    for (Animal a : animals) {
                        a.showDetails();
                    }
                    break;

                case 3:
                    new feeding().run();
                    break;

                case 4:
                    animal = new AnimalHealthRecord(sc);  // Now animal is initialized here
                    System.out.println("\n✅ Record successfully saved. Thank you! ✨");
                    break;

                case 5:
                    new TICKET();
                    break;

                case 6:
                    myZoo.zooInfo();

                    for (Animal a : animals) {
                        a.showDetails();
                    }

                    feedingobj.showAll(); // Display feeding schedules

                    if (animal != null) {
                        animal.showRecord();  // Show health record if available
                    } else {
                        System.out.println("⚠️ No health record available. Please add it first.");
                    }

                    // Ticket details input and summary:
                    try {
                        System.out.print("Enter number of Adults: ");
                        int adults = sc.nextInt();
                        System.out.print("Enter number of Kids: ");
                        int kids = sc.nextInt();
                        double total = (adults * 150) + (kids * 100);

                        System.out.println("\n👨‍👩‍👧 Ticket Summary 🎫");
                        System.out.println("🧔‍♂️ Adults: " + adults + " x ₹150");
                        System.out.println("🧒 Kids:   " + kids + " x ₹100");
                        System.out.println("💵 Total Amount: ₹" + total + " ✅");
                        System.out.println("🧾 Thank you for using the system! 🌟");

                    } catch (Exception e) {
                        System.out.println("❌ Invalid input for ticket count.");
                        sc.nextLine(); // Clear buffer
                    }

                    new TICKET(); // Also open GUI
                    break;

                case 7:
                    System.out.println("Exiting program...");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        sc.close();
    }
}
