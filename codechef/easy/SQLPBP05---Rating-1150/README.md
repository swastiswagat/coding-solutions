# SQLPBP05 - Rating 1150

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** SQL  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T18:05:58.995Z  

```sql
-- your code goes here
SELECT DISTINCT p.player_name, p.score
FROM Players p
JOIN Matches m ON p.player_name = m.winner
ORDER BY p.score DESC
LIMIT 3;
```

---

[View on CodeChef](https://www.codechef.com/problems/SQLPBP05)