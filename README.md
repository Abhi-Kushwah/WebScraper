# Task 6: Interactive Web Scraping

## Objective
Fetch data from a website and present it in a user-friendly way using a web scraping library.

## Features
- Input any website URL
- Extract headlines dynamically
- Display clean output
- Save results to file

## Technology Used
- Java
- Jsoup (HTML Parser)

## Steps Implemented

### 1. Website Selection
User inputs any website URL.

### 2. Data Fetching
Used Jsoup to connect and parse HTML.

### 3. User-Friendly Output
Formatted titles and links in readable format.

### 4. Testing
Tested on multiple websites.

## Folder Structure
WebScraper/
│── src/
│── bin/
│── lib/
│── output/
│── README.md

## How to Run

1. Compile:
javac -cp "lib/jsoup-1.22.2.jar" -d bin src\*.java

2. Run:
java -cp "bin;lib/jsoup-1.22.2.jar" Main

## Output
- Displays scraped data
- Saves to output/data.txt