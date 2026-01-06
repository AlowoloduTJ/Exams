// Scientific Calculator JavaScript

class Calculator {
    constructor() {
        this.display = '0';
        this.currentValue = 0;
        this.previousValue = null;
        this.operation = null;
        this.waitingForOperand = false;
    }
    
    inputDigit(digit) {
        if (this.waitingForOperand) {
            this.display = String(digit);
            this.waitingForOperand = false;
        } else {
            this.display = this.display === '0' ? String(digit) : this.display + digit;
        }
        this.updateDisplay();
    }
    
    inputDecimal() {
        if (this.waitingForOperand) {
            this.display = '0.';
            this.waitingForOperand = false;
        } else if (this.display.indexOf('.') === -1) {
            this.display += '.';
        }
        this.updateDisplay();
    }
    
    clear() {
        this.display = '0';
        this.currentValue = 0;
        this.previousValue = null;
        this.operation = null;
        this.waitingForOperand = false;
        this.updateDisplay();
    }
    
    performOperation(nextOperation) {
        const inputValue = parseFloat(this.display);
        
        if (this.previousValue === null) {
            this.currentValue = inputValue;
        } else if (this.operation) {
            const currentValue = this.previousValue || 0;
            const newValue = this.calculate(currentValue, inputValue, this.operation);
            
            this.display = String(newValue);
            this.currentValue = newValue;
        }
        
        this.waitingForOperand = true;
        this.operation = nextOperation;
        this.previousValue = parseFloat(this.display);
        this.updateDisplay();
    }
    
    calculate(firstValue, secondValue, operation) {
        switch (operation) {
            case '+':
                return firstValue + secondValue;
            case '-':
                return firstValue - secondValue;
            case '*':
                return firstValue * secondValue;
            case '/':
                return firstValue / secondValue;
            case '=':
                return secondValue;
            default:
                return secondValue;
        }
    }
    
    updateDisplay() {
        const displayElement = document.getElementById('calcDisplay');
        if (displayElement) {
            displayElement.value = this.display;
        }
    }
    
    getDisplay() {
        return this.display;
    }
}

let calculator = new Calculator();

function initCalculator() {
    // Initialize calculator UI if needed
    const calcContainer = document.getElementById('calculatorPanel');
    if (calcContainer && !calcContainer.querySelector('.calculator-container')) {
        calcContainer.innerHTML = `
            <div class="calculator-container">
                <input type="text" id="calcDisplay" class="calculator-display" readonly value="0">
                <div class="calculator-buttons">
                    <button class="calc-btn clear" onclick="calculator.clear()">C</button>
                    <button class="calc-btn function" onclick="calculator.performOperation('/')">/</button>
                    <button class="calc-btn function" onclick="calculator.performOperation('*')">×</button>
                    <button class="calc-btn function" onclick="calculator.performOperation('-')">-</button>
                    <button class="calc-btn" onclick="calculator.inputDigit(7)">7</button>
                    <button class="calc-btn" onclick="calculator.inputDigit(8)">8</button>
                    <button class="calc-btn" onclick="calculator.inputDigit(9)">9</button>
                    <button class="calc-btn operator" onclick="calculator.performOperation('+')">+</button>
                    <button class="calc-btn" onclick="calculator.inputDigit(4)">4</button>
                    <button class="calc-btn" onclick="calculator.inputDigit(5)">5</button>
                    <button class="calc-btn" onclick="calculator.inputDigit(6)">6</button>
                    <button class="calc-btn" onclick="calculator.inputDigit(1)">1</button>
                    <button class="calc-btn" onclick="calculator.inputDigit(2)">2</button>
                    <button class="calc-btn" onclick="calculator.inputDigit(3)">3</button>
                    <button class="calc-btn" onclick="calculator.inputDigit(0)">0</button>
                    <button class="calc-btn" onclick="calculator.inputDecimal()">.</button>
                    <button class="calc-btn equals" onclick="calculator.performOperation('=')">=</button>
                </div>
            </div>
        `;
    }
}

document.addEventListener('DOMContentLoaded', initCalculator);
