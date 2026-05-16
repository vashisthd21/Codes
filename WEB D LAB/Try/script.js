function comparename() {
    const name1 = prompt("Enter the name of person 1 : ");
    const name2 = prompt("Enter the name of person 2 : ");

    // Check if the numbers are equal
    if (name1=="Deepak"&&name2=="Deepak") {
      document.getElementById("result").innerHTML = "<h1>The Best Combination</h1>";
    } 
    // else if (num1 > num2) {
    //   document.getElementById("result").innerHTML = "<h1>" + num1 + " is greater than " + num2 + "</h1>";
    // }
     else {
      document.getElementById("result").innerHTML = "<h1>It May be better .</h1>";
    }
  }
