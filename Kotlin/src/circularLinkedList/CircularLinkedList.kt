package circularLinkedList


class  CircularNode (
    var data : Int,
    var next : CircularNode? = null
)

class CircularLinkedList {

    var head : CircularNode? = null

    fun add (data: Int){
        val newNode = CircularNode(data)

        if (head ==null){
            head = newNode
            newNode.next = head

            return
        }

        var current = head

        while (current?.next != head){

            current = current?.next

        }

        current?.next = newNode
        newNode.next = head

    }

    fun display() {

      if (head == null) {
          println("List is empty")

          return
      }

        var current = head

         do {
             print("${current?.data} ->")
             current = current?.next
         }
             while (current != head)
             print("back to head")


    }



}