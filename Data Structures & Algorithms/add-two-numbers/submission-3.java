/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        if(l1 == null && l2 == null) return null;

        ListNode head = null;
        ListNode temp = head;

        ListNode ptr1 = l1;
        ListNode ptr2 = l2;
        int carry = 0;
        int n = 0;
        while(ptr1 != null || ptr2 != null){
            int n1,n2;
            if(ptr1 == null){
                n1 = 0;
            }else{
                n1 = ptr1.val;
            }
            if(ptr2 == null){
                n2 = 0;
            }else{
                n2 = ptr2.val;
            }
            int sum = n1 + n2 + carry;
            carry = 0;
            if(sum > 9){
                carry++;
                sum -=10;
            }
            ListNode ptr = new ListNode(sum);
            if(head == null){
                head = ptr;
                temp = head;
            }else{
                temp.next = ptr;
                temp = temp.next;
            }
            if(ptr1 != null) ptr1 = ptr1.next;
            if(ptr2 != null) ptr2 = ptr2.next;
        }
        if(carry != 0){
            ListNode ptr = new ListNode(1);
            temp.next = ptr;
        }
        return head;
    }
}
