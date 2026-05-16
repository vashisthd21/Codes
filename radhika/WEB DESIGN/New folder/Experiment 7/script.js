let nameOfUser
let emailOfUser
let pass
let con_pass
function validRegistration() {
    nameOfUser = document.getElementById("username").value;
    emailOfUser = document.getElementById("emailused").value;
    pass = document.getElementById("pass").value;
    con_pass = document.getElementById("confirmPass").value;

    nameOfUser = nameOfUser.trim();
    emailOfUser = emailOfUser.trim();
    pass = pass.trim();
    con_pass = con_pass.trim();
    
    // Ordering of checking .... 1. username entered or not 2. email entered or not 3. password 8 se bda hona chaiye 
    if(nameOfUser == ""){
        alert("Please input a username .");
        return false; // autentication failed for username 
    }

    if(emailOfUser == ""){
        alert("Please input a email address");
        return false; // autentication failed for email id 

    }
    if(pass.length < 8 ){
        alert("Password length must be 8 or greater than 8 .");
        return false;
    }
    if(pass == ""){
        alert("Please input a password of character,digits & special characters .");
        return false; // autentication failed for password
    }

    if(pass !== con_pass){
        alert("Password don't match with confirm password . please try again !!! ");
        return false;   // autentication failed bcoz pass and confirm password are not matched 
    
    }


    alert("Registration success!!!")
    return true;
}
let username
let password
function loginvalidation() {
    
    username = document.getElementById("loginusername").value;
    password = document.getElementById("loginpassword").value;
    username = username.trim();
    password = password.trim();
    if(username == ""){
        alert("Please input a username .");
        return false; // autentication failed for username 
    }
    if(password == ""){
        alert("Please input a password of character,digits & special characters .");
        return false; // autentication failed for password
    }
    if((nameOfUser === username) ){
        if(passOfUser === password){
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