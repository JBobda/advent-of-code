import re

file = open('input5.txt', 'r')
lines = file.readlines()

seeds = []
changed = []


for line in lines:
    if "seeds:" in line:
        seeds = [int(x) for x in re.findall(r'[0-9]+', line)]
        seeds = [range(x, x + seeds[i + 1]) for i, x in enumerate(seeds) if i % 2 == 0]
        continue

    mapping = [int(x) for x in re.findall('[0-9]+', line)]
    if not mapping:
        changed = [False for i in range(len(seeds))]
        continue

    dest, src, step = tuple(mapping)
    
    # Iterate through the ranges
    for i, s in enumerate(seeds):
        print(seeds)
        print(s)
        # Check if seed falls completely in the range
        if(s[0] in range(src, src + step) and s[-1] in range(src, src + step) and not changed[i]):
            changed[i] = True
            #print("Complete Overlap")
            #print(mapping)
            seeds[i] = range(dest + (s[0] - src), dest + (s[-1] - src) + 1)
            #print(s[0], s[-1])
        # Range overlaps on the start end
        elif(s[0] in range(src, src + step) and s[-1] not in range(src, src + step) and not changed[i]):
            changed[i] = True
            print("Start Overlap")
            print(mapping)
            seeds[i] = range(dest + (s[0] - src), dest + step)
            seeds.append(range(dest + step, s[-1] + 1))
            changed.append(True)
            print(s[0], s[-1])
        # Range overlaps on the end end
        elif(s[0] not in range(src, src + step) and s[-1] in range(src, src + step) and not changed[i]):
            changed[i] = True
            #print("End Overlap")
            #print(mapping)
            seeds[i] = range(dest, dest + (s[-1] - src) + 1)
            seeds.append(range(s[0], src))
            changed.append(True)
            #print(s[0], s[-1])

result = seeds[0][0]
for x in seeds:
    result = min(x[0], result)

print(result)
