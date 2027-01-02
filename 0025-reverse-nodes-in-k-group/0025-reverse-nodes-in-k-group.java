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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next=head;
        ListNode prev = dummy;

        while(true){
        ListNode kth = prev;
        for(int i=0;i<k && kth!=null ;i++){
            kth=kth.next;
        }

        if(kth==null) break;

        ListNode groupNext = kth.next;
        ListNode curr = prev.next;
        ListNode before = groupNext;

        while(curr!=groupNext){
            ListNode next = curr.next;
            curr.next = before;
            before = curr;
            curr = next;
        }

        ListNode oldGroupHead = prev.next;
        prev.next = kth;
        prev = oldGroupHead;
    }
    return dummy.next;
    }
}