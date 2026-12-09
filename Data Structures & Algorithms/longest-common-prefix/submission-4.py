class Solution:
    def longestCommonPrefix(self, strs: List[str]) -> str:
        prefix=""
        mismatch=False
        for i in range(len(strs[0])):
            for j in range(1,len(strs)):
                if i>=len(strs[j]) or strs[0][i]!=strs[j][i]:
                    mismatch=True
                    break
            
            if mismatch==True:
                return prefix
            else:
                prefix+=strs[0][i]
        return prefix
                
                    
        