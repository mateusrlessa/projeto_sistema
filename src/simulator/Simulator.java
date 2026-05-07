package simulator;

import java.util.*;

public class Simulator {

    public static int fifo(List<Integer> pages, int frames) {
        Set<Integer> set = new HashSet<>();
        Queue<Integer> q = new LinkedList<>();
        int faults = 0;
        for (int p : pages) {
            if (!set.contains(p)) {
                faults++;
                if (set.size() == frames) {
                    int removed = q.poll();
                    set.remove(removed);
                }
                set.add(p);
                q.offer(p);
            }
        }
        return faults;
    }

    public static int lru(List<Integer> pages, int frames) {
        Map<Integer, Integer> lastUsed = new HashMap<>();
        Set<Integer> framesSet = new HashSet<>();
        int faults = 0;
        for (int i = 0; i < pages.size(); i++) {
            int p = pages.get(i);
            if (!framesSet.contains(p)) {
                faults++;
                if (framesSet.size() == frames) {
                    int lruKey = -1;
                    int oldest = Integer.MAX_VALUE;
                    for (int key : framesSet) {
                        int t = lastUsed.getOrDefault(key, -1);
                        if (t < oldest) {
                            oldest = t;
                            lruKey = key;
                        }
                    }
                    framesSet.remove(lruKey);
                    lastUsed.remove(lruKey);
                }
                framesSet.add(p);
            }
            lastUsed.put(p, i);
        }
        return faults;
    }

    public static int clock(List<Integer> pages, int frames) {
        if (frames == 0) return pages.size();
        int[] frameArr = new int[frames];
        boolean[] ref = new boolean[frames];
        Arrays.fill(frameArr, Integer.MIN_VALUE);
        int pointer = 0;
        int faults = 0;
        for (int p : pages) {
            boolean hit = false;
            for (int i = 0; i < frames; i++) {
                if (frameArr[i] == p) {
                    ref[i] = true;
                    hit = true;
                    break;
                }
            }
            if (hit) continue;
            faults++;
            while (true) {
                if (frameArr[pointer] == Integer.MIN_VALUE) {
                    frameArr[pointer] = p;
                    ref[pointer] = true;
                    pointer = (pointer + 1) % frames;
                    break;
                }
                if (!ref[pointer]) {
                    frameArr[pointer] = p;
                    ref[pointer] = true;
                    pointer = (pointer + 1) % frames;
                    break;
                } else {
                    ref[pointer] = false;
                    pointer = (pointer + 1) % frames;
                }
            }
        }
        return faults;
    }

    public static int optimal(List<Integer> pages, int frames) {
        Set<Integer> framesSet = new HashSet<>();
        int faults = 0;
        for (int i = 0; i < pages.size(); i++) {
            int p = pages.get(i);
            if (framesSet.contains(p)) continue;
            faults++;
            if (framesSet.size() < frames) {
                framesSet.add(p);
                continue;
            }
            int victim = -1;
            int farthest = -1;
            for (int f : framesSet) {
                int nextIndex = -1;
                for (int k = i + 1; k < pages.size(); k++) {
                    if (pages.get(k) == f) {
                        nextIndex = k;
                        break;
                    }
                }
                if (nextIndex == -1) {
                    victim = f;
                    break;
                }
                if (nextIndex > farthest) {
                    farthest = nextIndex;
                    victim = f;
                }
            }
            framesSet.remove(victim);
            framesSet.add(p);
        }
        return faults;
    }
}
