# Architecture Overview

This document gives a high-level overview of the URL Shortener project and
how its main parts fit together.

## Overview

The URL Shortener is a Spring Boot application that:

- Accepts a long URL from the user
- Generates a short, unique code for that URL
- Stores the mapping between the short code and the original URL
- Redirects visitors who open the short link to the original destination

The project is also used to demonstrate a simple CI/CD workflow, with the
application built using Maven and packaged to run in a Docker container.

## Components

| Component | Responsibility |
| --- | --- |
| Client | Sends the long URL and opens generated short links |
| Spring Boot application | Handles requests, generates short codes and performs redirects |
| Storage layer | Keeps the mapping between short codes and original URLs |
| Docker | Packages the application so it runs the same way in every environment |
| GitHub Actions | Automates the build and checks for the project |
