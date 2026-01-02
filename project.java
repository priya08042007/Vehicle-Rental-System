package Vehicle_Rental_System;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

class Customer {
    String name;
    String address;
    String DOB;
    long id;
    int twoWheelerRentTime = 0;
    int fourWheelerRentTime = 0;
    long twoWheelerRent = 0;
    long fourWheelerRent = 0;

    Customer() {

    }

    Customer(String name, String address, String DOB, long id) {
        this.name = name;
        this.address = address;
        this.DOB = DOB;
        this.id = id;
    }

    void customerRegistration(ArrayList<Customer> customers) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the Name of the Customer: ");
            this.name = sc.nextLine();

            System.out.println("Enter the address of the Customer...");
            System.out.print("Enter apartment name: ");
            String apartName = sc.nextLine();
            System.out.print("Enter road name: ");
            String roadName = sc.nextLine();
            System.out.print("Enter city name: ");
            String cityName = sc.nextLine();
            this.address = apartName + " Apartment, " + roadName + " Road, " + cityName;

            System.out.print("Enter date of birth (dd mm yyyy): ");
            int day = sc.nextInt();
            int month = sc.nextInt();
            int year = sc.nextInt();
            sc.nextLine();
            this.DOB = day + "/" + month + "/" + year;

            System.out.print("Enter the ID of the customer : ");
            this.id = sc.nextLong();

            customers.add(this);
            System.out.println("Successfully added customer to the list.\n");
        } catch (InputMismatchException e) {
            System.out.println("Error : input type is mismatched");
        }
    }

    void Display(ArrayList<Customer> customers) {
        for (int i = 0; i < customers.size(); i++) {
            System.out.print("Name of customer : " + customers.get(i).name + "\n");
            System.out.print("Date of Birth of Customer : " + customers.get(i).DOB + "\n");
            System.out.print("Customer ID: " + customers.get(i).id + "\n");
            System.out.print("Address of Customer : " + customers.get(i).address + "\n");
        }
    }

    void searchCustomer(ArrayList<Customer> customers) {
        Scanner sc = new Scanner(System.in);
        long ID = 0;
        try {
            System.out.print("Enter the cutomer's ID to search : ");
            ID = sc.nextLong();
        } catch (InputMismatchException e) {
            System.out.print("Error : input type is mismatched\n");
        }
        int found = 0;
        for (int i = 0; i < customers.size(); i++) {
            if (ID == customers.get(i).id) {
                found = 1;
                System.out.print("Name of customer : " + customers.get(i).name + "\n");
                System.out.print("Date of Birth of Customer : " + customers.get(i).DOB + "\n");
                System.out.print("Customer ID : " + customers.get(i).id + "\n");
                System.out.print("Address of Customer : " + customers.get(i).address + "\n");
                break;
            }
        }
        if (found == 0) {
            System.out.println("Customer is not found!!");
        }
    }

    void RentalHistory(ArrayList<Customer>customers){ 
        Scanner sc = new Scanner(System.in); 
        int id =0; 
 
        try{ 
            System.out.print("Enter ID of the Customer : "); 
            id = sc.nextInt(); 
        }catch(InputMismatchException e){ 
            System.out.println("Error : input type is mismatched\n"); 
        } 
 
        for(int i=0;i<customers.size();i++){ 
           if(id == customers.get(i).id){ 
            System.out.print("Name of Customer : "+customers.get(i).name+"\n"); 
            System.out.print("Number of times Customer Rented two wheeler : "+customers.get(i).twoWheelerRentTime+"\n"); 
            System.out.print("Bill paid by customer for renting two Wheeler : "+customers.get(i).twoWheelerRent+"\n"); 
            System.out.print("Number of times Customer Rented Four Wheeler : "+customers.get(i).fourWheelerRentTime+"\n"); 
            System.out.print("Bill paid Customer for renting Four wheeler : "+customers.get(i).fourWheelerRent+"\n"); 
            System.out.print("Total Bill paid by Customer : "+(customers.get(i).twoWheelerRent+customers.get(i).fourWheelerRent)+"\n"); 
           } 
        } 
    }
}

class Vehicle {
    String model;
    String fuelType;
    int number;
    boolean isRented = false;
    boolean isFound = false;
    int history = 0;

    Vehicle() {
    }

    Vehicle(String model, String fuelType, int number) {
        this.model = model;
        this.fuelType = fuelType;
        this.number = number;
    }

    int rentToCustomer() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter number of hours to rent: ");
            int hours = sc.nextInt();
            return hours;
        } catch (InputMismatchException e) {
            System.out.println("Error : input type is mismatched\n");
        }
        int hours = sc.nextInt();
        return hours;
    }

    void 
vehicleRegistration(ArrayList<Customer>customers,ArrayList<FourWheeler>fourWheelers,ArrayList<TwoWheeler>twoWheelers){ 
    
        Scanner sc = new Scanner(System.in); 
        try{ 
        System.out.print("Enter the id of the Customer : "); 
        int id = sc.nextInt(); 
        for(int i=0;i<customers.size();i++){ 
            if(id == (customers.get(i).id)){ 
                history=i; 
                isFound=true; 
                System.out.print("Enter the model of Vehicle : "); 
                sc.nextLine(); 
                this.model = sc.nextLine(); 
            } 
        } 
        }catch(InputMismatchException e){ 
            System.out.println("Error : input type is mismatched\n"); 
        } 
        if(!isFound){ 
            System.out.print("Do the registration of the Customer..Customer is not found\n."); 
        } 
    } 
}

    class FourWheeler extends Vehicle {
        int capacity;

        FourWheeler() {
            super();
        }

        FourWheeler(String model, String fuelType, int number, int capacity) {
            super(model, fuelType, number);
            this.capacity = capacity;
        }

    void vehicleRegistration(ArrayList<Customer>customers,ArrayList<FourWheeler> fourWheeler,ArrayList<TwoWheeler>twoWheeler) { 
        try{ 
        System.out.println("Available Four Wheelers : "); 
        for(int i=0;i<twoWheeler.size();i++){ 
            System.out.print("Model of Four Wheeler : "+fourWheeler.get(i).model+"\n"); 
            System.out.print("Capacity of "+fourWheeler.get(i).model+": "+fourWheeler.get(i).capacity); 
        } 
        Scanner sc = new Scanner(System.in); 
        super.vehicleRegistration(customers,fourWheeler,twoWheeler); 
        System.out.print("Enter capacity of Four-Wheeler : "); 
        int capacity=sc.nextInt(); 
        }catch(InputMismatchException e){ 
            System.out.println("Error : input type is mismatched\n"); 
        } 
        int found = 0; 
        int idx=0; 
        for (int i = 0; i < fourWheeler.size(); i++) { 
            if(isFound == true){ 
                if (model.equalsIgnoreCase(fourWheeler.get(i).model)  && 
capacity<=fourWheeler.get(i).capacity && 
fuelType.equalsIgnoreCase(fourWheeler.get(i).fuelType) && fourWheeler.get(i).isRented == 
false) { 
                    found = 1; 
                    idx=i;  
                    break; 
                } 
            } 
        } 
 
        if(isFound ==true){ 
            if (found!=0) { 
                System.out.println("Four-Wheeler is available proceed with payment.."); 
                fourWheeler.get(idx).isRented=true; 
                int hours = rentToCustomer(); 
                System.out.print("Your bill is : "+bill(hours)+"\n"); 
                double bill=bill(hours); 
                customers.get(history).fourWheelerRentTime++; 
                customers.get(history).fourWheelerRent += bill; 
                System.out.print("Number of Four Wheeler is : "+fourWheeler.get(idx).number+"\n"); 
            } else { 
                System.out.println("No four-wheeler is available."); 
            } 
        } 
    }

        double bill(int hours) {
            double rate = 50.0;
            return rate * hours;
        }

        void returnVehicle(ArrayList<FourWheeler> fourWheeler, ArrayList<Customer> customers) {
            Scanner sc = new Scanner(System.in);
            boolean found = false;
            try {
                System.out.print("Enter the number of Vehicle : ");
                int number = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error : input type is mismatched\n");
            }
            for (int i = 0; i < fourWheeler.size(); i++) {
                if (number == fourWheeler.get(i).number && fourWheeler.get(i).isRented == true) {
                    fourWheeler.get(i).isRented = false;
                    found = true;
                    System.out.println("Four Wheeler is successfully returned..\n");
                    break;
                }
            }
            if (!found) {
                System.out.print("Four Wheeler is not rented..\n");
            }
        }
    }

    class TwoWheeler extends Vehicle {

        TwoWheeler() {
            super();
        }

        TwoWheeler(String model, String fuelType, int number) {
            super(model, fuelType, number);
        }

    void 
vehicleRegistration(ArrayList<Customer>customers,ArrayList<FourWheeler>fourWheeler,ArrayList<TwoWheeler>twoWheeler) { 

        System.out.println("Available Two Wheelers : "); 
        for(int i=0;i<twoWheeler.size();i++){ 
            System.out.print("Model of Two Wheeler : "+twoWheeler.get(i).model+"\n"); 
        } 
 
       super.vehicleRegistration(customers,fourWheeler,twoWheeler); 
        boolean vehiclefound = false; 
        int idx=0; 
        for (int i = 0; i < twoWheeler.size(); i++) { 
            if(isFound == true){ 
                if (model.equalsIgnoreCase(twoWheeler.get(i).model) && 
fuelType.equalsIgnoreCase(twoWheeler.get(i).fuelType) && 
twoWheeler.get(i).isRented==false) { 
                    vehiclefound = true; 
                    idx=i; 
                    break; 
                } 
            } 
        } 
 
        if(isFound == true){ 
            if (vehiclefound) { 
                System.out.println("Vehicle is available proceed with the payment."); 
                twoWheeler.get(idx).isRented=true; 
                int hours = rentToCustomer(); 
                System.out.print("Your bill is : "+bill(hours)+"\n"); 
                double bill=bill(hours); 
                customers.get(history).twoWheelerRentTime++; 
                customers.get(history).twoWheelerRent += bill; 
                System.out.print("Number of two Wheeler is : "+twoWheeler.get(idx).number+"\n"); 
            } else { 
                System.out.println("No two-wheeler is available."); 
            } 
        } 
    }

        double bill(int hours) {
            double rate = 10.0;
            return rate * hours;
        }

        void returnVehicle(ArrayList<TwoWheeler> twoWheeler, ArrayList<Customer> customers) {
            Scanner sc = new Scanner(System.in);
            boolean found = false;
            try {
                System.out.print("Enter the number of Vehicle : ");
                int number = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error : input type is mismatched\n");
            }
            for (int i = 0; i < twoWheeler.size(); i++) {
                if (number == twoWheeler.get(i).number && twoWheeler.get(i).isRented == true) {
                    twoWheeler.get(i).isRented = false;
                    found = true;
                    System.out.println("Two Wheeler is successfully returned..\n");
                    break;
                }
            }
            if (!found) {
                System.out.println("Two Wheeler is not rented..\n");
            }
        }
    }

    class ConsoleColors {
        public static final String RESET = "\u001B[0m";
        public static final String RED = "\u001B[31m";
        public static final String BLUE = "\u001B[34m";

    }

    public class project {
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        TwoWheeler two = new TwoWheeler(); 
        FourWheeler four = new FourWheeler(); 
         
        ArrayList<Customer> customers = new ArrayList<>(); 
         
        ArrayList<TwoWheeler> twoWheeler = new ArrayList<>(); 
        twoWheeler.add(new TwoWheeler("Honda","Petrol",2735)); 
        twoWheeler.add(new TwoWheeler("Ola","No fuel",5512)); 
        twoWheeler.add(new TwoWheeler("Activa","Petrol",5655)); 
        twoWheeler.add(new TwoWheeler("Jupiter","Petrol",6332)); 
        twoWheeler.add(new TwoWheeler("Access","Petrol",8223)); 
        twoWheeler.add(new TwoWheeler("Splender","Petrol",8664)); 
        twoWheeler.add(new TwoWheeler("Chetak","No fuel",1223)); 
        twoWheeler.add(new TwoWheeler("Aviator","Petrol",9888)); 
        twoWheeler.add(new TwoWheeler("Pleasure","Petrol",4422)); 
        twoWheeler.add(new TwoWheeler("Apache","Petrol",7775)); 
 
        ArrayList<FourWheeler> fourWheeler = new ArrayList<>(); 
        fourWheeler.add(new FourWheeler("XUV","Petrol",2247,8)); 
        fourWheeler.add(new FourWheeler("Toyota","CNG",2057,6)); 
        fourWheeler.add(new FourWheeler("Creta","CNG",2238,8)); 
        fourWheeler.add(new FourWheeler("Rumion","Diesel",9876,10)); 
        fourWheeler.add(new FourWheeler("PunchEV","Diesel",2210,4)); 
        fourWheeler.add(new FourWheeler("Amaze","Diesel",9899,4)); 
        fourWheeler.add(new FourWheeler("Scorpio","Diesel",7667,6)); 
        fourWheeler.add(new FourWheeler("Skoda","Diesel",6556,5)); 
        fourWheeler.add(new FourWheeler("Thar","Diesel",5332,4)); 
        fourWheeler.add(new FourWheeler("Mercedes","CNG",8899,4)); 
 
        Customer C = new Customer(); 
         
        System.out.println(ConsoleColors.RED + "        !!!!!! WELCOME TO OUR VEHICLE RENTAL SYSTEM !!!!!!" + ConsoleColors.RESET); 
        int process=10; 
        do { 
            try{ 
            System.out.println(ConsoleColors.BLUE + "1. Register the customer"); 
            System.out.println("2. Rent the two-Wheeler"); 
            System.out.println("3. Rent the four-wheeler"); 
            System.out.println("4. Display the all information of the customers"); 
            System.out.println("5. Search the customer"); 
            System.out.println("6. Return the Two-Wheeler"); 
            System.out.println("7. Return the Four Wheeler"); 
            System.out.println("8. View the rental history of Customer"); 
            System.out.println("0. to exit the process" + ConsoleColors.RESET); 
            process = sc.nextInt(); 
            }catch(InputMismatchException e){ 
                System.out.print("Error : input type is mismatched\n"); 
            } 
            switch (process) { 
                case 1: 
                    C.customerRegistration(customers); 
                    break; 
                case 2: 
                    two.vehicleRegistration(customers,fourWheeler,twoWheeler); 
                    break; 
                case 3: 
                    four.vehicleRegistration(customers,fourWheeler,twoWheeler); 
                    break; 
                case 4 : 
                    C.Display(customers); 
                    break; 
                case 5 : 
                    C.searchCustomer(customers); 
                    break; 
                case 6 : 
                    two.returnVehicle(twoWheeler,customers); 
                    break; 
                case 7 : 
                    four.returnVehicle(fourWheeler,customers); 
                    break; 
                case 8 : 
                    C.RentalHistory(customers); 
                    break; 
                case 0: 
                    System.out.println("Thank you..Visit again."); 
                    break; 
                default: 
                    System.out.println("Please enter valid number."); 
            } 
        } while (process != 0); 
    }
}
