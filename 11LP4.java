# Stack implementation using Python list

class Stack:
    def __init__(self):
        self.stack = []  # Initialize an empty list for stack

    # Push operation
    def push(self, item):
        self.stack.append(item)
        print(f"{item} pushed to stack")

    # Pop operation
    def pop(self):
        if self.isEmpty():
            print("Stack Underflow! Cannot pop from an empty stack.")
            return None
        return self.stack.pop()

    # Peek operation (top element)
    def peek(self):
        if self.isEmpty():
            print("Stack is empty! No top element.")
            return None
        return self.stack[-1]

    # Check if stack is empty
    def isEmpty(self):
        return len(self.stack) == 0

    # Display the stack
    def display(self):
        print("Current Stack:", self.stack)


# ----- Driver Code -----
if __name__ == "__main__":
    s = Stack()

    # Push elements
    s.push(10)
    s.push(20)
    s.push(30)
    s.display()

    # Peek top element
    print("Top element:", s.peek())

    # Pop element
    print("Popped element:", s.pop())
    s.display()

    # Check if stack is empty
    print("Is stack empty?", s.isEmpty())
