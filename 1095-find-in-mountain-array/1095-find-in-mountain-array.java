
class Solution {

    public int findInMountainArray(int target, MountainArray mountainArr) {

        int start = 0;
        int end = mountainArr.length() - 1;

        // Step 1: Find peak
        int peak = FindPeak(mountainArr);

        // Step 2: Search in ascending part
        int firstTry = binarySearchArray(mountainArr, target, start, peak);

        if (firstTry != -1) {
            return firstTry;
        }

        // Step 3: Search in descending part
        return binarySearchArray(mountainArr, target, peak + 1, end);
    }

    public int binarySearchArray(MountainArray arr, int target, int start, int end) {

        boolean isAsc = arr.get(start) < arr.get(end);

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr.get(mid) == target) {
                return mid;
            }

            if (isAsc) {

                if (arr.get(mid) < target) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }

            } else {

                if (arr.get(mid) > target) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }

        return -1;
    }

    public int FindPeak(MountainArray mountainArr) {

        int start = 0;
        int end = mountainArr.length() - 1;

        while (start < end) {

            int mid = start + (end - start) / 2;

            if (mountainArr.get(mid) > mountainArr.get(mid + 1)) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }

        return start;
    }
}
