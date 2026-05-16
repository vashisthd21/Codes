function extractWords(){
    const start = document.getElementById("input1").value;
    const end = document.getElementById("input2").value.trim();
    const text = document.getElementById("text").value.trim();
    const flag = document.getElementById("caseSensitive").checked ? "g" : "gi";
    const pattern = new RegExp("\\b" + start + "[a-zA-Z]*" + end + "\\b", flag);
    const patterns = text.match(pattern);
    console.log(patterns);
    const list = document.getElementById("resultList");
    list.textContent = "";
    for(let res in patterns){
        const res1 = document.createElement("li");
        res1.textContent = patterns[res];
        list.appendChild(res1);
    }
}
document.getElementById("text").addEventListener("input", extractWords);