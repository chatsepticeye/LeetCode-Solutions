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
    public ListNode swapPairs(ListNode head) {
        // if(head==null || head.next==null) return head;
        // ListNode d=new ListNode(-1);
        // d.next=head;
        // ListNode p=d;
        // while(head!=null && head.next!=null){
        //     ListNode f=head;
        //     ListNode s=head.next;
        //     p.next=s;
        //     f.next=s.next;
        //     s.next=f;
        //     p=f;
        //     head=f.next;
        // }
        // return d.next;
        //odd even method
        // if(head==null || head.next==null) return head;
        // ListNode odd=head;
        // ListNode even=head.next;
        // ListNode oddhead=odd;
        // ListNode evenhead=even;
        // while(even!=null && even.next!=null){
        //     odd.next=even.next;
        //     odd=odd.next;
        //     even=odd.next;
        //     even=even.next;
        // }
        // odd.next=null;
        // ListNode d=new ListNode(-1);
        // ListNode t=d;
        // odd=oddhead;
        // even=evenhead;
        // while(odd!=null && even!=null){
        //     ListNode nextodd=odd.next;
        //     ListNode nexteven=even.next;
        //     t=even;
        //     t=t.next;
        //     t.next=odd;
        //     t=t.next;
        //     odd=nextodd;
        //     even=nexteven;
            
       // }
        //t.next=odd;
        //return d.next;
        if(head==null || head.next==null){
            return head;
        }
        ListNode dummy=new ListNode(0);
        ListNode a=head;
        ListNode b=head.next;
        ListNode c=dummy;
        while(a!=null && b!=null){
            c.next=b;
            a.next=b.next;
            b.next=a;
            c=a;
            a=a.next;
            if(a!=null) b=a.next;
        }
        return dummy.next;


        

    }
}