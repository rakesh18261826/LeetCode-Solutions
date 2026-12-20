
class TwoSumII {
    public int[] twoSum(int[] numbers, int target) {
        int front = 0;
        int back = numbers.length - 1;

        while (front < back) {
            int sum = numbers[front] + numbers[back];

            if (sum == target) {
                return new int[]{front + 1, back + 1};
            } else if (sum < target) {
                front++;
            } else {
                back--;
            }
        }

        return new int[]{-1, -1};
    }
}
