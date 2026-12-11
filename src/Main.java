
import java.util.*;

class Main {

  public static void Arrays_day2() {

        /*
        int[] arr = {5, 2, 8, 1, 9, 2};
        int[] arr2 = {5, 2, 8, 1, 9, 2};

        System.out.println(Arrays.toString(arr));

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        System.out.println(Arrays.binarySearch(arr, 8));

        System.out.println(Arrays.equals(arr, arr2));

        int[] copy = Arrays.copyOf(arr, arr.length);
        System.out.println(Arrays.toString(copy));

        int[] copy2 = Arrays.copyOfRange(arr, 1, 4);
        System.out.println(Arrays.toString(copy2));

        Arrays.fill(arr2, 10);
        System.out.println(Arrays.toString(arr2));

        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};

        System.out.println(Arrays.compare(a, b));

        System.out.println(Arrays.mismatch(a, b));

        int[][] matrix = {{1, 2}, {3, 4}};
        System.out.println(Arrays.deepToString(matrix));

        int[][] matrix2 = {{1, 2}, {3, 4}};
        System.out.println(Arrays.deepEquals(matrix, matrix2));

        int[] nums = {1, 2, 3, 4, 5};
        Arrays.parallelSort(nums);
        System.out.println(Arrays.toString(nums));

        int[] prefix = {1, 2, 3, 4, 5};
        Arrays.parallelPrefix(prefix, (x, y) -> x + y);
        System.out.println(Arrays.toString(prefix));

        int[] generated = new int[5];
        Arrays.setAll(generated, i -> i * 2);
        System.out.println(Arrays.toString(generated));

        int[] streamArr = {10, 20, 30};
        System.out.println(Arrays.stream(streamArr).sum());
        System.out.println(Arrays.stream(streamArr).max().getAsInt());
        System.out.println(Arrays.stream(streamArr).min().getAsInt());
        System.out.println(Arrays.stream(streamArr).average().getAsDouble());
        System.out.println(Arrays.stream(streamArr).count());

        int[] merged = Arrays.copyOf(a, a.length + b.length);
        System.arraycopy(b, 0, merged, a.length, b.length);
        System.out.println(Arrays.toString(merged));
        */
  }

  public static void collections_day3() {

        /*
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);

        ArrayList<Integer> b = new ArrayList<>();
        b.add(0, 70);
        b.add(1, 40);
        b.add(2, 50);

        a.addAll(b);

        System.out.println(a.get(0));
        a.set(0, 90);
        System.out.println(a.get(0));

        a.remove(Integer.valueOf(20));
        System.out.println(a);

        System.out.println(a.contains(20));

        a.removeAll(b);
        System.out.println(a);

        a.clear();
        System.out.print(a.isEmpty());
        */

    //---------------------------//

        /*
        LinkedList<Integer> link = new LinkedList<>();

        link.add(10);
        link.add(30);
        link.add(50);

        link.addFirst(11);
        link.addLast(13);
        link.add(1, 30);

        System.out.println(link.get(2));
        System.out.println(link);
        System.out.println(link.getFirst());
        System.out.println(link.getLast());

        link.removeFirst();
        link.set(0, 100);
        link.removeLast();

        link.set(link.toArray().length - 1, 1000);

        System.out.println(link);
        */

    //---------------------------//

        /*
        Vector<Integer> v = new Vector<>();

        v.add(10);
        v.add(20);
        v.add(30);

        System.out.println(v.firstElement());
        System.out.println(v.lastElement());
        System.out.println(v.elementAt(1));
        System.out.println(v.contains(30));
        System.out.println(v.capacity());
        System.out.println(v.size());
        System.out.println(v.get(0).compareTo(v.get(1)));
        */

    //---------------------------//

        /*
        Stack<Integer> s = new Stack<>();

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);

        s.pop();

        System.out.println(s.peek());
        System.out.println(s);
        System.out.println(s.size());
        System.out.println(s.isEmpty());
        System.out.println(s.search(20));
        System.out.println(s.get(0));

        s.clear();
        System.out.println(s);
        */

    //---------------------------//

        /*
        Stack<Integer> st = new Stack<>();
        Vector<Integer> ve = new Stack<>();
        */

    //----------------------------------------------------//

        /*
        HashSet<Integer> h = new HashSet<>();

        h.add(5);
        h.add(51);
        h.add(11);
        h.add(9);
        h.add(7);
        h.add(6);

        HashSet<Integer> i = new HashSet<>();

        i.add(66);
        i.add(55);
        i.add(56);
        i.add(71);

        System.out.println(h);
        System.out.println(i);

        h.addAll(i);
        System.out.println(h);

        h.add(null);
        i.add(null);

        System.out.println(h);
        System.out.println(i);

        h.addAll(i);
        System.out.println(h);

        h.addAll(Arrays.asList(5, 6, 7, 8));
        System.out.println(h);
        */

    //--------------------------------------//

    // System.out.println(new HashSet<>());
  }

  public static void main(String[] args) {

    collections_day3();

  }
}
