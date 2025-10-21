# Todo List Frontend

A modern React TypeScript application for managing todo items with JWT authentication.

## Features

- 🔐 **JWT Authentication** - Secure login and signup with JWT tokens
- ✅ **Todo Management** - Create, read, update, and delete todos
- 🎨 **Modern UI** - Clean, responsive design with smooth animations
- 🔒 **Protected Routes** - Automatic redirection for unauthenticated users
- 💾 **Persistent Sessions** - Login state persists across browser sessions
- 📱 **Responsive Design** - Works on desktop and mobile devices

## Tech Stack

- **React 18** with TypeScript
- **React Router** for navigation
- **Axios** for API communication
- **Context API** for state management
- **CSS3** for styling with modern design patterns

## API Integration

This frontend connects to a Spring Boot backend with the following endpoints:

### Authentication
- `POST /api/login` - User login
- `POST /api/signup` - User registration

### Todo Operations
- `GET /api/todolist` - Fetch all todos
- `POST /api/todolist` - Create new todo
- `PATCH /api/todolist` - Update todo
- `DELETE /api/todolist` - Delete todo

## Getting Started

### Prerequisites

- Node.js (v14 or higher)
- npm or yarn
- Spring Boot backend running on `http://localhost:8081`

### Installation

1. Navigate to the frontend directory:
   ```bash
   cd todolist-frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Start the development server:
   ```bash
   npm start
   ```

4. Open [http://localhost:3000](http://localhost:3000) in your browser.

## Project Structure

```
src/
├── components/          # React components
│   ├── Login.tsx       # Login form
│   ├── Signup.tsx      # Registration form
│   ├── TodoList.tsx    # Main todo list
│   ├── TodoItem.tsx    # Individual todo item
│   ├── PrivateRoute.tsx # Route protection
│   └── *.css           # Component styles
├── context/            # React context
│   └── AuthContext.tsx # Authentication state
├── services/           # API services
│   └── api.ts          # HTTP client and API calls
├── types/              # TypeScript interfaces
│   └── index.ts        # Data models
└── App.tsx             # Main application component
```

## Usage

### Authentication

1. **Sign Up**: Create a new account with username and password
2. **Login**: Use your credentials to access the todo list
3. **Logout**: Click the logout button to end your session

### Todo Management

1. **Add Todo**: Type in the input field and click "Add"
2. **Mark Complete**: Check the checkbox to mark a todo as complete
3. **Delete Todo**: Click the "×" button to remove a todo
4. **View Progress**: See completion statistics at the bottom

## Configuration

### API Base URL

The application is configured to connect to `http://localhost:8081/api`. To change this:

1. Open `src/services/api.ts`
2. Update the `API_BASE_URL` constant

### CORS Configuration

Ensure your Spring Boot backend has CORS configured to allow requests from `http://localhost:3000`.

## Build for Production

```bash
npm run build
```

This creates an optimized production build in the `build` folder.

## Available Scripts

- `npm start` - Start development server
- `npm run build` - Build for production
- `npm test` - Run tests
- `npm run eject` - Eject from Create React App

## Security Features

- JWT tokens stored in localStorage
- Automatic token inclusion in API requests
- Automatic logout on authentication errors
- Protected routes for authenticated users only

## Error Handling

- Network errors are displayed to users
- Authentication errors trigger automatic logout
- Form validation with user-friendly messages
- Click-to-dismiss error notifications

## Browser Support

- Chrome (latest)
- Firefox (latest)
- Safari (latest)
- Edge (latest)

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is part of a full-stack todo application.
