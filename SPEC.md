# Spider Clock Specification

## Project Overview
- **Project Name**: Spider Clock
- **Type**: Interactive Web Animation
- **Core Functionality**: A clock displaying time via a central spider whose legs act as hour, minute, and second hands, with rotating background gears
- **Target Users**: Creative/design enthusiasts, web visitors seeking unique clock experiences

## Visual & Rendering Specification

### Scene Setup
- **Background**: Deep dark gradient (near-black to dark charcoal)
- **Central Element**: Stylized spider with 8 legs
- **Decorative Elements**: 3-4 rotating gear shapes in background

### Color Palette
- **Background**: `#0a0a0f` to `#1a1a2e`
- **Spider Body**: Dark crimson `#8b0000` with highlights `#dc143c`
- **Spider Legs**: Gradient from body color to lighter tips
- **Gears**: Metallic bronze/copper tones (`#b87333`, `#cd7f32`, `#a0522d`)
- **Accent Glow**: Soft red/orange ambient lighting

### Typography
- Not applicable (clock face uses spider geometry only)

### Effects
- **Gear Rotation**: Continuous smooth rotation at varying speeds
- **Leg Twitching**: Random micro-animations using GSAP
- **Horizontal Flip**: Legs mirror based on time position
- **Ambient Pulsing**: Subtle glow effects on spider body

## Animation Specification

### Background Gears
- 3 gears rotating continuously
- Inner gear: clockwise, 20s rotation
- Middle gear: counter-clockwise, 30s rotation
- Outer gear: clockwise, 45s rotation
- Slight scale pulse on each gear

### Spider Legs (Clock Hands)
- 8 legs total, 4 on each side
- **Hour Legs (2)**: Point to current hour position, thicker, shorter twitches
- **Minute Legs (2)**: Point to current minute position, medium thickness
- **Second Legs (4)**: Rapid twitching, longest, most animation
- Each leg group rotates based on their respective time value
- Horizontal flip effect achieved via scaleX transformation

### Twitching Mechanism
- Random leg selected every 100-500ms
- Small rotation quick animation (±5°)
- MorphSVG paths slightly altered during twitch
- Second legs twitch more frequently

### Time Update
- Real-time clock synchronization
- Smooth interpolation between seconds
- Minute/hour hands update every minute/hour respectively

## Interaction Specification
- Passive display (no user interaction required)
- Optional: Hover effects on gears for speed variation

## Technical Implementation
- Pure HTML/CSS/JavaScript
- GSAP 3.x via CDN for animations
- MorphSVG plugin for path morphing
- SVG-based graphics for crisp scaling
- CSS animations for gear rotation base
- GSAP for complex spider animations

## Acceptance Criteria
1. ✅ Page loads with visible background gears rotating
2. ✅ Central spider visible with 8 animated legs
3. ✅ Legs point to correct positions based on current time
4. ✅ Hour leg: points to hour (12-hour format)
5. ✅ Minute legs: point to minutes
6. ✅ Second legs: twitch rapidly and sweep continuously
7. ✅ Legs exhibit horizontal flip effect
8. ✅ Clock updates in real-time
9. ✅ No console errors on load