# Film Production Management Platform

A full-stack web application for filmmakers to manage their film projects from pre-production to post-production.

## Features

### Project Management
- Create and manage multiple film projects
- Track project status (Pre-Production, Production, Post-Production, Completed, On Hold)
- Set budgets, start dates, and end dates
- View comprehensive project dashboards with real-time statistics

### Crew Management
- Add and manage crew members
- Store contact information (email, phone)
- Assign roles and responsibilities
- Add notes for each crew member

### Location Scouting
- Catalog shooting locations
- Store addresses and availability information
- Add photos and notes for each location
- Organize locations by project

### Equipment Tracking
- Maintain equipment inventory
- Track equipment status (Available, In Use, Maintenance, Unavailable)
- Categorize equipment by type
- Monitor quantities and availability

### Script Breakdown
- Break down scripts into individual scenes
- Track scene numbers, titles, and descriptions
- Specify INT/EXT and DAY/NIGHT
- Assign locations to scenes
- Track scene completion status

### Shot Lists
- Create detailed shot lists for each scene
- Specify shot types (Close-up, Wide shot, Medium shot, etc.)
- Define camera movements (Pan, Tilt, Dolly, Steadicam)
- Assign lenses and durations
- Track shot completion status

### Call Sheets
- Generate call sheets for shooting days
- Set call times for crew and cast
- Specify shooting locations
- Include weather information
- Export to PDF

### Production Reports
- Daily production reports
- Track scenes and shots completed
- Document issues and notes
- Monitor production progress

### Shooting Schedule
- Calendar view of production schedule
- Visual timeline of shooting days
- Integration with call sheets

## Technology Stack

### Backend
- **Java 17**
- **Spring Boot 3.2.0**
  - Spring Web
  - Spring Data JPA
  - Spring Security
  - Spring Validation
- **MySQL** - Database
- **JWT** - Authentication
- **Lombok** - Reduce boilerplate code
- **Maven** - Build tool

### Frontend
- **React 18** - UI framework
- **Vite** - Build tool
- **React Router** - Routing
- **Axios** - HTTP client
- **Tailwind CSS** - Styling
- **React Icons** - Icon library
- **Chart.js** - Analytics and charts
- **FullCalendar** - Calendar component
- **React PDF** - PDF generation

## Prerequisites

- Java 17 or higher
- Node.js 18 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

## Installation & Setup

### 1. Clone the Repository

```bash
git clone <repository-url>
cd Film-Production-Platform
```

### 2. Database Setup

Create a MySQL database:

```sql
CREATE DATABASE film_production_db;
```

Update database credentials in `backend/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/film_production_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### 3. Backend Setup

Navigate to the backend directory:

```bash
cd backend
```

Build the project:

```bash
mvn clean install
```

Run the application:

```bash
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### 4. Frontend Setup

Navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Run the development server:

```bash
npm run dev
```

The frontend will start on `http://localhost:3000`

## Default Configuration

### JWT Configuration
- Secret key is configured in `application.properties`
- Token expiration: 24 hours (86400000 ms)

### CORS Configuration
- Allowed origins: `http://localhost:3000`, `http://localhost:5173`
- Can be modified in `WebSecurityConfig.java`

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user

### Projects
- `GET /api/projects` - Get all user's projects
- `POST /api/projects` - Create new project
- `GET /api/projects/{id}` - Get project details
- `PUT /api/projects/{id}` - Update project
- `DELETE /api/projects/{id}` - Delete project
- `GET /api/projects/{id}/dashboard` - Get project dashboard stats

### Crew Members
- `GET /api/projects/{projectId}/crew` - Get all crew members
- `POST /api/projects/{projectId}/crew` - Add crew member
- `PUT /api/crew/{id}` - Update crew member
- `DELETE /api/crew/{id}` - Delete crew member

### Locations
- `GET /api/projects/{projectId}/locations` - Get all locations
- `POST /api/projects/{projectId}/locations` - Add location
- `PUT /api/locations/{id}` - Update location
- `DELETE /api/locations/{id}` - Delete location

### Equipment
- `GET /api/projects/{projectId}/equipment` - Get all equipment
- `POST /api/projects/{projectId}/equipment` - Add equipment
- `PUT /api/equipment/{id}` - Update equipment
- `DELETE /api/equipment/{id}` - Delete equipment

### Scenes
- `GET /api/projects/{projectId}/scenes` - Get all scenes
- `POST /api/projects/{projectId}/scenes` - Add scene
- `PUT /api/scenes/{id}` - Update scene
- `DELETE /api/scenes/{id}` - Delete scene

### Shots
- `GET /api/scenes/{sceneId}/shots` - Get all shots for a scene
- `POST /api/scenes/{sceneId}/shots` - Add shot to scene
- `PUT /api/shots/{id}` - Update shot
- `DELETE /api/shots/{id}` - Delete shot

### Call Sheets
- `GET /api/projects/{projectId}/call-sheets` - Get all call sheets
- `POST /api/projects/{projectId}/call-sheets` - Create call sheet
- `GET /api/call-sheets/{id}` - Get call sheet details
- `PUT /api/call-sheets/{id}` - Update call sheet
- `DELETE /api/call-sheets/{id}` - Delete call sheet
- `GET /api/call-sheets/{id}/pdf` - Generate PDF (placeholder)

### Production Reports
- `GET /api/projects/{projectId}/reports` - Get all reports
- `POST /api/projects/{projectId}/reports` - Create report
- `PUT /api/reports/{id}` - Update report
- `DELETE /api/reports/{id}` - Delete report

## User Roles

The application supports three user roles:

1. **PRODUCER** - Full access to all features
2. **DIRECTOR** - Full access to all features
3. **CREW** - Standard access (can be customized)

## Security

- JWT-based authentication
- Password encryption using BCrypt
- Role-based access control
- Secure API endpoints
- CORS configuration

## Project Structure

```
Film-Production-Platform/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/filmproduction/
│   │   │   │   ├── config/          # Configuration classes
│   │   │   │   ├── controller/      # REST controllers
│   │   │   │   ├── dto/             # Data Transfer Objects
│   │   │   │   ├── entity/          # JPA entities
│   │   │   │   ├── repository/      # JPA repositories
│   │   │   │   ├── security/        # Security & JWT
│   │   │   │   ├── service/         # Business logic
│   │   │   │   └── FilmProductionApplication.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   └── pom.xml
│
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── components/              # Reusable components
│   │   │   └── Layout.jsx
│   │   ├── context/                 # React context
│   │   │   └── AuthContext.jsx
│   │   ├── pages/                   # Page components
│   │   │   ├── Login.jsx
│   │   │   ├── Register.jsx
│   │   │   ├── Dashboard.jsx
│   │   │   ├── ProjectDashboard.jsx
│   │   │   ├── CrewManagement.jsx
│   │   │   ├── LocationScout.jsx
│   │   │   ├── EquipmentTracker.jsx
│   │   │   ├── ScriptBreakdown.jsx
│   │   │   ├── ShotList.jsx
│   │   │   ├── CallSheets.jsx
│   │   │   ├── ProductionReports.jsx
│   │   │   ├── ShootingSchedule.jsx
│   │   │   └── ProjectSettings.jsx
│   │   ├── services/                # API services
│   │   │   └── api.js
│   │   ├── App.jsx
│   │   ├── main.jsx
│   │   └── index.css
│   ├── index.html
│   ├── package.json
│   ├── vite.config.js
│   ├── tailwind.config.js
│   └── postcss.config.js
│
└── README.md
```

## Database Schema

### Users
- id, username, email, password, role, created_at

### Projects
- id, user_id, title, description, status, start_date, end_date, budget, created_at

### Crew Members
- id, project_id, name, role, email, phone, notes

### Locations
- id, project_id, name, address, photos, notes, availability

### Equipment
- id, project_id, name, category, quantity, status, notes

### Scenes
- id, project_id, scene_number, title, description, location, day_night, int_ext, page_count, status

### Shots
- id, scene_id, shot_number, shot_type, camera_movement, lens, duration, notes, status

### Call Sheets
- id, project_id, shoot_date, call_time, location, weather, notes, crew_call, cast_call

### Production Reports
- id, project_id, date, scenes_shot, total_shots, issues, notes

## Development

### Running Tests

Backend:
```bash
cd backend
mvn test
```

Frontend:
```bash
cd frontend
npm test
```

### Building for Production

Backend:
```bash
cd backend
mvn clean package
java -jar target/film-production-platform-1.0.0.jar
```

Frontend:
```bash
cd frontend
npm run build
# Serve the dist folder with a static server
```

## Future Enhancements

- [ ] File upload for location photos (AWS S3 integration)
- [ ] Advanced PDF generation for call sheets
- [ ] Real-time collaboration features
- [ ] Budget tracking and analytics
- [ ] Email notifications
- [ ] Mobile app (React Native)
- [ ] Script import and parsing
- [ ] Storyboard integration
- [ ] Advanced scheduling algorithms
- [ ] Team messaging and chat

## Troubleshooting

### Backend won't start
- Verify MySQL is running
- Check database credentials in `application.properties`
- Ensure Java 17 is installed: `java -version`

### Frontend won't start
- Delete `node_modules` and run `npm install` again
- Check Node.js version: `node -v` (should be 18+)

### Authentication errors
- Clear browser localStorage
- Verify JWT secret in `application.properties`
- Check backend logs for authentication errors

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License.

## Support

For issues and questions, please create an issue in the repository.

## Authors

Film Production Platform Development Team

---

**Happy Filming! 🎬**
