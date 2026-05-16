function validString(){
    var num = parseInt(prompt("Enter the Binary string: "));

    num = num +""
    var count = num.match(/[0]/g).length
    
    if(count % 2 == 0){
        document.getElementById("result").innerHTML = "String is Valid";
    }
    else{
        document.getElementById("result").innerHTML = "String is invalid";
    }
}