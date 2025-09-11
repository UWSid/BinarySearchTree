public class main {
    public static void main(String[] args) {
        BinarySearchTree<String> tree = new BinarySearchTree<>();
        String[] arrString = {"this","is a", "list of", "strings"};
        for(String str : arrString){
            tree.insert(str);
        }
        System.out.println(tree.root.toInOrderString());
    }
}
