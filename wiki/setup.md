### Setup
1. Clone the project and build and start all services with Docker Compose (via VS code):

```bash
docker compose up --build
```
2. Open the client in your browser (for the react app):
Navigate to `http://localhost:3000` to access the client application.

3. Running Android App
- Clone the project and open the Android module in Android Studio (branch Main)
-  Make sure the backend is running (Docker Compose in step 1)
- Click ▶️ Run from the top toolbar in Android Studio, it might take some time.


### Ports
- React App: `http://localhost:3000`
- Node.js API: `http://localhost:9090`
- C++ Bloom Server: `localhost:7070` (TCP socket)

Example: Advanced Mail Search
Use the following curl command to test advanced filtering
```bash
curl -X GET "http://localhost:9090/api/mails/advanced?folder=inbox&isFavorite=true&sender=1&startDate=2025-06-01&endDate=2025-06-30" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

> ***Note:*** Replace YOUR_TOKEN with your valid JWT.



### Compiling & Running Documentation (via WSL):
![image](https://github.com/user-attachments/assets/76b95638-0fe7-45ea-b6f8-08e484468a1c)

![image](https://github.com/user-attachments/assets/6b61dea9-5a69-45ba-8d7f-667f2ee4af30)
