const first = document.getElementById('first');
const second = document.getElementById('second');
const resultBox = document.getElementById('result');

function calculate(operator) {
    const num1 = parseFloat(first.value);
    const num2 = parseFloat(second.value);

    if (isNaN(num1) || isNaN(num2)) {
        resultBox.textContent = 'Please enter valid numbers.';
        resultBox.style.display = 'block';
        return;
    }

    let result;
    switch (operator) {
        case 'add':
            result = num1 + num2;
            break;
        case 'subtract':
            result = num1 - num2;
            break;
        case 'multiply':
            result = num1 * num2;
            break;
        case 'divide':
            if (num2 === 0) {
                resultBox.textContent = 'Cannot divide by zero.';
                resultBox.style.display = 'block';
                return;
            }
            result = num1 / num2;
            break;
    }

    resultBox.textContent = `Result: ${result}`;
    resultBox.style.display = 'block';
}

document.getElementById('add').onclick = () => calculate('add');
document.getElementById('subtract').onclick = () => calculate('subtract');
document.getElementById('multiply').onclick = () => calculate('multiply');
document.getElementById('divide').onclick = () => calculate('divide');


