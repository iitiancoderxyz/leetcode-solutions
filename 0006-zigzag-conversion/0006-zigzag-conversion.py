class Solution:
    def convert(self, s: str, numRows: int) -> str:
        l=[""]*numRows
        k,i=0,0
        f=True
        if numRows==1:
            return s
        while True:
            if f:
                if i==numRows-1:
                    f=False
                else:
                    l[i]+=s[k]
                    i+=1
                    k+=1
                if k==len(s):
                    break
            else:
                if i==0:
                    f=True
                else:
                    l[i]+=s[k]
                    i-=1
                    k+=1
                if k==len(s):
                    break
        return("".join(l))

                
