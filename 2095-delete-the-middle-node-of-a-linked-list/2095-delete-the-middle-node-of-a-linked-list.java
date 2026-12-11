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
    public ListNode deleteMiddle(ListNode head) {

        if(head == null || head.next == null) return null;
        
        ListNode temp = head;
        int l = 0;

        while(temp != null){
            temp = temp.next;
            l++;
        }
        int m = l/2;

        temp = head;
        for(int i = 1; i < m; i++){
            temp = temp.next;
        }
        if(temp.next == null) temp.next = null;
         else temp.next = temp.next.next;

        return head;
    }
}