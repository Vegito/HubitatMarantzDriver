# Hubitat Marantz HDMI Controller

A custom Groovy driver for Hubitat that controls Marantz HDMI output selection via HTTPS.

## Features

- Control Marantz HDMI output (1, 2, 3) from Hubitat
- Handles self-signed SSL certificates
- Simple command-based interface

## Installation

1. In Hubitat: **Settings** → **Drivers Code** → **Create New Driver**
2. Copy the code from `MarantzHDMIController.groovy`
3. Save the driver
4. Create a new virtual device using this driver type
5. Enter your Marantz IP address in preferences

## Usage

In Hubitat, use the **setHDMI** command with output number (1, 2, or 3):
```
setHDMI(1)  // Switch to HDMI output 1
setHDMI(2)  // Switch to HDMI output 2
setHDMI(3)  // Switch to HDMI output 3
```

Use in Rule Machine by selecting the device and choosing the **setHDMI** action.

## Requirements

- Hubitat Elevation hub
- Marantz receiver with IP-based control enabled
- Marantz IP address accessible from your hub
