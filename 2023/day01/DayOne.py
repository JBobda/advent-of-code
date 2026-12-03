import re
 
 
def first(inputs):
    pattern = re.compile(r"\d")
    return sum(
        [int(f"{pattern.findall(i)[0]}{pattern.findall(i)[-1]}") for i in inputs]
    )

def second(inputs):
    stringToNumber = {
        "one": "1",
        "two": "2",
        "three": "3",
        "four": "4",
        "five": "5",
        "six": "6",
        "seven": "7",
        "eight": "8",
        "nine": "9",
    }
    regex = re.compile(r"(?=(one|two|three|four|five|six|seven|eight|nine))")
 
    replaced_inputs = [
        regex.sub(lambda x: stringToNumber.get(x.group(1), ""), i) for i in inputs
    ]

    return first(replaced_inputs)

if __name__ == "__main__":
    inputs = [line.rstrip("\n") for line in open("input.txt")]
    print(first(inputs))
    print(second(inputs))