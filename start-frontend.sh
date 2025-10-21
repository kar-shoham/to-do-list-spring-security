#!/bin/bash

echo "Starting Todo List Frontend..."
echo "Make sure your Spring Boot backend is running on port 8081"
echo ""

cd todolist-frontend

if [ ! -d "node_modules" ]; then
    echo "Installing dependencies..."
    npm install
fi

echo "Starting development server..."
echo "Frontend will be available at: http://localhost:3000"
echo "Backend should be running at: http://localhost:8081"
echo ""
echo "Press Ctrl+C to stop the server"
echo ""

npm start
