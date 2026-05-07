# 🐾 PetStore - Premium Pet Commerce Platform

![PetStore Banner](file:///C:/Users/kaush/.gemini/antigravity/brain/c8d75a8b-d0a9-4866-8704-c30c750da8dd/petstore_banner_1778175349362.png)

[![Vite](https://img.shields.io/badge/Vite-646CFF?style=for-the-badge&logo=vite&logoColor=white)](https://vitejs.dev/)
[![React](https://img.shields.io/badge/React-20232A?style=for-the-badge&logo=react&logoColor=61DAFB)](https://reactjs.org/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-00000F?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)

PetStore is a state-of-the-art, full-stack e-commerce solution dedicated to pet lovers. Built with a modern tech stack, it provides a seamless shopping experience for pet owners while offering robust management tools for store administrators.

## ✨ Key Features

- 🛒 **Intuitive Shopping Cart**: Smooth and responsive product selection and checkout process.
- 📧 **Automated Email Notifications**: Integrated SMTP for order confirmations and alerts.
- 🛡️ **Secure Backend**: Powered by Spring Boot with JPA for reliable data management.
- ⚡ **High Performance**: Optimized frontend built with Vite and React for lightning-fast interactions.
- 🎨 **Modern UI/UX**: Premium design aesthetics focused on user engagement and ease of use.

## 🛠️ Tech Stack

### Frontend
- **Framework**: React.js
- **Build Tool**: Vite
- **Styling**: Modern CSS / Styled Components

### Backend
- **Framework**: Spring Boot 3.x
- **Database**: MySQL
- **ORM**: Spring Data JPA (Hibernate)
- **Email**: Java Mail Sender (SMTP)

---

## 🚀 Getting Started

### Prerequisites
- Node.js (v18+)
- Java JDK 17+
- MySQL Server

### 📦 Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/petstore.git
   cd petstore
   ```

2. **Backend Setup**
   - Navigate to `petstore_backend`
   - Configure your database in `src/main/resources/application.properties` or use the root `.env`
   - Run the application:
     ```bash
     ./mvnw spring-boot:run
     ```

3. **Frontend Setup**
   - Navigate to `petstore`
   - Install dependencies:
     ```bash
     npm install
     ```
   - Start the development server:
     ```bash
     npm run dev
     ```

## ⚙️ Environment Variables

Copy the `.env.example` file to `.env` and fill in your credentials:

```env
SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/petstore
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=your_password
SPRING_MAIL_USERNAME=your_email@gmail.com
SPRING_MAIL_PASSWORD=your_app_password
```

---

## 📸 Project Gallery

*(Add your project screenshots here)*

---

## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.

---

<p align="center">Made with ❤️ for Pets</p>
