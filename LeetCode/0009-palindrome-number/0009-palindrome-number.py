class Solution(object):
    def isPalindrome(self, x):
        st = str(x)
        rev = st[::-1]
        return st == rev

obj = Solution()
print(obj.isPalindrome(121))   # True
print(obj.isPalindrome(-121))  # False
print(obj.isPalindrome(10))    # False