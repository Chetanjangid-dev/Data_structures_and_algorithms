class Solution {
    public int numRescueBoats(int[] people, int limit) {
     Arrays.sort(people);
     int min_weight = 0;
     int max_weight= people.length-1;
     int count=0;
     while(min_weight<=max_weight){
        if(people[min_weight] + people[max_weight] <= limit){
             min_weight++;
        }
        max_weight--;
        count++;
     }
     return count;
    }
}