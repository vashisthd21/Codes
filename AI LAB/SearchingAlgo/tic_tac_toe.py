import pygame
import sys

# Constants
SIZE = 3
WIDTH, HEIGHT = 300, 300
CELL_SIZE = WIDTH // SIZE
WHITE = (255, 255, 255)
BLACK = (0, 0, 0)

# Board
board = [[' ' for _ in range(SIZE)] for _ in range(SIZE)]

# Pygame setup
pygame.init()
screen = pygame.display.set_mode((WIDTH, HEIGHT))
pygame.display.set_caption("Tic-Tac-Toe with MiniMax AI")
font = pygame.font.SysFont('Arial', 60)

def evaluate():
    for i in range(SIZE):
        if board[i][0] == board[i][1] == board[i][2]:
            if board[i][0] == 'O': return 10
            if board[i][0] == 'X': return -10
        if board[0][i] == board[1][i] == board[2][i]:
            if board[0][i] == 'O': return 10
            if board[0][i] == 'X': return -10
    if board[0][0] == board[1][1] == board[2][2]:
        if board[0][0] == 'O': return 10
        if board[0][0] == 'X': return -10
    if board[0][2] == board[1][1] == board[2][0]:
        if board[0][2] == 'O': return 10
        if board[0][2] == 'X': return -10
    return 0

def is_moves_left():
    return any(' ' in row for row in board)

def minimax(is_max):
    score = evaluate()
    if score == 10 or score == -10: return score
    if not is_moves_left(): return 0
    if is_max:
        best = -1000
        for i in range(SIZE):
            for j in range(SIZE):
                if board[i][j] == ' ':
                    board[i][j] = 'O'
                    best = max(best, minimax(False))
                    board[i][j] = ' '
        return best
    else:
        best = 1000
        for i in range(SIZE):
            for j in range(SIZE):
                if board[i][j] == ' ':
                    board[i][j] = 'X'
                    best = min(best, minimax(True))
                    board[i][j] = ' '
        return best

def find_best_move():
    best_val = -1000
    best_move = (-1, -1)
    for i in range(SIZE):
        for j in range(SIZE):
            if board[i][j] == ' ':
                board[i][j] = 'O'
                move_val = minimax(False)
                board[i][j] = ' '
                if move_val > best_val:
                    best_move = (i, j)
                    best_val = move_val
    return best_move

def is_game_over():
    return evaluate() in [10, -10] or not is_moves_left()

def draw_board():
    screen.fill(BLACK)
    for i in range(1, SIZE):
        pygame.draw.line(screen, WHITE, (i * CELL_SIZE, 0), (i * CELL_SIZE, HEIGHT), 2)
        pygame.draw.line(screen, WHITE, (0, i * CELL_SIZE), (WIDTH, i * CELL_SIZE), 2)
    for i in range(SIZE):
        for j in range(SIZE):
            if board[i][j] != ' ':
                text = font.render(board[i][j], True, WHITE)
                screen.blit(text, (j * CELL_SIZE + 30, i * CELL_SIZE + 20))

player_turn = True
while True:
    for event in pygame.event.get():
        if event.type == pygame.QUIT:
            pygame.quit()
            sys.exit()
        if player_turn and event.type == pygame.MOUSEBUTTONDOWN:
            x, y = event.pos
            col, row = x // CELL_SIZE, y // CELL_SIZE
            if board[row][col] == ' ':
                board[row][col] = 'X'
                player_turn = False

    if not player_turn and not is_game_over():
        row, col = find_best_move()
        board[row][col] = 'O'
        player_turn = True

    draw_board()
    if is_game_over():
        score = evaluate()
        result = "You Win!" if score == -10 else "AI Wins!" if score == 10 else "Draw!"
        text = font.render(result, True, WHITE)
        screen.blit(text, (50, HEIGHT // 2 - 20))

    pygame.display.flip()





