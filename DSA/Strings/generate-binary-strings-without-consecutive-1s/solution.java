class Solution {
    public List<String> generateBinaryStrings(int n) {
        List<String> ans = new ArrayList<>();
        solve(n , "" , false , ans);
        return ans;
        
    }
    public void solve(int n , String s, Boolean lastone ,  List<String> ans){

        if(n == 0 ){
            ans.add(s);
            return;
        }

        solve(n-1, s+"0", false, ans);
        if(!lastone){
            solve(n-1, s+"1" , true, ans);
        }
    }
}