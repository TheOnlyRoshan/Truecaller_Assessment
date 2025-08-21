# Project Truecaller Login README

This README file provides an overview of the project and instructions on how to set up and run the project on your local machine. The project is related to using Truecaller's login functionality for testing purposes. Please follow the steps below to get started.

## Table of Contents
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [Test Data](#test-data)
- [Downloading Truecaller APK](#downloading-truecaller-apk)
- [Running the Project](#running-the-project)

## Prerequisites

Before running the project, ensure you have the following tools installed on your system:

- [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/javase-downloads.html)
- [Apache Maven](https://maven.apache.org/download.cgi)
- [Android Emulator or Physical Device](https://developer.android.com/studio/run/emulator) with Truecaller APK installed

## Installation

To install the project, follow these steps:

1. unzip the project and import in your IDE


## Configuration

To set up the configuration for the project, you need to provide the device name and phone number in the `config.properties` file. Follow these steps:

1. Open the `config.properties` file located in the project.

2. Provide the required information for login:


## Test Data

The necessary test data has already been provided in the `config.properties` file. Please ensure that the data is up-to-date and accurate for your testing purposes.

## Downloading Truecaller APK

To download the Truecaller APK, follow these steps:

1. Go to the Google Play Store or the official Truecaller website.

2. Search for "Truecaller" in the search bar.

3. Locate the Truecaller app and click on the download or install button to get the APK.

4. Install the downloaded APK on your Android emulator or physical device.

## Running the Project

After completing the above steps, you are ready to run the project. Make sure you have the Android emulator or physical device connected and the Truecaller APK installed.

Use the following command to terminal to build and clean:

1. mvn clean

2. mvn install -DskipTests=true
