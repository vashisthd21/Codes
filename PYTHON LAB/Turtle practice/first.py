n = int(input("Enter the no of sides : "))

import turtle
t = turtle.getscreen()
t = turtle.Turtle()
t.speed(1)
t.color("white")
t.begin_fill()
t.fillcolor("green")
for i in range(n):
    t.forward(100)
    t.left(360 / n)
t.end_fill()
t.hideturtle()