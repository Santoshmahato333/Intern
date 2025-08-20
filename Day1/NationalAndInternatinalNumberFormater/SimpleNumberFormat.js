const readline = require("readline");

// US format: groups of 3 digits
function formatUS(number) {
    let parts = number.split(".");
    let intPart = parts[0];
    let decPart = parts.length > 1 ? "." + parts[1] : "";

    let result = "";
    let count = 0;

    for (let i = intPart.length - 1; i >= 0; i--) {
        if (count > 0 && count % 3 === 0) {
            result = "," + result;
        }
        result = intPart[i] + result;
        count++;
    }

    return result + decPart;
}

// Nepali format: first group of 3, then groups of 2
function formatNepali(number) {
    let parts = number.split(".");
    let intPart = parts[0];
    let decPart = parts.length > 1 ? "." + parts[1] : "";

    let result = "";
    let count = 0;

    for (let i = intPart.length - 1; i >= 0; i--) {
        if (count > 0) {
            if (count === 3 || (count > 3 && (count - 3) % 2 === 0)) {
                result = "," + result;
            }
        }
        result = intPart[i] + result;
        count++;
    }

    return result + decPart;
}

// --- Nepali/Indian Style Words (Lakh/Crore) ---
const UNITS = [
    "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
    "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen",
    "Sixteen", "Seventeen", "Eighteen", "Nineteen"
];

const TENS = [
    "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
];

function numberToWordsIndian(n) {
    if (n === 0) return "Zero";
    return convertNepali(n).trim();
}

function convertNepali(n) {
    if (n < 20) return UNITS[n];
    if (n < 100) return TENS[Math.floor(n / 10)] + " " + UNITS[n % 10];
    if (n < 1000) return UNITS[Math.floor(n / 100)] + " Hundred " + convertNepali(n % 100);
    if (n < 100000) return convertNepali(Math.floor(n / 1000)) + " Thousand " + convertNepali(n % 1000);
    if (n < 10000000) return convertNepali(Math.floor(n / 100000)) + " Lakh " + convertNepali(n % 100000);
    return convertNepali(Math.floor(n / 10000000)) + " Crore " + convertNepali(n % 10000000);
}

// --- International Style Words (Million/Billion) ---
function numberToWordsInternational(n) {
    if (n === 0) return "Zero";
    return convertInternational(n).trim();
}

function convertInternational(n) {
    if (n < 20) return UNITS[n];
    if (n < 100) return TENS[Math.floor(n / 10)] + " " + UNITS[n % 10];
    if (n < 1000) return UNITS[Math.floor(n / 100)] + " Hundred " + convertInternational(n % 100);
    if (n < 1000000) return convertInternational(Math.floor(n / 1000)) + " Thousand " + convertInternational(n % 1000);
    if (n < 1000000000) return convertInternational(Math.floor(n / 1000000)) + " Million " + convertInternational(n % 1000000);
    return convertInternational(Math.floor(n / 1000000000)) + " Billion " + convertInternational(n % 1000000000);
}

// --- Main ---
const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

rl.question("Enter number: ", function(input) {
    input = input.replace(/,/g, "");

    let intPart = 0;
    try {
        intPart = parseInt(input.split(".")[0], 10);
    } catch (e) {
        console.log("Number too big for words.");
    }

    console.log("International Format: " + formatUS(input));
    console.log("In Words: " + numberToWordsInternational(intPart));
    console.log("\t");
    console.log("Nepali Format: " + formatNepali(input));
    console.log("In Words: " + numberToWordsIndian(intPart));

    rl.close();
});
