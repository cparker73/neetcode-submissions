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

class Solution 
{
    public boolean hasCycle(ListNode head) 
    {
        int index = 0;

        if (head == null || head.next == null)
        {   
            index = -1;
            return false;
        }
        if (head.next == head)
        {
            index = 0;
            return true;
        }

        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null && fast.next.next != null)
        {
            fast = fast.next.next;
            if (fast == slow) return true;
            slow = slow.next;
            index++;
        }

        return false;
        
    }   
}
