package com.epam.rd.autotasks;

import java.util.*;

class CycleSwap {
    static void cycleSwap(int[] array) {
        cycleSwap(array, 1);
    }

    static void cycleSwap(int[] array, int shift) {
        //right shift
        int[] tmp = Arrays.copyOf(array, array.length);
        for (int i = 0; i < array.length; i++) {
            array[i] = tmp[(i + array.length - shift) % array.length];
        }
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int input = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer> fails = new ArrayList<Integer>();
        for (int i = 3; i < 10; i++) {
            map.put(i,0);
        }
        do {

            try {

                int a1;
                int a2 = ((int) (Math.random() * 7) + 3);

                if (fails.isEmpty()) {
                    a1 = ((int) (Math.random() * 7) + 3);
                } else {
                    int ix = ((int) (Math.random() * (fails.size()-1)));
                    a1 = fails.get(ix);
                }

                System.out.println(a1 + "*" + a2 + "=");
                input = scanner.nextInt();

                if (input != a1 * a2) {
                    fails.add(a1);
                    fails.add(a2);
                    System.out.println(a1 * a2 + "\n");
                    map.put(a1, map.get(a1) + 1);
                    map.put(a2, map.get(a2) + 1);
                }

            }catch (Exception e){
                System.out.println(e.toString());
            }

        } while (input != -1);
        System.out.println(map.keySet());
        System.out.println(map.values());
    }
}
