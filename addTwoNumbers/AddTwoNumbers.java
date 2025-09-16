package addTwoNumbers;

public class AddTwoNumbers {
    /**
     * Definition for singly-linked list.
     * struct ListNode {
     * int val;
     * ListNode *next;
     * ListNode() : val(0), next(nullptr) {}
     * ListNode(int x) : val(x), next(nullptr) {}
     * ListNode(int x, ListNode *next) : val(x), next(next) {}
     * };
     */
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode returnList = new ListNode();

        boolean isRemainder = false;

        while (l1 != null || l2 != null) {
            int val = l1.val + l2.val;

            if (isRemainder) {
                val++;
            }

            returnList = addValueToEndOfListNode(returnList, val % 10);

            isRemainder = false;

            if (val >= 10) {
                isRemainder = true;
            }

            l1 = l1.next;
            l2 = l2.next;
        }

        return returnList;
    }

    private ListNode addValueToEndOfListNode(ListNode listNode, int newValue) {
        ListNode currentNode = listNode;

        while (currentNode.next != null) {
            currentNode = currentNode.next;
        }

        currentNode = new ListNode(newValue, new ListNode());

        return currentNode;
    }
}
