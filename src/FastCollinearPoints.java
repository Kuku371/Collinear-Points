import java.util.Arrays;

/******************************************************************************
 *  FastCollinearPoints.java                          *** STUDENT FILE ***
 *
 *  Finds every maximal line segment that connects 4 or more points, using
 *  a sorting-based algorithm that is much faster than brute force.
 *
 *  THE IDEA
 *  Given a point p, decide whether p is part of a set of 4 or more
 *  collinear points:
 *    1. Think of p as the origin.
 *    2. For each other point q, find the slope it makes with p.
 *    3. Sort the other points by the slope they make with p.
 *    4. Check whether any 3 or more ADJACENT points in the sorted order
 *       have equal slopes with p. If so, those points together with p
 *       are collinear.
 *  Repeat for every point p.
 *
 *  REQUIREMENTS
 *  - Include each MAXIMAL line segment exactly once. If 5 points are on a
 *    segment in the order p -> q -> r -> s -> t, include either p -> t or
 *    t -> p (but not both), and do not include sub-segments such as p -> s
 *    or q -> t.
 *  - Unlike BruteCollinearPoints, the input MAY contain 5 or more
 *    collinear points.
 *  - Throw an IllegalArgumentException if the argument to the constructor
 *    is null, if any point in the array is null, or if the argument
 *    contains a repeated point.
 *  - Do NOT mutate the array passed to the constructor. Make a copy.
 *  - segments() must not let the caller change your data (return a copy).
 *
 *  PERFORMANCE
 *  - Time proportional to n^2 log n in the worst case.
 *  - Space proportional to n plus the number of segments returned.
 *
 *  HINT: Arrays.sort() is STABLE for arrays of objects. If you sort the
 *  points by natural order (compareTo) first, and then by slope, the points
 *  with equal slopes stay in natural order. That makes it easy to find a
 *  segment's endpoints and to avoid adding the same segment more than once.
 *
 *  You may only use these methods on Point: compareTo(), slopeTo(),
 *  slopeOrder(), and toString(). You may use java.util.Arrays and
 *  java.util.ArrayList.
 ******************************************************************************/
public class FastCollinearPoints {

    // TODO: add your instance variables here

    /**
     * Finds all maximal line segments containing 4 or more points.
     *
     * @param  points the array of points
     * @throws IllegalArgumentException if points is null, contains null,
     *         or contains a repeated point
     */
    int ct=0;
    LineSegment[] works;
    public FastCollinearPoints(Point[] points) {
        if (points==null) throw new IllegalArgumentException();
        int size = points.length;
        works = new LineSegment[100*size];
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
            Point[] newpoints = new Point[size];
            for (int i=0; i<size; i++){
                newpoints[i]=npoints[i];
            }
            Arrays.sort(newpoints, points[a].slopeOrder());
            Point p = points[a];
            int i=1;
            while (i<size-1){
                int ctr=i;
                while (ctr < size){
                    if (p.slopeTo(newpoints[ctr])==p.slopeTo(newpoints[i])){
                        ctr++;
                    }
                    else break;
                }
                ctr--;

                if (ctr-i>=2 && p.compareTo(newpoints[i])<0){
                    works[ct] = new LineSegment(p, newpoints[ctr]);
                    ct++;
                }

                i=ctr+1;
                }


            }
    }

    /**
     * Returns the number of line segments.
     */
    public int numberOfSegments() {
        return ct;
    }

    /**
     * Returns the line segments, each one exactly once.
     */
    public LineSegment[] segments() {
        LineSegment[] seg = new LineSegment[ct];
        for (int j=0; j<ct; j++){
            seg[j] = works[j];
        }
        return seg;
    }
}
