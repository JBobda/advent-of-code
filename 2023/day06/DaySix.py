import re

file = open('input6.txt', 'r')
lines = file.readlines()

times = []
distances = []
for i, line in enumerate(lines):
    if(i == 0):
        # Part 1
        times = [int(x) for x in re.findall(r'[0-9]+', line)]
        # Part 2
        time = int(line.split(':')[1].replace(' ', ''))
    else:
        # Part 1
        distances = [int(x) for x in re.findall(r'[0-9]+', line)]
        # Part 2
        distance = int(line.split(':')[1].replace(' ', ''))

def firstPart(times, distances):
    ways_to_win = []

    for i in range(len(times)):
        time = times[i]
        dist = distances[i]

        # Check how many ways there are to beat the current record
        count = 0
        speed = 0
        for x in range(time):
            speed = x
            remaining = time - speed
            u_dist = remaining * speed
            if(u_dist > dist):
                count += 1

        ways_to_win.append(count)

    result = 1
    for way in ways_to_win:
        result *= way

    return result

def secondPart(time, distance):
    count = 0
    for i in range(time):
        speed = i
        remaining = time - speed
        u_dist = remaining * speed
        if(u_dist > distance):
            count += 1

    return count

print("First Part:", firstPart(times, distances))
print("Second Part:", secondPart(time, distance))