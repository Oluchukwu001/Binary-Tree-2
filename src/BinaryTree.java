import java.util.Scanner;

public class BinaryTree {
    public BinaryTree(){}
    private class Node{
        int value;
        Node right;
        Node left;
        public Node(int value){
            this.value=value;
        }
    }
    private Node root;

//    insert
    public void insert(Scanner scanner){
        System.out.println("Enter the root node :");
        int value=scanner.nextInt();
        root=new Node(value);
        populate(scanner,root);
    }
    private void populate(Scanner scanner,Node node){
        scanner.nextLine();
        System.out.println("Do you want insert at the left of "+node.value);
        String ans=scanner.nextLine();
        boolean left = switch (ans) {
            case "yes" -> true;
            case "no" -> false;
            default -> false;
        };
        if(left){
            scanner.nextLine();
            System.out.println("Enter the left value of "+node.value);
            int value=scanner.nextInt();
            node.left=new Node(value);
            populate(scanner,node.left);
        }
        System.out.println("Do you want to insert at the right of "+ node.value);
        String answer=scanner.nextLine();
        boolean right =switch (answer){
            case "yes" ->true;
            case "no"->false;
            default -> false;

        };
        if(right){
            System.out.println("Enter the right value of "+node.value);
            int value=scanner.nextInt();
            node.right=new Node(value);
            populate(scanner,node.right);
        }

    }

    public void displayTree(){
        displayTree(root,"");
    }

    private void displayTree(Node node, String index) {
        if(node==null){
            return;
        }
        System.out.println(index+node.value);
        displayTree(node.left,index+"\t");
        displayTree(node.right,index+"\t");
    }


    public void  prettyDisplay(){
        prettyDisplay(root,0);
    }

    private void prettyDisplay(Node node, int level) {
        if(node==null){
            return;
        }
        prettyDisplay(node.right,level+1);
        if(level!=0){
            for (int i = 1; i < level; i++) {
                System.out.print("\t\t");
            }
            System.out.println("|------>"+node.value);
        }else{
            System.out.println(node.value);
        }
        prettyDisplay(node.left,level+1);
    }

}
