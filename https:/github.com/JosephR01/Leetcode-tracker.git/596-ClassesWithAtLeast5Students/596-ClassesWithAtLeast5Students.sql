-- Last updated: 12/22/2026, 2:31:57 PM
SELECT class
FROM Courses
GROUP BY class
HAVING COUNT(student) >= 5;
