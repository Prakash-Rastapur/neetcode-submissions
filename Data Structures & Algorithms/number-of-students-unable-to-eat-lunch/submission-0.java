class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int len = students.length;
        int res = len;
        int []count = new int[2];
        for (int i = 0; i <len; i++) {
            count[students[i]]++;
        }
        for (int i =0 ; i < len; i++) {
            if(count[sandwiches[i]] >0) {
                res--;
                count[sandwiches[i]]--;
            } else {
                break;
            }
        }
        return res;
    }
}