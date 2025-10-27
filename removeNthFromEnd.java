class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {



        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode prev = dummy;
        ListNode fp = dummy;
        ListNode sp = dummy;

        for (int i = 1; i < n; i++) {
            fp = fp.next;
        }


        while (fp != null && fp.next != null) {
            fp = fp.next;
            prev = sp;
            sp = sp.next;
        }
        prev.next = prev.next.next;

        return dummy.next;
        
    }
}
