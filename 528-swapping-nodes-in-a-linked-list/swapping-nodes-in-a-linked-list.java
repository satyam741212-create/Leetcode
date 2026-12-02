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
    public ListNode swapNodes(ListNode head, int k) {
       ListNode slow=head;
       ListNode fast=head;
       int len=0;
       ListNode temp=head;
       while(temp !=null){
        temp=temp.next;
        len++;
       }
       for(int i=1;i<k;i++){
        slow =slow.next;
       }
       for(int i=1;i<len-k+1;i++){
        fast=fast.next;
       }
       int swap=fast.val;
       fast.val=slow.val;
       slow.val=swap;  
       return head;
    }
}