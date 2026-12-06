package stack

class Stack {
    val stack = mutableListOf<Int>()


    fun push (data : Int){
        stack.add(data)

    }

    fun pop () {
        if (stack.isEmpty()){
            print("Stack is Empty")
            return
        }

        stack.removeLast()
    }



    fun peek () : Int?{
        if (stack.isEmpty()){
            print("Stack is Empty")
            return null

        }

       return stack.last()
    }


    fun size () : Int {
       var size = stack.size
        return  size
    }


    fun display () {
        if (stack.isEmpty()){
            print("stack is empty")
            return
        }

        print("Stack $stack")
    }


}


fun main () {
    val myStack = Stack()

    myStack.push(10)
    myStack.push(20)
    myStack.push(30)

    println(myStack.stack)
}