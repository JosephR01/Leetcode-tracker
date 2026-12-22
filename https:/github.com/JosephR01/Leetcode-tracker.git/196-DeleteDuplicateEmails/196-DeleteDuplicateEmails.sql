-- Last updated: 12/22/2026, 2:34:36 PM
# Write your MySQL query statement below
delete p1 from person p1,person p2 
where p1.email=p2.email and p1.id>p2.id;