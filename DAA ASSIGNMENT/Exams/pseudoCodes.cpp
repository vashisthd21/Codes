/*
Function IS_SAFE(board, row, col):
    # Check if the column is safe
    for i = 0 to row-1:
        if board[i][col] == 1:
            return False

    # Check the upper-left diagonal
    for i, j = row-1, col-1:
        if i >= 0 and j >= 0 and board[i][j] == 1:
            return False

    # Check the upper-right diagonal
    for i, j = row-1, col+1:
        if i >= 0 and j < size(board) and board[i][j] == 1:
            return False

    return True

Function SOLVE_QUEEN(board, row):
    # If all queens are placed, return True
    if row == size(board):
        PRINT_SOLUTION(board)
        return True

    result = False
    for col = 0 to size(board) - 1:
        # Check if it's safe to place the queen
        if IS_SAFE(board, row, col):
            # Place the queen
            board[row][col] = 1
            # Recur to place the next queen
            result = SOLVE_QUEEN(board, row + 1) OR result
            # If placing queen in column did not work, backtrack
            board[row][col] = 0

    return result

Function PRINT_SOLUTION(board):
    # Print the board configuration
    for row = 0 to size(board) - 1:
        for col = 0 to size(board) - 1:
            if board[row][col] == 1:
                PRINT 'Q',  # Queen placed
            else:
                PRINT '.',  # Empty space
        PRINT new line

Function EIGHT_QUEENS():
    # Initialize an empty board of size 8x8
    board = 2D array of size 8x8, initialized to 0

    # Call the function to start solving from the first row
    SOLVE_QUEEN(board, 0)
*/