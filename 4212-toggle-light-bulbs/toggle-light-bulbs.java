class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeSet<Integer> set = new TreeSet<>();
        for(int num : bulbs){
            if(set.contains(num)){
                set.remove(num);
            }
            else{
                set.add(num);
            }    
        }

        List<Integer> list = new ArrayList<>();
        for(int num : set){
            list.add(num);
        }
        return list;
    }
}