class Solution:
    def firstUniqChar(self, s: str) -> int:
        disc={}
        for char in s:
            disc[char]=disc.get(char,0)+1

        for i, char in enumerate(s):
            if disc[char]==1:
                return i
        return -1 

        