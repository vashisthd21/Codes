import random
import os
import sys
import numpy as np

# Function to print the board
def print_board(board):
    os.system('cls' if os.name == 'nt' else 'clear')
    print("2048 Game")
    print("-" * 20)
    for row in board:
        print('|'.join([str(cell).center(5) for cell in row]))
        print("-" * 20)

# Function to initialize the board
def initialize_board(size):
    return [[0] * size for _ in range(size)]

# Function to add a new number (2 or 4) to a random empty cell
def add_new_number(board):
    empty_cells = [(i, j) for i in range(len(board)) for j in range(len(board)) if board[i][j] == 0]
    if empty_cells:
        i, j = random.choice(empty_cells)
        board[i][j] = random.choice([2, 4])

# Function to merge cells
def merge_cells(row):
    new_row = [i for i in row if i != 0]
    for i in range(len(new_row) - 1):
        if new_row[i] == new_row[i + 1]:
            new_row[i] *= 2
            new_row[i + 1] = 0
    new_row = [i for i in new_row if i != 0] + [0] * (len(row) - len(new_row))
    return new_row

# Function to move the board in a given direction
def move(board, direction):
    if direction == 'up':
        board_T = np.array(board).T.tolist()
        for i in range(len(board)):
            board_T[i] = merge_cells(board_T[i])
        board[:] = np.array(board_T).T.tolist()

    elif direction == 'down':
        board_T = np.array(board).T.tolist()
        for i in range(len(board)):
            board_T[i] = merge_cells(board_T[i][::-1])[::-1]
        board[:] = np.array(board_T).T.tolist()

    elif direction == 'left':
        for i in range(len(board)):
            board[i] = merge_cells(board[i])

    elif direction == 'right':
        for i in range(len(board)):
            board[i] = merge_cells(board[i][::-1])[::-1]

# Function to check if the game is over
def game_over(board):
    for row in board:
        if 0 in row:
            return False
        for i in range(len(row) - 1):
            if row[i] == row[i + 1]:
                return False
    for col in np.array(board).T.tolist():
        if 0 in col:
            return False
        for i in range(len(col) - 1):
            if col[i] == col[i + 1]:
                return False
    return True

# Main function to run the game
def main():
    size = 4
    board = initialize_board(size)
    add_new_number(board)
    add_new_number(board)
    print_board(board)

    while not game_over(board):
        move_direction = input("Enter move (up, down, left, right) or 'quit' to end: ").lower()
        if move_direction == 'quit':
            print("Game Over!")
            sys.exit()
        if move_direction in ['up', 'down', 'left', 'right']:
            move(board, move_direction)
            add_new_number(board)
            print_board(board)
        else:
            print("Invalid move! Please enter 'up', 'down', 'left', 'right', or 'quit'.")

    print("Game Over!")

if __name__ == "__main__":
    main()
