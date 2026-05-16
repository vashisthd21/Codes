# import turtle
# radhika = turtle.Turtle()
# radhika.fillcolor("red")
# radhika.begin_fill()
# for i in range(4):
#   radhika.forward(100)
#   radhika.left(90)
# radhika.end_fill()
# import turtle
# radhika = turtle.Turtle()
# radhika.fillcolor("red")
# radhika.begin_fill()
# n = int(input("Enter no of sides : "))
# for i in range(n):
#   radhika.forward(50)
#   radhika.left(90)
#   radhika.forward(100)
#   radhika.left(90)
#   radhika.forward(100)
#   radhika.left(90)
#   radhika.forward(100)
#   radhika.left(90)
#   radhika.forward(50)
#   radhika.left(360/n)
# radhika.end_fill()

import turtle
t = turtle.Turtle()
t.hideturtle()
def arrow():
    t.forward(20)
	t.left(135)
    t.forward(5)
	t.left(180)
	t.forward(5)
	t.right(90)
	t.forward(5)
	t.left(180)
	t.forward(5)
	t.right(45)
arrow()
for x in range(5,0):
  if(x % 2 == 1):
    for j in range(0,x):
      arrow()
      t.penup()
      t.forward(5)
      t.pendown()
    print("\n")
    t.left(180)
  else:
    t.forward(25)
    for j in range(0,x):
      arrow()
      t.penup()
      t.forward(5)
      t.pendown()
    print("\n")
    t.left(180)
    