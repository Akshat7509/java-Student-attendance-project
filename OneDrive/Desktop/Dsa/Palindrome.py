class Solution:
    def isPalindrome(self, x):
        if x < 0:
            return False

        n = x
        rev = 0

        while n > 0:
            digit = n % 10
            rev = rev * 10 + digit
            n //= 10

        return x == rev