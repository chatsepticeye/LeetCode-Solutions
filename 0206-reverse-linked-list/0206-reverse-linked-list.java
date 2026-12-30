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
    public ListNode reverseList(ListNode head) {
    //     Node t=head;
    //     ArrayList<Node>>arr=new ArrayList<>();
    //     while(t!=null){
    //         arr.add(t);
    //         t=t.next;
    //     }
    //     int n=arr.size();
    //     for(int i=n-1;i>=1;i--){
    //         arr.get(i).next=arr.get(i-1);
    //     }
    //     arr.get(0).next=null;
    //     return arr.get(n-1);
    // }
    // }
    // Node curr=head;[iterative]
    // Node prev=null;
    // Node fwd=null;
    // while(curr!=null){
    //     fwd=curr.next;
    //     curr.next=prev;
    //     prev=curr;
    //     curr=fwd;
    // }
    // return prev;
    // }
    //recursion 
       if(head==null || head.next==null) return head;
       ListNode newhead=reverseList(head.next);
       head.next.next=head;
       head.next=null;
       return newhead;
}
}
