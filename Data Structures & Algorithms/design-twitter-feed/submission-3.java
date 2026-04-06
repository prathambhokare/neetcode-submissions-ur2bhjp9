class Twitter {

    Map<Integer,Set<Integer[]>> userTwitterMap;
    Map<Integer,Set<Integer>> userIdListMap;
    int count=0;
    public Twitter() {
        this.userTwitterMap=new HashMap<>();
        this.userIdListMap=new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        Set<Integer[]> set=userTwitterMap.getOrDefault(userId,new HashSet<>());
        set.add(new Integer[]{tweetId,count});
        count=count+1;
        userTwitterMap.put(userId,set);
        follow(userId,userId);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Integer[]> pq=new PriorityQueue<>((a,b)->{
            return b[1]-a[1];
        });
        Set<Integer> set=userIdListMap.getOrDefault(userId,new HashSet<>());
        for (Integer user : set) {
            pq.addAll(userTwitterMap.getOrDefault(user,new HashSet<>()));
        }
        List<Integer> newsFeedList=new ArrayList<>();
        while (!pq.isEmpty() && newsFeedList.size()<10) {
            int tweetId=pq.peek()[0];
            newsFeedList.add(tweetId);
            pq.poll();
        }
        // Collections.sort(newsFeedList);
        return newsFeedList;
    }
    
    public void follow(int followerId, int followeeId) {
        Set<Integer> set=userIdListMap.getOrDefault(followerId,new HashSet<>());
        set.add(followerId);
        set.add(followeeId);
        userIdListMap.put(followerId,set);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if (followerId==followeeId) {
            return;
        }
        Set<Integer> set=userIdListMap.getOrDefault(followerId,new HashSet<>());
        set.remove(followeeId);
        userIdListMap.put(followerId,set);
    }
}
