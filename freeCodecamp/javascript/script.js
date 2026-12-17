let name = "John Due"
let age = 37
let message = "Hello My name is " + name + " and I am " + age + " years old!"
alert(message)
console.log(message)


var total = 10
for (var num = 0; num < total; num++){
    console.log(num)
}

var names = ["tom", "john", "jangle", "mark", "due", "jonson"]
var total = names.length
for (var nam = 0; nam < total; nam = nam + 1){
    console.log(names[nam])
}

let bankBalance = 500;

function makeTransction(priceOfSale){
    if (priceOfSale <= bankBalance){
        console.log("Purchase Successful")
    }else{
        console.log("Insufficient balance")
    }
}

console.log(bankBalance)
makeTransction(400)

console.log(bankBalance)
makeTransction(4000)

console.log(bankBalance)
makeTransction(10)

let Transaction = function(priceOfSale){
    if (priceOfSale <= bankBalance){
        console.log("\nPurchase successfull")
    }else{
        console.log("\nInsufficient balance.")
    }
}

let printCustomerName = function(first, last){
    console.log("First Name: " + first + "\nLast Name: " + last)
}

let applyForCredit = function(creditScore){
    if (creditScore > 2000){
        console.log("You can apply for credit")
    }else{
        console.log("Service not available for you.")
    }
}

let bankOperation = []
bankOperation.push(Transaction(1000))
bankOperation.push(printCustomerName("John", "Due"))
bankOperation.push(applyForCredit(18000))




function area(length, width){
    return length * width
}
var rectangle = [];
rectangle.push(area(12,34));
rectangle.push(area(36,34));
rectangle.push(area(12,14));
rectangle.push(area(2,34));
console.log(rectangle)


this.car = "Hondo civic with ugly spoiler"
var marksGarage = {
    car : "Aston Martin",
    getCar : function(){
        return this.car
    }
}
console.log(marksGarage.getCar());
var storeGetCarForLater = marksGarage.getCar;
console.log(storeGetCarForLater)