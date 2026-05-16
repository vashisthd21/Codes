document.addEventListener('DOMContentLoaded', () => {
    const display = document.getElementById('display');
    const buttons = document.querySelectorAll('.btn');
    let displayValue = '';
    let operator = '';
    let firstValue = '';
    let secondValue = '';

    buttons.forEach(button => {
        button.addEventListener('click', (e) => {
            const value = e.target.getAttribute('data-value');
            
            if (value >= '0' && value <= '9' || value === '.') {
                displayValue += value;
                display.innerText = displayValue;
            }
            //  else if (value === 'C') {
            //     displayValue = '';
            //     operator = '';
            //     firstValue = '';
            //     secondValue = '';
            //     display.innerText = '0' ;
            // } 
            else if (value === '=') {
                secondValue = displayValue;
                displayValue = operate(firstValue, secondValue, operator);
                display.innerText = displayValue;
                firstValue = displayValue;
                secondValue = '';
                operator = '';
            } else if(value === '+' || value === '-' || value === '/' || value === '*' ){
                operator = value;
                firstValue = displayValue;
                displayValue = '';
            }
            else{
                displayValue = '';
                operator = '';
                firstValue = '';
                secondValue = '';
                display.innerText = '0' ;
            }
        });
    });

    function operate(first, second, operator) {
        first = parseFloat(first);
        second = parseFloat(second);
        switch (operator) {
            case '+':
                return first + second;
            case '-':
                return first - second;
            case '*':
                return first * second;
            case '/':
                return first / second;
            default:
                return second;
        }
    }
});
