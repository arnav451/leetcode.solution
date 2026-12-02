class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
     HashMap<String,Integer>map=new HashMap<>();
     List<String>result=new ArrayList<>();
     for(int i=0;i<list1.length;i++){
        map.put(list1[i],i);
     }   
     int min=Integer.MAX_VALUE;
     for(int i=0;i<list2.length;i++){
       if(map.containsKey(list2[i])){
        if(map.get(list2[i])+i < min){
            min=i+map.get(list2[i]);
            result=new ArrayList<>();
            result.add(list2[i]);
        }else if(map.get(list2[i])+i==min){
            result.add(list2[i]);
        }
       } 
     }
     String[] ans=new String[result.size()];
     for(int i=0;i<result.size();i++){
        ans[i]=result.get(i);
     }
     return ans;
    }
}