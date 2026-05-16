
function count_frequency(){
    var num = parseInt(prompt("Enter the Number : "));
    num = num+""
    num = num.split("")
    console.log(num)
    var store = {}
    for(x in num){
        var count = 0
         for(y in num){
            if(num[x]==num[y]){
                count++
            }
            
        }
        store[num[x]] = count
    }
    var str = JSON.stringify(store);
    // document.write(str)
    document.getElementById("result").innerHTML = str;
}

