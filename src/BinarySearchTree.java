import java.util.Random;

public class BinarySearchTree<T extends Comparable<T>> implements SortedCollection<T>{
    protected BinaryNode<T> root;

    BinarySearchTree() {
        this.root = null;
    }

    /**
     * Performs the naive binary search tree insert algorithm to recursively
     * insert the provided newNode (which has already been initialized with a
     * data value) into the provided tree/subtree. When the provided subtree
     * is null, this method does nothing.
     */
    protected void insertHelper(BinaryNode<T> newNode, BinaryNode<T> subtree) {
        // If the subtree is not null, insert newNode into the appropriate subtree
        if (subtree != null) {
            // If the newNode's data is less than or equal to the subtree's data, recurse into the left side
            if(newNode.getData().compareTo(subtree.getData()) <= 0){
                // If the left subtree is null, insert newNode into the left subtree
                if(subtree.getLeft() == null){
                    subtree.setLeft(newNode);
                } else {
                    // If the left subtree is not null, continue to recurse into the left subtree
                    this.insertHelper(newNode, subtree.getLeft());
                }
            }
            else{
                // If the right subtree is null, recurse into the right subtree
                if(subtree.getRight() == null){
                    // If the right subtree is null, insert a newNode into the right subtree
                    subtree.setRight(newNode);
                } else {
                    // If the right subtree is not null, continue to recurse into the right subtree
                    this.insertHelper(newNode, subtree.getRight());
                }
            }
        }
    }

    @Override
    public void insert(T data) throws NullPointerException {
        if(data == null){
            throw new NullPointerException("Cannot insert null data into a BinarySearchTree");
        }
        if (this.root == null) {
            this.root = new BinaryNode<>(data);
        }
        else{
            BinaryNode<T> newNode = new BinaryNode<>(data);
            this.insertHelper(newNode, this.root);
        }
    }

    @Override
    public boolean contains(Comparable<T> data) throws NullPointerException {
        if(data == null){
            throw new NullPointerException("Cannot check for null data in a BinarySearchTree");
        }
        return this.containsHelper(data, this.root);
    }

    private boolean containsHelper(Comparable<T> data, BinaryNode<T> subtree){
        if(subtree != null){
            if(subtree.getLeft() != null && data.compareTo(subtree.getLeft().getData()) < 0){
                return containsHelper(data, subtree.getLeft());
            }
            else if (subtree.getRight() != null && data.compareTo(subtree.getLeft().getData()) > 0){
                return containsHelper(data, subtree.getRight());
            }
            else{
                return true;
            }
        }
        return false;
    }

    @Override
    public int size() {
        return sizeHelper(this.root);
    }

    private int sizeHelper(BinaryNode<T> subtree){
        if(subtree == null){
            return 0;
        }
        return 1 + sizeHelper(subtree.getLeft()) + sizeHelper(subtree.getRight());
    }

    @Override
    public boolean isEmpty() {
        return this.root == null;
    }

    @Override
    public void clear() {
        this.root = null;
    }


    static boolean test1(BinarySearchTree<Integer> tree, BinarySearchTree<String> tree2){
        // Populating the tree with integers 0-9 in order
        for (int i = 0; i < 10; i++) {
            tree.insert(i);
        }

        boolean test1 = tree.root.toInOrderString().equals("[ 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 ]");
        tree.clear();

        // Populating the tree with random integers
        int[] arr = new int[]{1,4,2,5,8,6,9,0,3,7,10};
        for (int j : arr) {
            tree.insert(j);
        }

        // Checking that every single node has the correct data value in order
        test1 = test1 && tree.root.toInOrderString().equals("[ 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 ]");
        // Checking that the tree is in level order
        test1 = test1 && tree.root.toLevelOrderString().equals("[ 1, 0, 4, 2, 5, 3, 8, 6, 9, 7, 10 ]");

        // Populating the tree with random Strings
        String[] arrString = {"this","is a", "list of", "strings"};
        for (String str : arrString) {
            tree2.insert(str);
        }


        return test1;
    }

    static boolean test2(BinarySearchTree<Integer> tree, BinarySearchTree<String> tree2){
        // Populating the tree with random integers
        int[] arr = new int[]{7, 2, 9, 4, 7, 10, 6, 8, 5, 3};
        for (int num : arr) {
            tree.insert(num);
        }

        // Populating the tree with random Strings
        String[] arrString = {"this","is a", "list of", "strings"};
        for (String str : arrString) {
            tree2.insert(str);
        }

        // Testing that we can find any integer node in the tree
        boolean test11 = true;
        for (int num : arr) {
            // Checking at every insertion that the node exists in the tree
            test11 = test11 && tree.contains(num);
        }

        // // Testing that we can find any String node in the tree
        boolean test21 = true;
        for (String str : arrString) {
            // Checking at every insertion that the node exists in the tree
            test21 = test21 && tree2.contains(str);
        }


        return test11 && test21;
    }

    static boolean test3(BinarySearchTree<Integer> tree, BinarySearchTree<String> tree2){
        // Testing the size with integers when the tree is not empty
        Random rand = new Random();
        int random_integer = rand.nextInt(15);
        boolean test1 = true;
        for (int i = 0; i < random_integer; i++) {
            // Checking at every insertion that the size was calculated correctly
            tree.insert(rand.nextInt(100));
            test1 = tree.size() == i+1;
        }
        test1 = test1 && tree.size() == random_integer;

        // Testing the size with integers when the tree is empty
        tree.clear();
        test1 = test1 && tree.isEmpty() && tree.size() == 0;

        // Testing with strings
        String[] arr = {"this","is a", "list of", "strings"};
        boolean test2 = true;
        for (int i = 0; i < arr.length; i++) {
            // Checking at every insertion that the size was calculated correctly
            tree2.insert(arr[i]);
            test2 = tree2.size() == i+1;
        }
        test2 = test2 && tree2.size() == arr.length;

        // Testing with strings when the tree is empty
        tree.clear();
        test2 = test2 && tree.isEmpty() && tree.size() == 0;

        return test1 && test2;
    }

    public static void main(String[] args) {
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        BinarySearchTree<String> tree2 = new BinarySearchTree<>();
        System.out.println(test1(tree, tree2) ? "Test 1 Pass : All nodes inserted in the correct order" : "Test 1 Failed : Nodes not inserted in the correct order");
        tree.clear();
        tree2.clear();
        System.out.println(test2(tree, tree2) ? "Test 2 Pass : All nodes found in trees" : "Test 2 Failed : Nodes not found in the trees");
        tree.clear();
        tree2.clear();
        System.out.println(test3(tree, tree2) ? "Test 3 Pass : All sizes calculated correctly and cleared properly" : "Test 3 Failed : Sizes not calculated correctly or cleared improperly");
    }

}