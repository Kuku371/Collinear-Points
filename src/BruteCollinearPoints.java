import java.util.Arrays;

/******************************************************************************
 *  BruteCollinearPoints.java                         *** STUDENT FILE ***
 *
 *  Finds every line segment that connects exactly 4 points, by examining
 *  every combination of 4 points (brute force).
 *
 *  REQUIREMENTS
 *  - For each group of 4 collinear points p, q, r, s, check whether the
 *    slopes p->q, p->r, and p->s are all equal.
 *  - Include each line segment containing 4 points exactly once.
 *    If 4 points appear on a segment in the order p -> q -> r -> s, include
 *    either p -> s or s -> p (but not both), and do not include sub-segments
 *    such as p -> r or q -> r.
 *  - You may assume the input has NO 5 or more collinear points.
 *  - Throw an IllegalArgumentException if the argument to the constructor
 *    is null, if any point in the array is null, or if the argument
 *    contains a repeated point.
 *  - Do NOT mutate the array passed to the constructor. Make a copy.
 *  - segments() must not let the caller change your data: if the caller
 *    modifies the returned array, the next call to segments() must still
 *    return the correct segments.
 *
 *  PERFORMANCE
 *  - Time proportional to n^4 in the worst case.
 *  - Space proportional to n plus the number of segments returned.
 *
 *  You may only use these methods on Point: compareTo(), slopeTo(),
 *  slopeOrder(), and toString(). You may use java.util.Arrays and
 *  java.util.ArrayList.
 ******************************************************************************/
public class BruteCollinearPoints {

    // TODO: add your instance variables here

    /**
     * Finds all line segments containing 4 points.
     *
     * @param  points the array of points
     * @throws IllegalArgumentException if points is null, contains null,
     *
     *      or contains a repeated point
     */
    int i = 0;
    LineSegment[] works;
    public BruteCollinearPoints(Point[] points) {
        if (points==null) throw new IllegalArgumentException();
        int size = points.length;
        works = new LineSegment[size];
        for (int a=0; a<size; a++){
            if (points[a]==null){
                throw new IllegalArgumentException();
            }
        }
        Point[] npoints = new Point[size];
        for (int a=0; a<size; a++){
            npoints[a] = points[a];
        }

        Arrays.sort(npoints);
        for (int a=0; a<size-1; a++){
            if (npoints[a].compareTo(npoints[a+1])==0){
                throw new IllegalArgumentException();
            }
        }
        for (int a=0; a<size; a++){
            for (int b=a+1; b<size; b++){
                for (int c=b+1; c<size; c++){
                    for (int d=c+1; d<size; d++){
                        if (npoints[a].slopeTo(npoints[b])==npoints[b].slopeTo(npoints[c]) && npoints[b].slopeTo(npoints[c])==npoints[c].slopeTo(npoints[d])){
                            works[i] = new LineSegment(npoints[a],npoints[d]);
                            i++;
                        }
                    }
                }
            }
        }
    }

    /**
     * Returns the number of line segments.
     */
    public int numberOfSegments() {
        return i;
    }

    /**
     * Returns the line segments, each one exactly once.
     */
    public LineSegment[] segments() {
        LineSegment[] seg = new LineSegment[i];
        for (int j=0; j<i; j++){
            seg[j] = works[j];
        }
        return seg;
    }
}
