function addusingwhile() {
    let arr = []
    let numberOfValues = parseInt(prompt("Enter the no. of values : "))
    let count = 0
    let sum = 0 
    while(count < numberOfValues){
        arr[count] = parseInt(prompt("Enter "+(count+1)+" integer number:"))
        sum+= arr[count]
        count++
    
    }
    document.getElementById("result").innerHTML = "<h2>Sum using while loop: " + sum + "</h2>";
}

function addusingfor() {
    let arr = []
    let numberOfValues = parseInt(prompt("Enter the no. of values : "))
    let sum = 0
    for(let i = 0;i < numberOfValues; i++){
        arr[i] = parseInt(prompt("Enter "+(i+1)+" integer number:"))
        sum += arr[i]
    }
    document.getElementById("result").innerHTML = "<h2>Sum using For loop: " + sum + "</h2>";
}