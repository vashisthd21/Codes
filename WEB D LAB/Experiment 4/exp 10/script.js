function compareIntegers()
{
    var num1=parseInt(prompt("Enter first integer:"))
    var num2=parseInt(prompt("Enter second integer:"))
    if(num1>num2)
    {
        document.getElementById("result").innerHTML = "<h1>"+num1+ " is greater than " + num2+ "</h1>";
    }
    else if(num2>num1)
    {
        document.getElementById("result").innerHTML = "<h1>" + num2+ " is greater than " + num1 + "</h1>";

    }
    else
    {
        document.getElementById("result").innerHTML = "<h1>Both integers are equal.</h1>";
    }
}
document.getElementById("para").textContent = "HEllo Hello HEllo "