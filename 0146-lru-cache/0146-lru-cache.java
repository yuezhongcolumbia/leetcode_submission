class LRUCache {
    // 1. put operation:
    //     a. access
    //     b. check exist:
    //         if(exist){
    //             access
    //             update node
    //             remove it
    //             attach to the front
    //         } else {
    //             create
    //             update hashmap
    //             attach to the front
    //         }
    // 2. get operation:
    //     check exist:
    //     remove it 
    //     attach to the front
    //     return

    // 3. what we need:
    //     1. O(1)access:  hashmap ( Integer  ,node)
    //     2. track who is LRU
    //     3. move operated node to the front: double linked list
    static class Node{
        int key;
        int val;
        Node prev;
        Node next;
        public Node(){
            this.key = -1;
            this.val = -1;
            prev = null;
            next = null;
        }
        public Node(int key, int val){
            this.key = key;
            this.val = val;
            prev = null;
            next = null;
        }
    }

    static class DoubleLinkedList{
        private Node start;
        private Node end;
        public DoubleLinkedList(){
            start = new Node();
            end = new Node();
            start.next = end;
            end.prev = start;
        }
        public void addNew(Node node){
            Node last = end.prev;
            last.next = node;
            node.prev = last;
            node.next = this.end;
            this.end.prev = node;
        }

        public Node delete(Node node){
            Node nodePrev = node.prev;
            Node nodeNext = node.next;
            nodePrev.next = nodeNext;
            nodeNext.prev = nodePrev;
            return node;
        }
        public void moveToFront(Node node){
            delete(node);
            addNew(node);
        }
        public Node evict(){
            if (start.next == end){
                throw new RuntimeException();
            }
            return delete(start.next);
        }
    }

    private DoubleLinkedList linkedList;
    private Map<Integer, Node> map;
    int capacity;
    public LRUCache(int capacity) {
        linkedList = new DoubleLinkedList();
        map = new HashMap<>();
        this.capacity = capacity;
    }
    
    public int get(int key) {
        if (!map.containsKey(key)){
            return -1;
        }
        Node node = map.get(key);
        linkedList.moveToFront(node);
        return node.val;
    }
    
    public void put(int key, int value) {
        if (!map.containsKey(key)){
            Node newNode = new Node(key, value);
            map.put(key, newNode);
            linkedList.addNew(newNode);
            if (map.size() > capacity){
                Node deleted = linkedList.evict();
                map.remove(deleted.key);
            }
        } else {
            Node node = map.get(key);
            node.val = value;
            linkedList.moveToFront(node);
        }
    }
    
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */