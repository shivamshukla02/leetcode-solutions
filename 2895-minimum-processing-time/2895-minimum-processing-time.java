class Solution {
    public int minProcessingTime(List<Integer> processorTime, List<Integer> tasks) {
    Collections.sort(processorTime);
Collections.sort(tasks);
int j = 0;
int max = 0;
for (int i = tasks.size() - 4; i >= 0; i -= 4) {
    int maximum = Math.max(
        tasks.get(i) + processorTime.get(j),
        Math.max(
            tasks.get(i + 1) + processorTime.get(j),
            Math.max(
                tasks.get(i + 2) + processorTime.get(j),
                tasks.get(i + 3) + processorTime.get(j))));
    max = Math.max(max, maximum);
    j++;
}
return max;}}