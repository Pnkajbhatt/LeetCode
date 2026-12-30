 
class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        ArrayList<String> ls = new ArrayList<>();

        pth(ls,root,"");
        return ls;
    }
    public void pth(List<String> ls,TreeNode root,String s ){
        if(root == null) return;

        if(root.left == null && root.right == null){
            s+=root.val;
            ls.add(s);
            return;
        }

        s+=root.val;

        pth(ls,root.left,s+"->");
        pth(ls,root.right,s+"->");
    }
}