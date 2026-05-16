const first = document.getElementById('first');
const second = document.getElementById('second');
const resultBox = document.getElementById('result');
const container = document.querySelector('.container');

// Create the bubble div once and append to body
const resultBubble = document.createElement('div');
resultBubble.classList.add('result-bubble');
document.body.appendChild(resultBubble);

function showResultBubble(text) {
    resultBubble.textContent = text;
    resultBubble.classList.add('show');
}

function hideResultBubble() {
    resultBubble.classList.remove('show');
}

function calculate(operator) {
    const num1 = parseFloat(first.value);
    const num2 = parseFloat(second.value);

    if (isNaN(num1) || isNaN(num2)) {
        showResultBubble('Please enter valid numbers.');
        return;
    }

    if (operator === 'divide' && num2 === 0) {
        showResultBubble('Cannot divide by zero.');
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
            result = num1 / num2;
            break;
    }

    // Trigger explosion animation
    container.classList.add('explode');

    // After animation ends, hide container & show bubble result
    container.addEventListener('animationend', () => {
        container.style.display = 'none';
        showResultBubble(`Result: ${result}`);
    }, { once: true });
}

// Attach event listeners to buttons
document.getElementById('add').onclick = () => calculate('add');
document.getElementById('subtract').onclick = () => calculate('subtract');
document.getElementById('multiply').onclick = () => calculate('multiply');
document.getElementById('divide').onclick = () => calculate('divide');


const resetBtn = document.createElement('button');
resetBtn.textContent = 'Reset';
resetBtn.style.marginTop = '15px';
resetBtn.style.padding = '10px 20px';
resetBtn.style.border = 'none';
resetBtn.style.borderRadius = '20px';
resetBtn.style.background = '#ffffff';
resetBtn.style.color = '#0d6efd';
resetBtn.style.cursor = 'pointer';
resetBtn.style.fontWeight = '600';

resultBubble.appendChild(document.createElement('br'));
resultBubble.appendChild(resetBtn);

resetBtn.onclick = () => {
    hideResultBubble();
    container.style.display = 'flex';
    container.classList.remove('explode');
};
