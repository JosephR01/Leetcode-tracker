-- Last updated: 12/22/2026, 2:35:31 PM
# Write your MySQL query statement below
SELECT p.lastName, p.firstName, a.city, a.state
FROM Person p LEFT JOIN Address a
ON p.personId = a.personId;