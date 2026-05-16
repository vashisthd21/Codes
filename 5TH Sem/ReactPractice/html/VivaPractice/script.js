const para = document.getElementById("paragraph");
const list = document.getElementById("resultList");
para.addEventListener("input", extract);
const reg = /\b[a-z]+[A-Z][a-zA-Z]*\b/g;
function extract(){
    const text = para.value.trim();
    console.log(text);
    const newList = text.match(reg);
    console.log(newList);
    list.textContent = "";
    for(let val of newList){
        const li = document.createElement('li');
        li.textContent = val;
        list.appendChild(li);
    }
}

// Use useReducer task is to make a todo list using useReducer only it must contain a textbox with add button 
// after add button information will be displayed in the table 
// the first column of the table is serial number 2nd column is task added 3rd column is edit button 4th column is complete
// or delete button