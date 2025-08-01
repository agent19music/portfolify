# Portfolio Dashboard Android App

A beautiful, modern Android application built with Kotlin and Jetpack Compose for managing your portfolio dashboard. The app provides real-time insights into your website analytics, anonymous messages, and portfolio performance.

## Features

### 🏠 Dashboard
- **Key Metrics**: Total messages, weekly visitors, page views, and bounce rate
- **Traffic Trends**: Interactive line charts showing 7-day traffic patterns
- **Latest Messages**: Quick preview of recent anonymous messages
- **Beautiful Cards**: Glassmorphism-inspired design with smooth animations

### 💬 Messages
- **Anonymous Messages**: View all messages submitted through your website
- **Search & Filter**: Find specific messages or filter by read/unread status
- **Message Management**: Mark as read, archive, or take actions on messages
- **Real-time Updates**: Pull-to-refresh functionality for latest messages

### 📊 Analytics
- **Traffic Visualization**: Bar charts and line graphs for visitor data
- **User Engagement**: Average time on site, bounce rate, and pages per session
- **Top Pages**: See which pages perform best with detailed statistics
- **Time Period Selection**: View data for different time ranges (24h, 7d, 30d, 90d)

### ⚙️ Settings
- **Notifications**: Toggle push notifications for new messages and weekly reports
- **Theme Selection**: Choose between Light, Dark, or System theme
- **Data Management**: Clear cache and export your data
- **Privacy & Support**: Access privacy policy, terms of service, and send feedback

## Design Philosophy

The app follows Material You (Material 3) design principles with:
- **Clean Typography**: Consistent font hierarchy and spacing
- **Color System**: Dynamic color palette with status-specific colors
- **Card-based Layout**: Elevated surfaces with rounded corners and shadows
- **Smooth Animations**: Delightful micro-interactions and transitions
- **Responsive Design**: Optimized for different screen sizes and orientations

## Technical Stack

### Architecture
- **MVVM Pattern**: Clean separation of concerns with ViewModels
- **Jetpack Compose**: Modern declarative UI toolkit
- **Hilt**: Dependency injection for clean architecture
- **Coroutines & Flow**: Reactive programming for async operations

### Key Dependencies
- **Jetpack Compose**: UI framework
- **Navigation Compose**: Type-safe navigation
- **Hilt**: Dependency injection
- **Room**: Local database (ready for implementation)
- **Retrofit**: Network calls (ready for implementation)
- **DataStore**: User preferences storage

### UI Components
- **Custom Charts**: Hand-drawn Canvas-based visualizations
- **Status Cards**: Color-coded status indicators
- **Metric Cards**: KPI displays with trend indicators
- **Message Cards**: Clean message display with actions
- **Theme System**: Comprehensive light/dark theme support

## Getting Started

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 24 (API level 24) or higher
- Kotlin 1.9.22 or later

### Installation
1. Clone the repository
2. Open the project in Android Studio
3. Sync the project with Gradle files
4. Run the app on an emulator or physical device

### Building
```bash
./gradlew assembleDebug    # Debug build
./gradlew assembleRelease  # Release build
```

## Project Structure

```
app/src/main/java/com/portfolio/dashboard/
├── data/
│   ├── models/           # Data classes
│   └── repository/       # Data repositories
├── di/                   # Dependency injection modules
├── ui/
│   ├── components/       # Reusable UI components
│   ├── navigation/       # Navigation setup
│   ├── screens/          # Screen composables
│   │   ├── dashboard/
│   │   ├── messages/
│   │   ├── analytics/
│   │   └── settings/
│   └── theme/           # Theme and styling
├── MainActivity.kt      # Main activity
└── PortfolioApplication.kt  # Application class
```

## Customization

### Colors
Modify `ui/theme/Color.kt` to customize the color palette:
- Primary colors for branding
- Status colors for different states
- Chart colors for data visualization

### Typography
Update `ui/theme/Type.kt` to change fonts and text styles:
- Font families and weights
- Text sizes and line heights
- Letter spacing

### Components
Extend or modify components in `ui/components/`:
- Add new chart types
- Create custom card layouts
- Implement additional animations

## Future Enhancements

- **Real API Integration**: Connect to actual backend services
- **Push Notifications**: Firebase Cloud Messaging integration
- **Offline Support**: Local caching and sync capabilities
- **Export Features**: PDF reports and data export
- **Advanced Analytics**: More chart types and metrics
- **User Authentication**: Secure login and user management

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Acknowledgments

- Design inspiration from modern dashboard applications
- Material Design 3 guidelines
- Jetpack Compose community examples
- Android development best practices

---

Built with ❤️ using Kotlin and Jetpack Compose

