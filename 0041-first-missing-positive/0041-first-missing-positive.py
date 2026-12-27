class Solution:
    def firstMissingPositive(self, nums: list[int]) -> int:
        s=set(nums)
        i=1
        while i<2**31-1:
            if i not in s:
                return i
            else:
                i+=1
