import re

file = open('input5.txt', 'r')
lines = file.readlines()

seeds = []
changed = []


for line in lines:
    if "seeds:" in line:
        seeds = [int(x) for x in re.findall('[0-9]+', line)]
        changed = [False for i in range(len(seeds))]
        continue

    mapping = re.findall('[0-9]+', line)
    if not mapping:
        changed = [False for i in range(len(seeds))]
        continue

    for i, seed in enumerate(seeds):
        dest, start, step = tuple([int(x) for x in mapping])
        if seed in range(start, start + step) and not changed[i]:
            t = dest + (seed - start)
            seeds[i] = t
            changed[i] = True

location = min(seeds)
print("The lowest location:", location)