package doublyLinkedList

class DoublyNode(

    var data : Int,
    var next: DoublyNode? = null,
    var prev: DoublyNode? = null


)

class DoublyLinkedList {
    var head : DoublyNode? = null

    fun add (data: Int) {

        var newNode = DoublyNode(data)
        if (head == null){
            head = newNode
            return
        }

        var current = head

        while (current?.next != null){
            current = current.next


        }

        current?.next = newNode
        newNode.prev = current


    }


    fun displayForward( ) {

        var current = head
        while (current != null){
            print("${current.data}")
            current = current.next
        }

        print("List printned forward way. ")
    }


    fun displayBackward( ) {

        var current = head


        while (current?.next != null){

            current = current.next
        }

        while (current != null) {


            print("${current.data} -> ")
            current = current.prev


        }

        print("null")
    }

}

