console.log("Hello World");//test
class Car{
    constructor(brand, year){
        this.brand = brand;
        this.year = year;
    }
    displayInfo(){
        console.log(`Brand: ${this.brand}, Year: ${this.year}`)
    }
}
class Toyota extends Car{
    constructor(brand, year, plate){
        super(brand, year);
        this.plate = plate;
    }
      displayInfo(){
        console.log(`Brand: ${this.brand}, Year: ${this.year} with plate ${this.plate}`)
    }
 }

const car1 = new Toyota("Toyota", 2022, "AA5537" );
const car2 = new Toyota("Toyota", 2022);
car1.displayInfo();
car2.displayInfo();