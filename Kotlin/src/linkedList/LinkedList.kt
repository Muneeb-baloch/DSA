package linkedList



class Node (

    var data : Int,
    var next : Node? = null

)



class LinkedList {

    var head : Node? = null

    fun add (data : Int) {

        var newNode = Node(data)


        if (head == null) {
            head = newNode
            return
        }

        var current = head

        while (current?.next != null) {
            current = current.next



        }

        current?.next = newNode

    }


    fun display  () {

        var current = head

        while (current != null) {
            println("${current.data} ->")
            current = current.next
        }

        println("Linked Display")
    }



    fun addFirst(data : Int) {
        var newNode = Node(data)

        newNode.next = head
        head = newNode
    }



    fun removeFirst () {
        head = head?.next
    }


}


fun main() {

    var ll = LinkedList()

    ll.add(20)
    ll.add(22)
    ll.add(23)
    ll.add(22)
    ll.addFirst(2)
    ll.display()




}