// function sort_str(str) {
//     str = str.split("");
//     console.log(str);
//     str = str.sort();
//     str = str.join("");
//     return str;
// }
// var str = "webmaster"
// var str1 = sort_str(str);
// console.log(str1)


// const word_dict = {
// }
// var str = "Web Development Tutorial"
// function max_len(str){
//     str = str.split(" ");
//     console.log(str);
//     var max =0;
//     var large_word = "";
//     for (x in str){
//         var count = 0;
//         count = str[x].length ;
//         if(count > max){
//             max = count;
//             large_word = str[x];
//         }

//         word_dict[str[x]]= count;
//     }
//     console.log(word_dict);
//     console.log(large_word);
// }

// max_len(str);

// var str = "The quick brown fox";
// function is_vowel(x){
//     if(x=='a'|| x=='e'||x=='i'||x=='o'||x=='u'){
//         return true;
//     }
    
//     return false;
// }
// function count_vowel(str){
//     var count = 0;
//     for(x in str){
//         if(is_vowel(str[x])){
//             count++
//         }
//     }
//     return count;
// }
// var count = count_vowel(str);
// console.log(count)

// sample = [1,2,3,4,5,6,7,8,9,100]
// function min_max(arr){
//     var min = arr[0]
//     var max = arr[0]

// for(x in arr){
//     if(arr[x] > max ){
//         max = arr[x]
//     }
//     if(arr[x] < min){
//         min = arr[x]
//     }
// }
// console.log("Max value is : ",max);
// console.log("Min value is : ",min);

// }
// min_max(sample);

// function isPerfect(num) {
//     var sum = 0;
//     for (var i = 1; i <= num / 2; i++) {
//         if (num % i === 0) {
//             sum += i;
//         }
//     }
//     if (sum === num && num !== 0) {
//         console.log(num + " is a perfect number.");
//     } else {
//         console.log(num + " is not a perfect number.");
//     }
// }


// isPerfect(6); // Output: 6 is a perfect number.

// function isPerfect(num){
//     var div = 2
//     var count = 1 
//     var sum = 1
//        while(num>0){
//         if(num % div == 0){
//             sum += div
//             count++
//             num = num/count
//         }
//         else{
//             div++
//         }
//     }
//     if(sum == num){
//         console.log("yes")
//     }
//     else{
//         console.log("no")
//     }
// }
// isPerfect(6)

// function validateDateOfBirth(dateString) {
//     // Regular expression for date of birth in the format MM/DD/YYYY
//     var regex = /^\d{2}\/\d{2}\/\d{4}$/;

//     // Check if the dateString matches the regex
//     if (regex.test(dateString)) {
//         // Further validation of the date
//         var parts = dateString.split("/");
//         var day = parseInt(parts[1], 10);
//         var month = parseInt(parts[0], 10);
//         var year = parseInt(parts[2], 10);

//         // Create a Date object and check if it's a valid date
//         var dob = new Date(year, month - 1, day);
//         if (dob.getFullYear() === year && dob.getMonth() === month - 1 && dob.getDate() === day) {
//             // Date is valid
//             return true;
//         }
//     }

//     // Date is not valid
//     return false;
// }

// // Example usage
// console.log(validateDateOfBirth("12/31/2000")); // Output: true
// console.log(validateDateOfBirth("02/29/2001")); // Output: false (invalid date)
// console.log(validateDateOfBirth("13/31/2000")); // Output: false (invalid format)


// class Person{
//     constructor(name,age,country){
//         this.name = name 
//         this.age = age 
//         this.country = country
//     }
//     display(){
//         console.log("Name is : ",this.name)
//         console.log("Age is : ",this.age)
//         console.log("Country is : ",this.country)
        
//     }
// }
// const person1 = new Person("Deepak",20,"India")
// const person2 =new Person("Radhika",19,"America")
// person1.display()
// person2.display()

/*Write a JavaScript program to create a class called 'Rectangle' with properties 
for width and height. 
Include two methods to calculate rectangle area and perimeter. 
Create an instance of the 'Rectangle' class and calculate its area and perimeter.*/

// class Rectangle{
//     constructor(height,width){
//         this.height = height
//         this.width = width
//     }
//     area(){
//         return this.height*this.width
//     }
//     perimeter(){
//         return 2*(this.height + this.width)

//     }
// }
// const fig1 = new Rectangle(10,20)
// const area = fig1.area()
// const perimeter = fig1.perimeter()
// console.log("Area is : ",area)
// console.log("Perimeter is : ",perimeter)


// class Vehicle{
//     constructor(name,model,year){
//         this.name = name
//         this.model = model
//         this.year = year
//     }
//     display(){
//         console.log("Vehicle name is : ",this.name)
//         console.log("Vehicle Model is : ",this.model)
//         console.log("Vehicle Year is : ",this.year)
//     }
// }
// class Car extends Vehicle{
//     constructor(name,model,year,noOfDoors){
//         super(name,model,year)
//         this.noOfDoors = noOfDoors
//     }
//     display(){
//         super.display()
//         console.log("Door in vehicle are : ",this.noOfDoors)
//     }
// }
// const car1 = new Vehicle("Audi","X-8",2020)
// car1.display()
// const car2 = new Car("Hyundai","Xcent",2019,4)
// car2.display()

// var num = 5+"2"+3
// console.log(num)
// console.log(typeof(num))

// function validateDateOfBirth(dateString) {
//     // Regular expression for date of birth in the format MM/DD/YYYY
//     var regex = /^\d{2}\/\d{2}\/\d{4}$/;

//     // Check if the dateString matches the regex
//     if (regex.test(dateString)) {
//         // Further validation of the date
//         var parts = dateString.split("/");
//         var day = parseInt(parts[0], 10);
//         var month = parseInt(parts[1], 10);
//         var year = parseInt(parts[2], 10);

//         // Create a Date object and check if it's a valid date
//         var dob = new Date(year, month - 1, day);
//         if (dob.getFullYear() === year && dob.getMonth() === month - 1 && dob.getDate() === day) {
//             // Date is valid
//             return true;
//         }
//     }

//     // Date is not valid
//     return false;
// }

// // Example usage
// console.log(validateDateOfBirth("31/12/2000")); // Output: true
// console.log(validateDateOfBirth("29/02/2001")); // Output: false (invalid date)
// console.log(validateDateOfBirth("31/13/2000")); // Output: false (invalid format)

// var inputString = "abcd.abcd.abcd.abcd";
// var parts = inputString.split(".");
// // var regex = /4[d]/gi
// // Filter out empty strings and whitespace-only strings
// for (x in parts){
//     if(x.match(/d{4}/gi))
//     {
//         console.log("true")
//     }
//     else{
//         console.log("false")
//     }
// }

// // Print each part

var regex = /^[d]{4}\.[d]{4}\.[d]{4}$/;
var str = "dddd.dddd.dddd";

if (regex.test(str)) {
    console.log("The string matches the pattern.");
} else {
    console.log("The string does not match the pattern.");
}
