class Solution {
    public long solution(int[] weights) {
        long count = 0;
        long[] cache = new long[1001];

        // 몸무게별 인원수 저장
        for (int weight : weights) {
            cache[weight]++;
        }

        for (int w = 100; w <= 1000; w++) {
            if (cache[w] == 0) {
                continue;
            }

            // 1:1 관계
            count += cache[w] * (cache[w] - 1) / 2;

            // 2:3 관계
            if (w * 3 % 2 == 0 && w * 3 / 2 <= 1000) {
                count += cache[w] * cache[w * 3 / 2];
            }

            // 3:4 관계
            if (w * 4 % 3 == 0 && w * 4 / 3 <= 1000) {
                count += cache[w] * cache[w * 4 / 3];
            }

            // 1:2 관계
            if (w * 2 <= 1000) {
                count += cache[w] * cache[w * 2];
            }
        }

        return count;
    }
}