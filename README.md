# 🕉️ Chanting App

A production-ready React Native (Expo) mobile application for spiritual chanting with Spring Boot backend and MySQL database.

## Features

- **User Authentication**: Register/Login with JWT-based authentication
- **Chanting Counter**: Track chants with real-time counter, progress bar, timer, and haptic feedback
- **Preset Management**: Create custom chant presets (e.g., Ram Ram 108, Radhe Radhe 51,108, Om 108)
- **Quick Chant**: Start chanting immediately with custom parameters
- **History**: View complete chanting history with delete capability
- **Statistics**: Track total chants, daily progress, streaks, and chant breakdown
- **Dark Theme**: Beautiful dark UI for comfortable use

## Tech Stack

### Frontend (Expo)
- React Native 0.85 (Expo SDK 54)
- TypeScript
- React Navigation (Stack + Bottom Tabs)
- Axios for API calls
- AsyncStorage for token persistence
- @expo/vector-icons

### Backend
- Spring Boot 3.2.4
- Spring Security with JWT
- Spring Data JPA
- MySQL 8.0
- Maven

## Project Structure

```
chantingapp/
├── backend/                    # Spring Boot Backend
│   ├── src/main/java/com/chantingapp/
│   │   ├── config/            # Security & exception config
│   │   ├── controller/        # REST controllers
│   │   ├── dto/               # Request/Response DTOs
│   │   ├── entity/            # JPA entities
│   │   ├── repository/        # Data repositories
│   │   ├── security/          # JWT provider & filter
│   │   └── service/           # Business logic
│   ├── Dockerfile
│   └── pom.xml
├── frontend/                   # Expo React Native App
│   ├── src/
│   │   ├── context/           # Auth context
│   │   ├── navigation/        # Navigation setup
│   │   ├── screens/           # All screens
│   │   └── services/          # API service
│   ├── App.tsx
│   ├── app.json
│   └── package.json
├── database/
│   └── schema.sql             # MySQL schema
├── docker-compose.yml
└── README.md
```

## Quick Start (No Android SDK Required!)

### Prerequisites
- Node.js 18+
- Java 17+ (for backend)
- Docker & Docker Compose (for backend)
- **Expo Go** app installed on your phone (from Play Store / App Store)

### Step 1: Start Backend
```bash
cd chantingapp
docker-compose up -d
```

### Step 2: Start Frontend
```bash
cd frontend
npm install
npx expo start
```

### Step 3: Open on Phone
1. Install **Expo Go** app on your phone
2. Scan the QR code shown in terminal
3. The app will load directly on your phone!

> **Note:** Make sure your phone and computer are on the same WiFi network.

### Update API URL
Edit [`frontend/src/services/api.ts`](frontend/src/services/api.ts:3) to set your backend IP:
- If using emulator: `http://10.0.2.2:8080/api`
- If using physical device: `http://<YOUR_COMPUTER_IP>:8080/api`

## API Endpoints

### Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login user |
| POST | `/api/auth/refresh` | Refresh JWT token |
| GET | `/api/auth/profile` | Get user profile |

### Chants
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/chants` | Get all chants |
| GET | `/api/chants/today` | Get today's chants |
| GET | `/api/chants/stats` | Get user statistics |
| POST | `/api/chants` | Create new chant |
| PUT | `/api/chants/{id}` | Update chant |
| DELETE | `/api/chants/{id}` | Delete chant |

### Presets
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/presets` | Get all presets |
| POST | `/api/presets` | Create preset |
| PUT | `/api/presets/{id}` | Update preset |
| DELETE | `/api/presets/{id}` | Delete preset |

## Default Chant Presets

The app supports creating custom presets. Common examples:
- **Ram Ram** - 108 times
- **Ram Ram** - 5,108 times
- **Radhe Radhe** - 108 times
- **Radhe Radhe** - 51,108 times
- **Om** - 108 times
- **Om** - 1,008 times

## License

MIT
