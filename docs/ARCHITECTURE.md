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

## Request Flow

### Creating a short URL

1. The user submits a long URL to the application.
2. The application validates the submitted URL.
3. A short code is generated for the URL.
4. The short code and the original URL are stored together.
5. The generated short link is returned to the user.

### Opening a short URL

1. A visitor opens the short link in a browser.
2. The application extracts the short code from the request.
3. The stored mapping is looked up using that code.
4. If a match is found, the visitor is redirected to the original URL.
5. If no match is found, the application returns an appropriate error response.

## Build and Deployment

- The project is built with Maven using Java 17 and Spring Boot.
- The packaged application runs on port `8080`.
- The `Dockerfile` in the repository root builds a container image for the
  application, so it can be started with Docker without a local Java setup.
- The CI/CD workflow under `.github/workflows` runs automatically on pushes
  and pull requests, helping catch build problems before changes are merged.

## Future Improvements

- Support for custom short aliases chosen by the user
- Expiry dates for short links
- Click counts and basic analytics for each short link
- Rate limiting to prevent abuse of the shortening endpoint
- A simple web page for creating and managing short links
