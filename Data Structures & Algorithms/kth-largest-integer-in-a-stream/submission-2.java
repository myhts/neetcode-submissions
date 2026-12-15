class KthLargest {
    // Take the min heap priority queue that keeps lowest element on top
    private PriorityQueue<Integer> minHeap;
    // total number of elements
    private int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.minHeap = new PriorityQueue<>();
        for(int i = 0; i < nums.length; i++) {
            minHeap.offer(nums[i]);
            if(minHeap.size() > k) {
                minHeap.poll();
            }
        }
    }
    
    public int add(int val) {
        minHeap.offer(val);

        if(minHeap.size() > k) {
            minHeap.poll();
        }

        return minHeap.peek();
    }
}
