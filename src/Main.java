import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Car
{
  private String id;
  private String model;
  private String brand;
  private double basePrice;
  private boolean isAvail;

    public Car(double basePrice,String id,String model,String brand)
    {
        this.basePrice = basePrice;
        this.id=id;
        this.brand=brand;
        this.model=model;
        this.isAvail=true;
    }

    public String getBrand() {
        return brand;
    }

    public String getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public double calculatePrice(int rentalDays) {
        return basePrice * rentalDays;
    }

    public boolean isAvailable() {
        return isAvail;
    }

    public void rent() {
        isAvail = false;
    }

    public void returnCar() {
        isAvail = true;
    }
}
class Customer
{
  private String name;
  private String id;

    public Customer(String name,String id)
    {
        this.name = name;
        this.id=id;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }
}
class Rental
{
    private Car car;
    private Customer customer;
    private int days;

    public Rental(Car car, Customer customer, int days) {
        this.car = car;
        this.customer = customer;
        this.days = days;
    }
    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDays() {
        return days;
    }
}
class CarRental
{
    private List<Car> cars;
    private List<Customer>customers;
    private List<Rental> rentals;
    public CarRental()
    {
        cars=new ArrayList<>();
        customers=new ArrayList<>();
        rentals= new ArrayList<>();
    }
    public void addCar(Car car)
    {
        cars.add(car);
    }
    public void addCustomer(Customer customer)
    {
        customers.add(customer);
    }
    public void rentCar(Car car, Customer customer, int days)
    {
        if(car.isAvailable())
        {
           car.rent();
           rentals.add(new Rental(car,customer,days));
        }
        else {
            System.out.println("Car is not Available for the rent");
        }
    }
    public void returnCar(Car car)
    {
        car.returnCar();
        Rental rentalToRemove=null;
        for( Rental rental : rentals)
        {
            if(rental.getCar()==car) {
                rentalToRemove = rental;
                break;

            }
        }
        if(rentalToRemove!=null)
        {
            rentals.remove(rentalToRemove);
        }
        else {
            System.out.println("Car was not rented");
        }
    }
    public void menu()
    {
        Scanner sc= new Scanner(System.in);
        while(true)
        {
            System.out.println("=============Welcome to Car Rental System==========");
            System.out.println("Press 1 : Rent a Car");
            System.out.println("Press 2 : Return a Car");
            System.out.println("Press 3 : Exit");
            int choice=sc.nextInt();
            sc.nextLine();
            if(choice ==1)
            {
                System.out.println("\n====Rent a Car=====\n");
                System.out.println("Enter Your Name  : ");
                String username=sc.nextLine();
                System.out.println("Avaiable Cars : ");
                for(Car car:cars)
                {
                   if(car.isAvailable())
                   {
                       System.out.println(" Car Id - " + car.getId() + "         "+"Car Model -" +car.getModel() + "       "+"Car Brand -" +car.getBrand());
                   }
                }
                System.out.println("Enter the Car Id you want to rent : ");
                String carid=sc.nextLine();
                System.out.println("Enter the Number of Days You want to rent a Car");
                int day=sc.nextInt();
                sc.nextLine();
                Customer newCus= new Customer(username ,"CUS"+ (customers.size()+1));
                addCustomer(newCus);

                Car selectedCar=null;
                for(Car carr:cars)
                {
                    if(carr.getId().equals(carid) && carr.isAvailable())
                    {
                        selectedCar=carr;
                        break;
                    }
                }
                if(selectedCar!=null)
                {
                    double totalPrice=selectedCar.calculatePrice(day);
                    System.out.println("=====Rental Information======");
                    System.out.println("Customer ID --" + newCus.getId());
                    System.out.println("Customer Name --" + newCus.getName());
                    System.out.println("Car : " +selectedCar.getModel() + "  "+selectedCar.getBrand());
                    System.out.println("Rental Days : " +day);
                    System.out.println("Total price : $%.2f\n"+totalPrice);
                    System.out.println("Confirm Rental (Y/N)");
                    String ans=sc.nextLine();
                    if(ans.equalsIgnoreCase("Y"))
                    {
                        rentCar(selectedCar,newCus,day);
                        System.out.println("Car Rented Successfully");
                    }
                    else {
                        System.out.println("\nRental Canceled");
                    }
                }
                else {
                    System.out.println("Invalid Car Selection or Car is not Avaiable for Rent.");
                }
            }
            else if(choice ==2)
            {
                System.out.println("====Return a Car====\n");
                System.out.println("Enter the  ID of the Car You Want to return : ");
                String id=sc.nextLine();

                Car carToReturn =null;
                for(Car car:cars)
                {
                    if(car.getId().equals(id) && !car.isAvailable())
                    {
                        carToReturn=car;
                        break;
                    }
                }
                if(carToReturn!=null)
                {
                    Customer customer=null;
                    for(Rental rent :rentals)
                    {
                        if(rent.getCar()==carToReturn)
                        {
                            customer=rent.getCustomer();
                            break;
                        }
                    }
                    if(customer!=null)
                    {
                        returnCar(carToReturn);
                        System.out.println("Car Returned Successfully by : "+customer.getName());
                    }
                    else {
                        System.out.println("Car was not rented or rental information is missing ");
                    }
                }else {
                    System.out.println("Invalid Car id or car is not rented");
                }
            }
            else if(choice==3) break;
            else {
                System.out.println("Inavlid Choice Please Enter a Valid Option");
            }
        }
        System.out.println("\nThank you for using the Car Rental System!");
    }
}
class Main
{
    public static void main(String[] args)
    {
        CarRental rentalSystem = new CarRental();
        Car car1 = new Car(60.0, "C001", "Camry","Toyota"); // Different base price per day for each car
        Car car2 = new Car(70.0 ,"C002","Accord","Honda" );
        Car car3 = new Car(150.0,"C003","Thar","Mahindra");
        rentalSystem.addCar(car1);
        rentalSystem.addCar(car2);
        rentalSystem.addCar(car3);

        rentalSystem.menu();
    }
}