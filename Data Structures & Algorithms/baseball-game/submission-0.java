class Solution {
    public int calPoints(String[] operations) {
        ArrayList<Integer> finalList = new ArrayList<Integer> ();
        
        for (int i = 0; i<operations.length; i++) {
            if (operations[i].equals("+")) {
                finalList.add(finalList.get(finalList.size()-1) + finalList.get(finalList.size()-2));
                continue;
            }
            if (operations[i].equals("D")) {
                finalList.add(finalList.get(finalList.size()-1)*2);
                continue;
            }
            if(operations[i].equals("C")) {
                finalList.remove(finalList.size()-1);
                continue;
            }
            finalList.add(Integer.parseInt(operations[i]));

        } 
        int sum = 0;
        for (int each : finalList) {
            sum+=each;
        }
        return sum;
    }
}