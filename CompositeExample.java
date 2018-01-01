public class CompositeExample {
    interface Item { long bytes(); }

    static class File implements Item {
        private final long size;
        File(long size) { this.size = size; }
        public long bytes() { return size; }
    }

    static class Directory implements Item {
        private final Item[] children;
        Directory(Item... children) { this.children = children.clone(); }
        public long bytes() {
            long total = 0;
            for (Item child : children) total += child.bytes();
            return total;
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println(new Directory(new File(5), new Directory(new File(7))).bytes());
    }
}
