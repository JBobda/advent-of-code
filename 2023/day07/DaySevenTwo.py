import re
from functools import cmp_to_key

file = open('input7.txt', 'r')
lines = file.readlines()

strengths = ['hc', 'op', 'tp','tok','fh','fork','fivk']

def findHandStrength(hand):
    counts = {}
    greatest_count = 0
    second_count = 0
    # Get the highest value from the hand
    freq_card = hand[0]
    for card in hand:
        if card in counts:
            counts[card] += 1
        else:
            counts[card] = 1

        if greatest_count < counts[card]:
            freq_card = card
        greatest_count = max(greatest_count, counts[card])
    
    sec_freq = hand[1]
    for card in counts:
        if not card == freq_card:
            second_count = max(second_count, counts[card])
            if second_count > counts[card]:
                sec_freq = card

    return [greatest_count, second_count, counts, freq_card, sec_freq]

def classifyHand(g_s):
    greatest_count, second_count, counts, freq_card, sec_freq = g_s
    # If it's a High Card, and they have a joker, it then becomes a One pair
    if 'J' in counts and greatest_count == 1 and counts['J'] == 1:
        return strengths[1]

    # If the highest value is 1, we know it's a High Card
    if greatest_count == 1:
        return strengths[0]
    
    # If it's a Two Pair, and they have a joker, it then becomes a Full House
    if 'J' in counts and greatest_count == 2 and second_count == 2 and counts['J'] == 1:
        return strengths[4]
    
    # If it's a Two Pair, and they have two joker, it then becomes a Four of a kind
    if 'J' in counts and greatest_count == 2 and second_count == 2 and counts['J'] == 2 and not (freq_card == 'J' and sec_freq == 'J'):
        return strengths[5]
    
    # If the highest value is 2, we know it's either a One or Two Pair depending on the second value
    if greatest_count == 2 and second_count == 2:
        return strengths[2]

    # If it's a One Pair, and they have a joker, it then becomes a Three of a Kind
    if 'J' in counts and greatest_count == 2 and counts['J'] == 1:
        return strengths[3]
    
    # If it's a One Pair, and they have 2 joker, it then becomes a Four of a kind
    if 'J' in counts and greatest_count == 2 and counts['J'] == 2 and not freq_card == 'J':
        return strengths[5]

    # If it's a One Pair, and they have three joker, it then becomes a Full House
    if 'J' in counts and greatest_count == 2 and counts['J'] == 3:
        return strengths[4]

    if greatest_count == 2:
        return strengths[1]
    
    # If it's a Full House, and they have two joker, it then becomes a Five of a Kind
    if 'J' in counts and greatest_count == 3 and second_count == 2 and (counts['J'] == 2 or counts['J'] == 3):
        return strengths[6]
    
    # If the highest value is 3, we know it's either a Three of a Kind of a Full House
    if greatest_count == 3 and second_count == 2:
        return strengths[4]
    
    # If it's a Three of a Kind, and they have a joker, it then becomes a Four of a Kind
    if 'J' in counts and greatest_count == 3 and counts['J'] == 1:
        print("GOT HERE")
        return strengths[5]
    
    # If it's a Three of a Kind, and they have two joker, it then becomes a Five of a Kind
    if 'J' in counts and greatest_count == 3 and counts['J'] == 2:
        return strengths[6]

    if greatest_count == 3:
        return strengths[3]
    
    # If it's a Four of a Kind, and they have a joker, it then becomes a Five of a Kind
    if 'J' in counts and greatest_count == 4 and counts['J'] == 1:
        return strengths[6]

    # If the highest value is 4, we know it's a Four of a Kind
    if greatest_count == 4:
        return strengths[5]
    
    # If the highest value is 5, we know it's a Five of a Kind
    if greatest_count == 5:
        return strengths[6]

def compare_hands(hand_one, hand_two):
    #print(hand_one)
    val_one = strengths.index(hand_one[2])
    val_two = strengths.index(hand_two[2])

    if val_one < val_two:
        return -1
    elif val_one > val_two:
        return 1
    else:
        # If they are the same type of hand, then we need to iterate until we hit one hand is greater than the other
        # A > K > Q > J > T > 9 > ...
        new_one = hand_one[0].replace('A', 'X').replace('K', 'W').replace('Q', 'V').replace('J', 'U')
        new_two = hand_two[0].replace('A', 'X').replace('K', 'W').replace('Q', 'V').replace('J', 'U')

        for i in range(len(new_one)):
            if ord(new_one[i]) - ord(new_two[i]) < 0:
                return -1
            elif ord(new_one[i]) - ord(new_two[i]) > 0:
                return 1


hands = []
for line in lines:
    hand, bid = line.split(' ')
    bid = int(bid)
    # Part 1
    hands.append([hand, bid, classifyHand(findHandStrength(hand))])
    

hands.sort(key=cmp_to_key(compare_hands))
print(hands)

total = 0
for i in range(len(hands)):
    total += (hands[i][1] * (i + 1))

print(total)