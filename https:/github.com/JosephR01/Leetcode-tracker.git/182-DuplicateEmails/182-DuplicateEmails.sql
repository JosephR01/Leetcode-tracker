-- Last updated: 12/22/2026, 2:34:58 PM
# Write your MySQL query statement below
SELECT email FROM Person
GROUP BY email
HAVING COUNT(email) > 1;
