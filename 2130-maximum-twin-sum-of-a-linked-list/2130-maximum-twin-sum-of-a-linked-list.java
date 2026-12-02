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
    public int pairSum(ListNode head) {
        ListNode t=head;
        ArrayList<Integer>arr=new ArrayList<>();
        while(t!=null){
            arr.add(t.val);
            t=t.next;
        }
        int i=0;
        int j=arr.size()-1;
        int m=0;
        while(i<j){
            int sum=arr.get(i)+arr.get(j);
            m=Math.max(m,sum);
            i++;
            j--; 
        }
         return m;
    }
}