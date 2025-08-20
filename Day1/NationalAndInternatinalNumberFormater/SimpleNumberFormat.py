# US format: groups of 3 digits
def format_us(number):
    parts = number.split(".")
    int_part = parts[0]
    dec_part = "." + parts[1] if len(parts) > 1 else ""

    result = ""
    count = 0
    for i in range(len(int_part) - 1, -1, -1):
        if count > 0 and count % 3 == 0:
            result = "," + result
        result = int_part[i] + result
        count += 1

    return result + dec_part


# Nepali format: first group of 3, then groups of 2
def format_nepali(number):
    parts = number.split(".")
    int_part = parts[0]
    dec_part = "." + parts[1] if len(parts) > 1 else ""

    result = ""
    count = 0
    for i in range(len(int_part) - 1, -1, -1):
        if count > 0:
            if count == 3 or (count > 3 and (count - 3) % 2 == 0):
                result = "," + result
        result = int_part[i] + result
        count += 1

    return result + dec_part


# --- Nepali/Indian Style Words (Lakh/Crore) ---
UNITS = [
    "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
    "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen",
    "Sixteen", "Seventeen", "Eighteen", "Nineteen"
]

TENS = [
    "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
]


def number_to_words_nepali(n):
    if n == 0:
        return "Zero"
    return convert_nepali(n).strip()


def convert_nepali(n):
    if n < 20:
        return UNITS[n]
    if n < 100:
        return TENS[n // 10] + " " + UNITS[n % 10]
    if n < 1000:
        return UNITS[n // 100] + " Hundred " + convert_nepali(n % 100)
    if n < 100000:
        return convert_nepali(n // 1000) + " Thousand " + convert_nepali(n % 1000)
    if n < 10000000:
        return convert_nepali(n // 100000) + " Lakh " + convert_nepali(n % 100000)
    return convert_nepali(n // 10000000) + " Crore " + convert_nepali(n % 10000000)


# --- International Style Words (Million/Billion) ---
def number_to_words_international(n):
    if n == 0:
        return "Zero"
    return convert_international(n).strip()


def convert_international(n):
    if n < 20:
        return UNITS[n]
    if n < 100:
        return TENS[n // 10] + " " + UNITS[n % 10]
    if n < 1000:
        return UNITS[n // 100] + " Hundred " + convert_international(n % 100)
    if n < 1000000:
        return convert_international(n // 1000) + " Thousand " + convert_international(n % 1000)
    if n < 1000000000:
        return convert_international(n // 1000000) + " Million " + convert_international(n % 1000000)
    return convert_international(n // 1000000000) + " Billion " + convert_international(n % 1000000000)


# --- Main ---
input_number = input("Enter number: ").replace(",", "")

try:
    int_part = int(input_number.split(".")[0])
except:
    print("Number too big for words.")
    int_part = 0

print("International Format:", format_us(input_number))
print("In Words:", number_to_words_international(int_part))
print("\t")
print("Nepali Format:", format_nepali(input_number))
print("In Words:", number_to_words_nepali(int_part))
