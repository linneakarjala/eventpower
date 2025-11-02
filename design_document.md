# Design document

### COMP.SE.110

### Finding the nearest charging station for a live event

##

## 1\. Overall use-case

The core idea of the project is to combine event data from Ticketmaster’s API with data from the Open Charge Map API to display information on the car chargers nearest to the chosen event location.

The application will enable the user to save events to favourites and the application will support a set of filters when searching for events. No actual bookings can be made with the program.

The chosen APIs are free up to a suitable limit from the course perspective, and functionality for our use-case has been verified by calling required API endpoints with Postman.

## 2\. Planned technologies

**Development tools**

- Programming language: **Java**
- IDE / Editor: **IntelliJ Idea / VSCode**
- Version Control: **Gitlab**
- API platform: **Postman**
- Data fetching library: **Apache HttpClient**
- Code formatter: TBD

## 3\. Main components

The program consists of three pages.

#### 3.1. Landing page

The landing page consists of a sidebar on the left and a search view on the right. The sidebar component shows the user’s saved events for easy access to events the user plans to attend or finds interesting. The right side area is divided into a filters section and list view of event cards, with a search bar up at the top. The event cards will be populated with data fetched from the Ticketmaster API and each filter set by the user will edit the GET call to be sent. These filters could include the city, price range, date, etc.

The event card components will contain a summary of the event with the main details. Clicking on an event card will lead the user to the event page.

#### 3.2 Event page

The event page opens up as a full page height card that contains more info from the event the user picked. This screen will include more fields of data fetched from the TicketMaster API. From here the user will be prompted to search charging locations near to the event.

#### 3.3 Charger view

Similar to the event view, this screen shows a list of card elements populated with data from the Open Charge Map API. On this screen the user can see the chargers that are nearest to the chosen events location with all relevant information about the charger.

(Note: Figma design prototype file shared also to TA's Tuni email)
