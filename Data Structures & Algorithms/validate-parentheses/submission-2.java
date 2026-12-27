class Solution {
    public boolean isValid(String s) {
        char arr[]  = s.toCharArray();
        int len = arr.length;
        ArrayList<Character> stack = new ArrayList<>();
        int i =0;
        Set<Character> open = Set.of('[', '{', '(');
        Set<Character> close = Set.of(']', '}', ')');
        if (close.contains(arr[0])) return false;
        while (i<len) {
            if (open.contains(arr[i])) {
                stack.add(arr[i]);
            }
            if (close.contains(arr[i])) {
                if(stack.size()==0) return false;
                Character now = stack.get(stack.size()-1);
                if(!isRightClosure(now, arr[i])) {
                    return false;
                } else 
                    stack.remove(stack.size()-1);
            }
            i++;
        }
        if(stack.size()>0) {return false;}
        return true;
    }
    private Boolean isRightClosure(char a, char b) {
        if (a == '['  && b == ']') return true;
        if (a== '{'  && b == '}') return true;
        if (a =='('  && b == ')') return true;
        return false;
    }
}
