# Punith Karri - AI/ML Engineer Portfolio

An ultra-modern, dark-mode AI/ML developer portfolio website featuring a sleek glassmorphic design with neon-futuristic elements, smooth animations, and interactive features.

## 🚀 Features

### Design & UI
- **Dark Mode**: Sophisticated dark theme with neon accents
- **Glassmorphic Design**: Modern glass-like effects with backdrop blur
- **Neon Accents**: Futuristic neon blue and pink color scheme
- **Responsive Layout**: Fully responsive for all devices
- **Smooth Animations**: CSS animations and JavaScript-powered transitions

### Sections
- **Hero Section**: Dynamic particle background, professional photo, and animated title
- **About Me**: Personal statement with animated skill bars
- **Projects**: Interactive project cards with hover effects
- **Certifications**: Flip animations for certification display
- **Resume**: Download section with futuristic styling
- **Contact**: Interactive contact form with AI assistant

### Interactive Elements
- **Particle Background**: Dynamic particle system using particles.js
- **AI Assistant**: Floating chatbot widget for user interaction
- **Smooth Scrolling**: Seamless navigation between sections
- **Hover Effects**: Micro-interactions on cards and buttons
- **Skill Animations**: Animated skill bars with shimmer effects

## 🛠️ Technologies Used

- **HTML5**: Semantic markup structure
- **CSS3**: Modern CSS with custom properties and animations
- **JavaScript (ES6+)**: Interactive functionality and animations
- **Particles.js**: Dynamic background particle system
- **AOS (Animate On Scroll)**: Scroll-triggered animations
- **Font Awesome**: Icon library for UI elements
- **Google Fonts**: Orbitron (futuristic) and Inter (clean) typography

## 📁 Project Structure

```
portfolio/
├── index.html          # Main HTML structure
├── styles.css          # Complete CSS styling
├── script.js           # JavaScript functionality
├── profile.jpg         # Professional photo (add your own)
└── README.md           # Project documentation
```

## 🚀 Getting Started

### Prerequisites
- Modern web browser (Chrome, Firefox, Safari, Edge)
- Local web server (optional, for development)

### Installation

1. **Clone or Download** the project files to your local machine

2. **Add Your Photo**: 
   - Replace `profile.jpg` with your professional photo
   - Recommended size: 300x300px or larger
   - Format: JPG, PNG, or WebP

3. **Customize Content**:
   - Update personal information in `index.html`
   - Modify project details and descriptions
   - Adjust skill levels in the skills section
   - Update contact information and social links

4. **Open the Website**:
   - **Option 1**: Double-click `index.html` to open in browser
   - **Option 2**: Use a local server for better performance:
     ```bash
     # Using Python 3
     python -m http.server 8000
     
     # Using Node.js (if you have http-server installed)
     npx http-server
     
     # Using PHP
     php -S localhost:8000
     ```

5. **Access**: Open your browser and navigate to `http://localhost:8000`

## 🎨 Customization

### Colors
The color scheme is defined using CSS custom properties in `styles.css`:

```css
:root {
    --primary-color: #00d4ff;      /* Neon Blue */
    --secondary-color: #ff0080;    /* Neon Pink */
    --accent-color: #7b2ff7;       /* Purple */
    --bg-primary: #0a0a0a;         /* Dark Background */
    --bg-secondary: #1a1a1a;       /* Secondary Background */
}
```

### Typography
- **Orbitron**: Used for headings and futuristic elements
- **Inter**: Used for body text and readability

### Animations
- **AOS**: Scroll-triggered animations
- **CSS Keyframes**: Custom animations for various effects
- **JavaScript**: Interactive animations and transitions

## 📱 Responsive Design

The portfolio is fully responsive with breakpoints at:
- **Desktop**: 1200px and above
- **Tablet**: 768px - 1199px
- **Mobile**: Below 768px

## 🔧 Browser Support

- **Modern Browsers**: Chrome 80+, Firefox 75+, Safari 13+, Edge 80+
- **Features**: CSS Grid, Flexbox, CSS Custom Properties, Backdrop Filter
- **Fallbacks**: Graceful degradation for older browsers

## 🚀 Performance Features

- **Lazy Loading**: Images and animations load on scroll
- **Optimized Animations**: Hardware-accelerated CSS transforms
- **Efficient JavaScript**: Event delegation and optimized selectors
- **Minimal Dependencies**: Only essential external libraries

## 📝 Content Management

### Updating Projects
Edit the projects section in `index.html`:

```html
<div class="project-card" data-aos="fade-up">
    <div class="project-image">
        <!-- Add your project image here -->
        <img src="project-image.jpg" alt="Project Name">
    </div>
    <div class="project-content">
        <h3 class="project-title">Your Project Title</h3>
        <p class="project-description">Project description here</p>
        <div class="project-tech">
            <span class="tech-tag">Technology</span>
        </div>
    </div>
</div>
```

### Updating Skills
Modify skill levels in the HTML:

```html
<div class="skill-fill" data-level="95"></div>
```

### Adding Certifications
Update the certifications section:

```html
<div class="cert-card" data-aos="flip-left">
    <div class="cert-icon">
        <i class="fas fa-certificate"></i>
    </div>
    <h3>Your Certification</h3>
    <p class="cert-org">Issuing Organization</p>
    <p class="cert-date">Year</p>
</div>
```

## 🌟 Advanced Features

### AI Assistant
The floating AI assistant provides:
- Interactive chat interface
- Pre-programmed responses
- Professional assistance for visitors

### Particle System
Customizable particle background with:
- Interactive hover effects
- Click animations
- Responsive particle density

### Smooth Scrolling
Enhanced navigation with:
- Smooth section transitions
- Active state indicators
- Mobile-friendly navigation

## 🐛 Troubleshooting

### Common Issues

1. **Particles not showing**: Ensure particles.js is loaded correctly
2. **Animations not working**: Check if AOS library is loaded
3. **Styling issues**: Verify CSS file is properly linked
4. **Mobile menu not working**: Check JavaScript console for errors

### Debug Mode
Enable debug mode by adding this to your browser console:
```javascript
localStorage.setItem('debug', 'true');
```

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📞 Support

For support or questions:
- **Email**: contact@punithkarri.com
- **LinkedIn**: [karripunith](https://www.linkedin.com/in/karripunith/)
- **GitHub**: [punithkarri](https://github.com/punithkarri/)

## 🔮 Future Enhancements

Planned features for future versions:
- **3D Project Previews**: Interactive 3D project showcases
- **Advanced AI Integration**: Real AI-powered chat assistance
- **Portfolio Analytics**: Visitor interaction tracking
- **Dark/Light Theme Toggle**: User preference switching
- **Multi-language Support**: Internationalization features

---

**Built with ❤️ and cutting-edge web technologies**

*Last updated: December 2024*

