const btn = document.getElementById("btn");
const input=document.getElementById("inp");
const list=document.getElementById("list")
let liId = 1;

function add(){
    console.log("button clicked")
    const li=document.createElement("li");
    const button = document.createElement("button");
    button.textContent="Delete";
    li.textContent=input.value;
    if(li.textContent !== ""){
        console.log(li.textContent);
        input.value = "";
        list.setAttribute("id", liId++);
        button.setAttribute("id", liId++);
        list.appendChild(button);

        list.appendChild(li);
        li.setAttribute("style","display:flex;flex-direction:row;justify-content:space-between;width:200px");
    }
    
}

console.log("Js added")