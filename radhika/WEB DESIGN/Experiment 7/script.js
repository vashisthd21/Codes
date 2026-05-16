var username 
var password
function registrationvalidation(){
    username = document.getElementById("username").value;
    password = document.getElementById("password").value;
    confirmpass = document.getElementById("conpassword").value;
    if(confirmpass !== password){
        document.getElementById("result").innerHTML = "<h3> Password and confirm password does not match </h3>";
    }
}

function loginvalidation() {
    var nameOfUser = document.getElementById("loginusername").value;
    var passOfUser = document.getElementById("loginpassword").value;
    if((nameOfUser == "vashisthd_21@gmail.com") ){
        if(passOfUser == "Deepak"){
            alert("Login details are matched !!!")
        }
        else{
            alert("Wrong Password !!! Please Try Again ")
        }
    }
    else{
        alert("No username aur email found !!!")
    }

}