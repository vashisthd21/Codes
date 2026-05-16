function me (){
    console.log("hello World")
}
me();
const t1 = performance.now()
let sum = 0;
function loop(){
    for(let i = 0;i<10000000;i++){
        sum += i;
    }
    console.log(sum);
}
loop();
const t2 = performance.now()
console.log(t2 - t1);