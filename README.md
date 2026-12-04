# Run

step-by-step:
1) clone repo 
```bash
git clone https://github.com/Timongc/testTask_winwinTravel
```
2) open powershell on the project folder
```bash
cd testTask_winwinTravel
```
3) start all services with docker command
```bash
docker compose up --build -d
```

Start all services:

```bash
docker compose up --build -d
```

Check running services:

```bash
docker compose ps
```

View logs:

```bash
docker compose logs -f
```

Stop all services:

```bash
docker compose down
```

# Test

### 1. Register

```powershell
$body = @{ email = "test@test.com"; password = "password123" } | ConvertTo-Json -Compress

Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/auth/register -ContentType "application/json" -Body $body
```

### 2. Login

```powershell
$body = @{ email = "test@test.com"; password = "password123" } | ConvertTo-Json -Compress

$response = Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/auth/login -ContentType "application/json" -Body $body

$token = $response.token
```

### 3. Process text

```powershell
$body = @{ text = "hello" } | ConvertTo-Json -Compress

Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/process -Headers @{ Authorization = "Bearer $token" } -ContentType "application/json" -Body $body
```

### 4. Test data-api internal token

Without the internal token, the request should return `403 Forbidden`:

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8081/api/transform -ContentType "application/json" -Body '{"text":"hello"}'
```
