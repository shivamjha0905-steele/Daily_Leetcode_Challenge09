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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode cc = head;
        int cnt = 0;
        while(cc != null){
            cnt++;
            cc = cc.next;
        }
         if(n == cnt){
            return head.next;
        }
        int m = cnt - n;
        ListNode temp = head;
        for(int i = 0; i < m -1; i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;
        return head;
    }
}