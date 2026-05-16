function validform() {
    var validpassword = document.getElementById("pass").value;
    var validusername = document.getElementById("username").value;
    validusername = validusername.trim();
    validpassword = validpassword.trim();

    if(validusername === ""){
        alert("Enter valid Username");
        document.getElementById("valid-pass").innerHTML = "Enter valid Username";
        return false;
    }
    if(validpassword.length <= 8 || validpassword.length >= 20){
        alert("Minimum 8 characters are required for a valid password ");
        document.getElementById("valid-pass").innerHTML = "Minimum 8 characters are required for a valid password ";
        return false;
    }
    else{
        alert("All login credentials are valid ");
        document.getElementById("valid-pass").innerHTML = "";
    }
}
