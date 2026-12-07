class Solution:
    def nextGreaterElement(self, nums1: list[int], nums2: list[int]) -> list[int]:
        d={}
        for i in range(len(nums2)):
            if i==len(nums2)-1:
                d.update({nums2[i]:-1})
                break
            else:
                j=i+1
                while True:
                    if j>len(nums2)-1:
                        d.update({nums2[i]:-1})
                        break
                    else:
                        if nums2[j]>nums2[i] :
                            d.update({nums2[i]:nums2[j]})
                            break
                        else:
                            j+=1
                            continue
        l=[]
        for i in nums1:
            l.append(d[i])
        return l 


            