
class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer , Integer> indexMap = new HashMap<>();

        for(int i = 0; i < inorder.length; i ++){
            indexMap.put(inorder[i], i);
        }
        TreeNode root = buildTreehelper(preorder,inorder,indexMap,0,preorder.length-1,0,inorder.length-1);
        return root;
    }
    public TreeNode buildTreehelper(int[] preorder, int[] inorder,HashMap<Integer , Integer> indexMap , int preS,int preE , int intS,int intE){
        if(preS > preS || intS > intE){
            return null;
        }



        int rootval = preorder[preS];
        TreeNode root = new TreeNode(rootval);


        int inIdx = indexMap.get(rootval);
        int leftSize = inIdx - intS ;

        root.left = buildTreehelper(preorder,inorder,indexMap,preS + 1,preS + leftSize,intS, inIdx - 1);
        root.right = buildTreehelper(preorder,inorder,indexMap,preS + leftSize + 1 ,preE,inIdx + 1,intE);

        return root;

 



    }
}