class Solution {
    public String convert(String s, int numRows) {
        String [] l=new String[numRows];
        Arrays.fill(l, "");
        int k=0, i=0;
        boolean f=true;
        if(numRows==1){
            return s;
        }
        while(true){
            if(f){
                if (i==numRows-1){
                    f=false;
                }else{
                    l[i]+=s.charAt(k);
                    i+=1;
                    k+=1;
                }
                if(k==s.length()){
                    break;
                }
            }else{
                if (i==0){
                    f=true;
                }else{
                    l[i]+=s.charAt(k);
                    i-=1;
                    k+=1;
                }
                if(k==s.length()){
                    break;
                }
            }
        }
        String x="";
        for (int p=0;p<l.length;p++){
            x+=l[p];
        }

        return x;
    }
}

// l=[""]*numRows
//         k,i=0,0
//         f=True
//         if numRows==1:
//             return s
//         while True:
//             if f:
//                 if i==numRows-1:
//                     f=False
//                 else:
//                     l[i]+=s[k]
//                     i+=1
//                     k+=1
//                 if k==len(s):
//                     break
//             else:
//                 if i==0:
//                     f=True
//                 else:
//                     l[i]+=s[k]
//                     i-=1
//                     k+=1
//                 if k==len(s):
//                     break
//         return("".join(l))

                
