import random

# állapottér
GRID_W, GRID_H = 100, 100
START = (0, 0)
GOAL = (76, 89)

# genetic paraméterek
POP = 50
GENS = 100
IND_LEN = 215
MUT_RATE = 0.02
TOUR_SIZE = 3
REACH_BONUS = 10000

MOVES = ['U', 'D', 'L', 'R'] # fel, le, bal, jobb

# a lépések meghatározása
def random_individual():
	return [random.choice(MOVES) for _ in range(IND_LEN)]


# lépés végrehajtása a pálya keretein belül
def step_pos(pos, move):
	x, y = pos
	if move == 'U' and y + 1 < GRID_H:
		y += 1
	elif move == 'D' and y - 1 >= 0:
		y -= 1
	elif move == 'L' and x - 1 >= 0:
		x -= 1
	elif move == 'R' and x + 1 < GRID_W:
		x += 1
  
	return (x, y)


def simulate(ind):
    pos = START
    step = 0
    
    for m in ind:
        step += 1
        pos = step_pos(pos, m)
        if pos == GOAL:
            return True, step, pos
        
    return False, IND_LEN, pos

# kiszámolja a céltól való távolságot (ha nem érte volna el)
def manhattan(a, b):
	return abs(a[0] - b[0]) + abs(a[1] - b[1])


def fitness(ind):
	reached, steps, final = simulate(ind)
	if reached:
		# nagy bónusz, hogy minden célba érő egyed jobb legyen, mint bármely "near-miss"
		return REACH_BONUS + (IND_LEN - steps)

	# ha nem érte el, a céltól való (Manhattan) távolság csökkentése jobb
	return (GRID_W + GRID_H) - manhattan(final, GOAL)


def tournament(pop, scores):
	best = None
	best_s = float('-inf')		# biztonság kedvéért hogy biztos legyen nagyobb...
	for _ in range(TOUR_SIZE):
		i = random.randrange(len(pop))
		if scores[i] > best_s:
			best_s = scores[i]
			best = pop[i]
   
	return list(best)

# random ponton vágás, majd összefűzés
def crossover(a, b):
	p = random.randrange(1, IND_LEN)
	c = a[:p] + b[p:]
 
	return c


def mutate(ind):
	for i in range(len(ind)):
		if random.random() < MUT_RATE:
			ind[i] = random.choice(MOVES)

def run():

	pop = [random_individual() for _ in range(POP)]
	best = pop[0]
	best_score = fitness(best)
 
	# rögzítjük a legjobb egyedet ami el is érte a célt
	best_reached = None
	best_reached_steps = None

	for g in range(1, GENS + 1):
		sims = [simulate(ind) for ind in pop]  # lista: (reached, steps, final)
		scores = []
		scores_no_bonus = []
		reach_count = 0

		for i, (reached, steps, final) in enumerate(sims):
			if reached:
				s = REACH_BONUS + (IND_LEN - steps)
				s_nb = (IND_LEN - steps)
				reach_count += 1
				if best_reached is None or steps < best_reached_steps:
					best_reached = list(pop[i])
					best_reached_steps = steps
			else:
				s_nb = (GRID_W + GRID_H) - manhattan(final, GOAL)
				s = s_nb

			scores.append(s)
			scores_no_bonus.append(s_nb)
			if s > best_score:
				best_score = s
				best = list(pop[i])

		avg = sum(scores) / len(scores)
		avg_no_bonus = sum(scores_no_bonus) / len(scores_no_bonus)
		reached_steps = [steps for (r, steps, _) in sims if r]
		min_steps = min(reached_steps) if reached_steps else None


		b_reached, b_steps, b_final = simulate(best)
		if b_reached:
			best_type = 'ELÉRT'
			best_info = f'lépések={b_steps}'
		else:
			best_type = 'NEM ÉRT EL'
			best_info = f'manh={manhattan(b_final, GOAL)}'

		
		min_steps_str = str(min_steps) if min_steps is not None else 'N/A'
		print(f"Gen {g}. | Legjobb={best_type} - {best_info} | Pontok={best_score} | Elértek={reach_count} | Min={min_steps_str}")

		
		new = [list(best)]
		while len(new) < POP:
			p1 = tournament(pop, scores)
			p2 = tournament(pop, scores)
			child = crossover(p1, p2)
			mutate(child)
			new.append(child)
		pop = new

	reached, steps, final = simulate(best)

	print('\nVégső összegzés:')
	if reached:
		print(f"Legjobb: ELÉRTE - Lépések={steps} Végső pont={final} Pontok={best_score}")
	else:
		print(f"Legjobb: NEM ÉRTE EL - manh={manhattan(final, GOAL)} VÉgső pont={final} Pontok={best_score}")


if __name__ == '__main__':
	run()
