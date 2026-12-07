package stackUsingArray

class StackUsingArray {

    val stack = Array<Int?>(5) { null }

    var top = -1

    fun push(data: Int) {

        if (top == stack.size - 1) {
            println("Stack is full")
            return
        }

        top++

        stack[top] = data
    }


    fun pop() {
        if (top == -1) {
            println("Stack is Empty")
            return
        }

        var removedElement = stack[top]
        stack[top] = null
        top--
        println("removed from stack $removedElement")

    }


    fun peak(): Int? {

        if (top == -1) {
            println("Stack is Empty")
            return null
        }
        var lastElement = stack[top]
        println("${lastElement} Last Element")
        return lastElement


    }


    fun isEmpty(): Boolean {

        return top == -1


    }


    fun full () : Boolean{
        return top == stack.size - 1

    }

}

fun main() {

    val myStack = StackUsingArray()

    println(myStack.isEmpty())



}