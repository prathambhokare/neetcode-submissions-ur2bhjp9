/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        Collections.sort(intervals, (a,b)-> {
            if (a.start!=b.start) {
                return a.start-b.start;
            }
            return a.end-b.end;
        });
        PriorityQueue<Interval> meet=new PriorityQueue<>((a,b)-> {
            return a.end-b.end;
        });
        for (int i=0;i<intervals.size();i++) {
            if (!meet.isEmpty() && meet.peek().end<=intervals.get(i).start) {
                meet.poll();
                meet.add(intervals.get(i));
            }
            else {
                meet.add(intervals.get(i));
            }
        }
        return meet.size();
    }
}

// `