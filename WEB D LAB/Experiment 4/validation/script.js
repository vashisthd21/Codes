function validation()
    {
        const name=document.getElementById("name").value;
        
        const address=document.getElementById("address").value;
        const email=document.getElementById("email").value;
        const password=document.getElementById("password").value;
        const course=document.getElementById("course").value;
        // const clgname=document.getElementById("clgname").value;
        const agree=document.getElementById("agree").checked;

        const nameError=document.getElementById("name-error");
        const addressError=document.getElementById("address-error");
        const emailError=document.getElementById("email-error");
        const passwordError=document.getElementById("password-error");
        const courseError=document.getElementById("course-error");
        // const clgnameError=document.getElementById("clgname-error");
        const agreeError=document.getElementById("agree-error");

        nameError.textContent="";
        addressError.textContent="";
        emailError.textContent="";
        passwordError.textContent="";
        courseError.textContent="";
        // clgnameError.textContent="";
        agreeError.textContent="";

        let valid=true
        if(name==="" || /\d/.test(name))
        {
            nameError.textContent="Please enter a valid name.";
            valid=false;
        }
        if(address==="")
        {
            addressError.textContent="Please enter a valid address.";
            valid=false;
        }
        if(email==="" || !email.includes("@"))
        {
            emailError.textContent="Please enter a valid email.";
            valid=false;
        }
        if(password==="" || password.length<6)
        {
            passwordError.textContent="Please enter a valid password.";
            valid=false;
        }
        if(course==="")
        {
            courseError.textContent="Please select a valid course.";
            valid=false;
        }
        // if(clgname==="")
        // {
        //     clgnameError.textContent="Please enter your college name."
        //     valid=false;
        // }
        if(!agree)
        {
            agreeError.textContent="Please agree to the above conditions."
            valid=false;
        }
        return valid;
    }