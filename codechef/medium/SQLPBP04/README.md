# SQLPBP04

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** SQL  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T09:35:00.872Z  

```sql
-- your code goes here
SELECT DISTINCT author_id, author_name, publication_name
FROM Views
WHERE view_count = 0
ORDER BY author_id ASC;
```

---

[View on CodeChef](https://www.codechef.com/problems/SQLPBP04)