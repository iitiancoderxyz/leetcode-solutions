class MyQueue:

    def __init__(self):
        self.l=[]
        self.l1=[]

    def push(self, x: int) -> None:
        self.l.append(x)

    def pop(self) -> int:
        while (len(self.l)!=0):
            self.l1.append(self.l.pop())
        a=self.l1.pop()
        while (len(self.l1)!=0):
            self.l.append(self.l1.pop())
        return a


    def peek(self) -> int:
        while (len(self.l)!=0):
            self.l1.append(self.l.pop())
        a=self.l1[-1]
        while (len(self.l1)!=0):
            self.l.append(self.l1.pop())
        return a

    def empty(self) -> bool:
        return len(self.l)==0



# Your MyQueue object will be instantiated and called as such:
# obj = MyQueue()
# obj.push(x)
# param_2 = obj.pop()
# param_3 = obj.peek()
# param_4 = obj.empty()