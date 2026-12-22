-- Last updated: 12/22/2026, 2:31:36 PM
/* Write your PL/SQL query statement below */
SELECT * FROM Cinema WHERE MOD( id, 2) = 1 AND 

description <> 'boring' ORDER BY rating DESC