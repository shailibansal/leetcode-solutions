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
    public int length(ListNode head)
    {
        ListNode temp= head;
        int n=0;
        while(temp != null)
        {
            n++;
            temp= temp.next;
        }
        return n;
    }
    public ListNode rotateRight(ListNode head, int k) {
        if(head== null || k==0 || head.next== null)
        {
            return head;
        }
        int n= length(head);
        if(n==1)
        {
            return head;
        }
        k= k%n;
        ListNode temp= head;
        while(temp.next != null)
        {
            temp= temp.next;
        }
        temp.next= head;
        ListNode tail= head;
        for(int i=1; i<n-k; i++)
        {
            tail= tail.next;
        }
        ListNode newH= tail.next;
        tail.next= null;
        return newH;
    }
}