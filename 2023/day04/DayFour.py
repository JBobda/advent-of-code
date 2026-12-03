import re

score = lambda w,n:len(set(w.split())&set(n.split()))
cards = {int(g):(1,score(w,n))
        for line in open("input4.txt").read().splitlines()
        for g,w,n in re.findall('(\d+):\s*([\d ]*) \| ([\d ]*)$', line, re.M)}

for g,(amt,score) in cards.items():
    for i in range(1,score+1):
        cards[g+i] = (cards[g+i][0] + amt, cards[g+i][1])

print('part1:', sum(2**c[1]//2 for c in cards.values()))
print('part2:', sum(c[0] for c in cards.values()))