package class_works;
interface Rentable{
    double calculateRent(int days);
    double  TAX_RATE = 0.05;


}
class Car implements Rentable{
    static  int totalVehiclesRented =0;
     @Override
   public double  calculateRent(int d){
         totalVehiclesRented++;

         return d* 1500;
   }
}
class Bike implements Rentable{

    @Override
    public double calculateRent(int d){
        Car.totalVehiclesRented++;
        return d*500;
    }
}
public class RentalTest {
    public static void main(String[] args) {
        Rentable  car = new Car();
        Rentable  bike = new Bike();
        double carRent = car.calculateRent(3);
        double bikeRent = bike.calculateRent(2);
        System.out.println("Car rent incl. tax: " + (carRent + carRent *
                Car.TAX_RATE));
        System.out.println("Bike rent incl. tax: " + (bikeRent + bikeRent *
                Bike.TAX_RATE));
        System.out.println("Total vehicles rented: " + Car.totalVehiclesRented);
    }
}







/*
========================================================
RENTABLE INTERFACE + POLYMORPHISM
========================================================

1. INTERFACE KYA KAR RAHA HAI?
--------------------------------------------------------
interface Rentable {
    double calculateRent(int days);
}

Rentable ek common contract hai.

Jo bhi class "implements Rentable" karegi,
usko calculateRent() method banana hi padega.

Example:

class Car implements Rentable
class Bike implements Rentable


2. calculateRent() MEIN public KYU?
--------------------------------------------------------
Interface ke methods automatically PUBLIC hote hain.

Ye:

    double calculateRent(int days);

internally:

    public abstract double calculateRent(int days);

ke jaisa hai.

Isliye implementation mein public lagana compulsory hai:

    public double calculateRent(int days)

Sirf:

    double calculateRent(int days)

likhne par error aayega because visibility kam ho rahi hai.


3. @Override KYA HAI?
--------------------------------------------------------
@Override batata hai ki hum parent/interface ke
existing method ko implement/override kar rahe hain.

IMPORTANT:
@Override ke baad semicolon nahi lagta.

Correct:
    @Override
    public double calculateRent(int days)

Wrong:
    @Override;


4. Rentable car = new Car() KA KYA MATLAB?
--------------------------------------------------------
Is line mein 2 cheezein hain:

    Rentable car = new Car();

LEFT SIDE:
    Rentable car
    -> reference type = Rentable

RIGHT SIDE:
    new Car()
    -> actual object = Car

Matlab:

    Rentable reference
          |
          ↓
      Car object

Car implements Rentable, isliye Car ko Rentable
reference se refer kar sakte hain.


5. car.calculateRent() KAISA CHALTA HAI?
--------------------------------------------------------
Agar:

    Rentable car = new Car();

phir:

    car.calculateRent(3);

Compiler pehle dekhta hai:

"Rentable interface mein calculateRent() hai?"

YES.

Isliye method call allowed hai.

Runtime par Java dekhta hai:

"car actually kis object ko point kar raha hai?"

Answer:

    Car

Isliye:

    Car.calculateRent(3)

execute hota hai.

Yahi RUNTIME POLYMORPHISM hai.


6. Bike KE CASE MEIN?
--------------------------------------------------------
    Rentable bike = new Bike();

    bike.calculateRent(3);

Reference type:
    Rentable

Actual object:
    Bike

Isliye runtime par:

    Bike.calculateRent(3)

execute hoga.


7. SAME METHOD CALL, DIFFERENT BEHAVIOUR
--------------------------------------------------------
    Rentable car = new Car();
    Rentable bike = new Bike();

    car.calculateRent(3);
    bike.calculateRent(3);

Dono mein method ka naam same:

    calculateRent()

Lekin actual object alag:

    car  -> Car
    bike -> Bike

Isliye implementation alag chalegi:

    Car.calculateRent()
    Bike.calculateRent()

This is POLYMORPHISM.


8. Car car = new Car() BHI VALID HAI
--------------------------------------------------------
Ye bhi valid hai:

    Car car = new Car();

Difference:

    Car car = new Car();
    -> Car-specific reference

    Rentable car = new Car();
    -> common interface reference

Rentable reference ka fayda:
different classes ko same common type se handle
kar sakte hain.

Example:

    Rentable[] vehicles = new Rentable[2];

    vehicles[0] = new Car();
    vehicles[1] = new Bike();

Ab dono ko same loop mein handle kar sakte hain.


9. TAX_RATE INTERFACE MEIN
--------------------------------------------------------
Agar interface mein likha:

    double TAX_RATE = 0.05;

to interface variables automatically:

    public static final

hote hain.

Matlab TAX_RATE ek constant hai.
Uski value change nahi kar sakte.


10. STATIC COUNTER
--------------------------------------------------------
Agar:

    static int totalVehiclesRented = 0;

hai, to ye class ke objects ke beech shared hota hai.

Car aur Bike dono rental calculate karein,
to same counter increase hona chahiye if the
question says "shared across all vehicles".

IMPORTANT:
Interface ka variable automatically final hota hai,
isliye mutable counter interface mein normal
static variable ki tarah nahi rakh sakte.

========================================================
MOST IMPORTANT MEMORY TRICK
========================================================

interface
    ↓
implements

interface method
    ↓
automatically public
    ↓
implementation mein public required

Rentable r = new Car();

    LEFT SIDE        RIGHT SIDE
    reference        actual object
    Rentable         Car

Method call:
    r.calculateRent()

Compile time:
    Rentable ka method check

Runtime:
    actual object dekho
    ↓
    Car.calculateRent()

This = Runtime Polymorphism
========================================================
*/