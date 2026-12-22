-- Last updated: 12/22/2026, 2:29:21 PM
SELECT player_id, MIN(event_date) AS first_login
FROM Activity
GROUP BY player_id;