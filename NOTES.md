# push the data

```bash
curl http://localhost:8080/tasks-lists | jq
```

```bash
curl -X POST http://localhost:8080/tasks-lists \
-H "Content-Type: application/json" \
-d '{
	"title":"to be delted",
	"description":"this task list is for delteding purpouse",
	"count": 0,
	"created": null,
	"updated": null
}' | jq
```

```bash
curl -v -X PUT http://localhost:8080/tasks-lists/95ea87b4-9894-4a0b-aefa-214eaf48f297 \
-H "Content-Type: application/json" \
-d '{
	"id":"95ea87b4-9894-4a0b-aefa-214eaf48f297",
	"title":"updated test",
	"description":"this is updated task list is for testing purpouse"
}' | jq
```

```bash
curl -X DELETE http://localhost:8080/tasks-lists/c452ff2e-030d-4ffe-8abb-595820141529
```

```bash
curl http://localhost:8080/tasks-lists/95ea87b4-9894-4a0b-aefa-214eaf48f297 | jq
```

```bash
curl -X POST http://localhost:8080/tasks-lists/95ea87b4-9894-4a0b-aefa-214eaf48f297/tasks \
-H "Content-Type: application/json" \
-d '{
	"title":"first task",
	"description":"this is for testing ",
	"dueDate": null
}' | jq
```

## GET task

```bash
curl http://localhost:8080/tasks-lists/95ea87b4-9894-4a0b-aefa-214eaf48f297/tasks/fae24f6f-8bbb-46fb-be02-b1e08272b7da |jq
```

## PUT task

```bash
curl -X PUT http://localhost:8080/tasks-lists/95ea87b4-9894-4a0b-aefa-214eaf48f297/tasks/fae24f6f-8bbb-46fb-be02-b1e08272b7da \
-H "Content-Type: application/json" \
-d '{
  "id": "fae24f6f-8bbb-46fb-be02-b1e08272b7da",
  "title": "first task",
  "description": "this is for testing",
  "dueDate": null,
  "priority": "LOW",
  "status": "OPEN"
}' | jq
```

# postgres login

```bash
pgcli -h localhost -p 5433 -U postgres -d mydb
```

| Part                                  | What it Does                                           |
| ------------------------------------- | ------------------------------------------------------ |
| `curl -X POST`                        | "Hey server, I’m sending data using POST"              |
| `http://localhost:4001/todo/create`   | This is your backend route you made                    |
| `-H "Content-Type: application/json"` | Tells server: “Yo, I’m sending JSON, not banana peels” |
| `-d '{...}'`                          | The actual data (your todo) you're pushing             |

# fetch the data

```bash
curl http://localhost:8080/tasks-lists | jq
```

| Flag | What It Does                                                 | Example Usage                              | Notes                              |
| ---- | ------------------------------------------------------------ | ------------------------------------------ | ---------------------------------- |
| `-s` | Suppresses progress meter and error messages                 | `curl -s http://example.com`               | Quiet mode; no output clutter      |
| `-S` | Show errors even when silent                                 | `curl -sS http://example.com`              | Use with `-s` to still see errors  |
| `-#` | Shows a progress bar with hashes (########) instead of stats | `curl -# http://example.com`               | Sexy progress bar instead of stats |
| `-v` | Verbose mode; shows request/response headers & handshake     | `curl -v http://example.com`               | Great for debugging                |
| `-i` | Include HTTP response headers in output                      | `curl -i http://example.com`               | See headers + body                 |
| `-L` | Follow redirects automatically                               | `curl -L http://example.com`               | Follow 301/302 redirects           |
| `-o` | Write output to file                                         | `curl -o file.txt http://example.com`      | Save response to file              |
| `-X` | Specify HTTP method (GET, POST, PUT, DELETE, etc.)           | `curl -X POST http://example.com`          | Overrides default GET              |
| `-H` | Add HTTP headers                                             | `curl -H "Content-Type: application/json"` | Use with `-d` to send JSON         |
| `-d` | Send data (POST payload)                                     | `curl -d '{"key":"value"}'`                | Data to send in POST request       |

# DELETE the data

```bash

```
