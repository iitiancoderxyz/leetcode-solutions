class Solution:
    def letterCombinations(self, digits: str) -> list[str]:
        l=[""]
        d={"2":"abc","3":"def","4":"ghi","5":"jkl","6":"mno","7":"pqrs","8":"tuv","9":"wxyz"}
        for i in digits:
            ol=len(l)
            l*=len(d[i])
            k=0
            for j in d[i]:
                for t in range(ol):
                    l[k]+=j
                    k+=1

        return l
        