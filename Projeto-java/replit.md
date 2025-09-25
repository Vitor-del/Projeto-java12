# Academia Management System

## Overview
A console-based Java application for academia (gym) management system with user authentication and check-in functionality. This project was imported from GitHub and configured to run in the Replit environment.

**Project Purpose**: Simple login system and user management for gym check-ins
**Original Developer**: Vinícius Guarizo Rezende
**Project Manager**: Vitor Gabriel Vicentini
**University Project**: Component for "Avaliação 3" of "Programação de Soluções Computacionais"

## Current State
- ✅ Successfully configured for Replit environment
- ✅ Java compilation working correctly
- ✅ Console application running via workflow
- ✅ All dependencies resolved

## Recent Changes (Sept 24, 2025)
- Created missing `IO.java` utility class for console output operations
- Fixed `Main.java` structure to use proper Java class syntax (converted from Java 21+ unnamed class)
- Added necessary imports (`java.util.ArrayList`, `java.util.Scanner`)
- Made all methods static for console application architecture
- Removed problematic backup file (`Main_BKP.java`)
- Configured workflow for console application output

## Project Architecture
```
src/
├── Main.java           # Main application entry point and user interface
├── IO.java             # Utility class for console input/output operations
├── Pessoa.java         # Base person class with user information
├── Administrador.java  # Administrator class extending Pessoa
├── Colaborador.java    # Employee/collaborator class extending Pessoa
├── Cargo.java          # Enum for user roles (ADMINISTRADOR, GERENTE, COLABORADOR)
├── SistemaLogin.java   # Authentication system
└── README.txt          # Original project documentation (Portuguese)
```

## Features
### Administrator Functions
- User registration (new employees/collaborators)
- List all registered users
- Delete users
- **Login credentials**: `admin` / `admin`

### Collaborator Functions  
- Perform check-ins with timestamp
- View check-in history
- **Test credentials**: `user` / `user`

## Technical Setup
- **Language**: Java (using GraalVM 22.3)
- **Build System**: Direct compilation with `javac`
- **Execution**: Console application via `java Main`
- **Environment**: Configured for Replit with proper workflow

## User Preferences
- Console-based application (no frontend)
- Simple authentication with hardcoded test users
- Portuguese language interface
- Direct compilation workflow (no build tools like Maven/Gradle)

## Running the Application
The application runs automatically via the configured workflow. Users interact through the console:

1. Login with provided credentials
2. Navigate menus using numeric options
3. Perform admin or collaborator functions based on role
4. Exit with option 0

**Note**: This is a console application that requires user interaction through the terminal interface.