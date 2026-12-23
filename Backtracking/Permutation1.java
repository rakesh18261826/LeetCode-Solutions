class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];

        backtrack(nums, current, result, visited);
        return result;
    }

    public void backtrack(int[] nums, List<Integer> current,
                          List<List<Integer>> result, boolean[] visited) {

        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (visited[i]) {
                continue;
            }

            current.add(nums[i]);
            visited[i] = true;

            backtrack(nums, current, result, visited);

            current.remove(current.size() - 1);
            visited[i] = false;
        }
    }
}

/*
Time Complexity: O(n * n!)
Space Complexity: O(n) auxiliary space (excluding output).
Output Space: O(n * n!)
*/
