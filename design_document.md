# Design document

### COMP.SE.110

### Finding the nearest charging station for a live event

## 

## 1\. Overall use-case

This program combines event data from Ticketmaster’s API with data from the Open Charge Map API to display information on the car chargers nearest to the chosen event location. The user is able to save events to favourites and the application supports searching for events with a keyword, like event segment or name. The user can also select the radius at which chargers are displayed. No actual bookings can be made with the program.

## 2\. Technologies

**Development tools**

* Programming language: **Java**
* IDE / Editor: **IntelliJ Idea / VSCode**
* Version Control: **Gitlab**
* API platform: **Postman**
* Data fetching library: **Springboot RestTemplate**

## 3\. Main UI components

The UI consists of three main pages.

#### 3.1. Landing page

The landing page consists of a sidebar on the left and a search view on the right. The sidebar component shows the user’s saved events for easy access to events the user plans to attend or finds interesting. The right side shows a list view of event cards, with a search bar at the top. The event cards are populated with data fetched from the Ticketmaster API, and contain a summary of the events with the main details. Clicking on an event card will lead the user to the event page.

#### 3.2 Event page

The event page opens up as a full page height card that contains more info from the event the user picked. This screen will include more fields of data fetched from the TicketMaster API. From here the user will be prompted to search charging locations near to the event.

####  3.3 Charger view

Similar to the landing page, this screen shows a list of card elements populated with data from the Open Charge Map API. On this screen the user can see the chargers that are nearest to the chosen events location with all relevant information about the charger. There is also a map on the right, visualising the charger locations in relation to the event location.

## 4\. Structure of the program

The main components of the program are the controller, service, entity, repository, dto, view and utils packages, most of which contain several classes. The program is built on the Java based web application framework Springboot.

Controller: reacts to different web search paths by calling related services

- EventController: handles event-related paths
- ChargerController: handles charger-related paths

Service: performs operations required for events and chargers in back-end

- EventService: performs actions regarding events in the repository, such as saving, retrieving and deleting. Uses EventDataHandler.
- EventDataHandler: creates Event-object based off JSON received from Ticketmaster’s API
- ChargerService: performs actions regarding chargers in the repository, such as saving, retrieving and deleting. Uses ChargerDataHandler.
- ChargerDataHandler: creates Charger-object based off JSON received from OpenChargeMap’s API

Entity: models the needed data objects

- Event: object with all required event data
- Charger: object with all required charger data. Contains list of Connection-objects.
- Connection: object with all required connection data

Repository: the database storing events and chargers

- EventRepository: stores all events
- FavoriteEventRepository: stores user’s favorite events
- ChargerRepository: stores all chargers

DTO: models data-transfer-objects

- ChargerDTO: represents Charger-object, used for passing charger data between back- and front-end.
- ConnectionDTO: represents Connection-object, carried by the ChargerDTO
- EventDTO: represents Event-object, used for passing event data between back- and front-end.

Utils: collection of helper classes

- ApiClient: Used to fetch external data from TicketMaster and OpenChargeMap
- EventApiClient: Used to fetch internal event data, handles requests to the application’s internal endpoints for interacting with the event repository.
- ChargerApiClient: Used to fetch internal charger data, handles requests to the application’s internal endpoints for interacting with the charger repository.
- ChargerReferenceData: provides charger attributes (such as connection type, usage type) in string format based on attribute IDs
- ChargerMapper: creates ChargerDTO based off Charger-object
- EventMapper: creates EventDTO based off Event-object
- CoordinateValidator: Checks whether a given coordinate is valid

View: renders user interface

- Uses JavaFX for UI components
- Gluon Maps for displaying events and chargers on a map
- Components: UI components such as cards and search bar
- MainView: displays landing page
- EventView: displays the page for one event
- ChargerView: displays the page for chargers close to chosen event
- Presenter: switches from one page to another

Class diagram
![Class Diagram](images/class_diagram.png)
Figure 1: Class diagram


## 5\. Interfaces and information flow

Controller & service  
In the controller and service layers there is hierarchy of the controller, service and handler classes, where the handler class works for the service class, and the service class works for the controller. These are implemented separately for events and chargers, but follow the same logic. The service class provides methods for fetching data and editing the state of the database, relying on the ApiClient to fetch data from external APIs. The raw data received from the external APIs is passed to the handler class to be appropriately modified. The methods provided by the service class are used by the controller class, which simply calls service methods according to the HTTP requests it receives.

Entity & DTO  
The entity and dto packages provide the models for the data to be stored and transferred. They have private attributes, with public setters (for entities) and getters (for both entities and DTOs). In the back-end they are mostly passed around as containers for information, but their content is utilized in the view when we want to display the acquired data.

Repository  
The repositories act as a way to save and access the event, charger and favoriteEvent objects. The database in question is H2, an SQL-based java database that is maintained during application runtime. Springboot automates most of the repositories functionalities, although queries by id and title are created and utilized manually.

Utils  
The classes in the utils package provide services that are needed, but not central to the other classes. The ApiClient fetches data from an external API, which allows the service layer to get the requested data from Ticketmaster and OpenChargeMap.

The EventApiClient and ChargerApiClient send HTTP requests to the application’s internal API, which is handled by the controller. These internal api clients provide the connection from the front-end to back-end.

The ChargerReferenceData provides conversion between the attribute IDs received from the external API and the names and explanations of these attributes. It is used by the ChargerDataHandler as an alternative to the handler doing all conversions by itself.

The mapper classes perform conversions from entities to DTOs, which is used by the service layer.

The coordinate validator is used by the charger view that verifies that the location reported by the event or charger is considered "legal". This means that obviously wrongly reported coordinates are handled gracefully.

View  
The view component renders the user interface, and reacts to user events by calling the EventApiClient and ChargerApiClient. These deliver an HTTP request to the back-end, and deliver the resulting data back to the front-end, resulting in an update of the program view. The view communicates with the back-end only through these HTTP requests.

Sequence diagram  
![Sequence Diagram](images/sequence_diagram.png)
Figure 2: Sequence diagram

## 6\. Design decisions

Originally the program design consisted of four main parts: the data fetching, the events, the chargers and the user interface. We attempted to fit these into a simple Model-View-Controller architecture, resulting in a controller with many different responsibilities. Based on the midterm submission feedback, we changed the architecture and added several new layers to reduce the responsibilities of the controller and better separate the different tasks into different parts of the program. We tried to follow SOLID principles while doing this, especially we tried to follow the single responsibility principle and Liskov Substitution principle throughout the project.

The service layer took over several tasks from the controller, and the repository was added with the intent of having a database instead of storing our data in the program memory. The data objects are stored in the repository, and we introduced DTOs to transfer that data to the frontend. In our current program the DTOs are identical to the entities they represent, but separating the storage data and the transfer data into different objects allows for easier changes and expansion of the program in the possible future.

In the first iteration (before the midterm submission) we split the work into an event part and a charger part, and worked on these in pairs. As the second iteration introduced several new programming concepts, we each took one new layer as our responsibility. The frontend was developed as a group effort, and at the end we split our focus on finalizing the program code, unit testing and documentation.

## 7\. Self-evaluation

We spent the first two weeks of the project planning the design of the application, focusing mainly on the fetching and handling of data. The plan provided great help in the beginning of the implementation, as we were able to focus on just writing the code. During the implementation we did notice some parts that needed to be adjusted, mainly regarding the event and charger attributes we could construct from the API data. The biggest problem in our design process before the midterm submission was a slight lack in planning the frontend, which was mostly due to our inexperience with Java programming.

Following the midterm feedback, the intended structure of our program changed drastically, shifting our focus from design to learning new programming concepts. The previously implemented parts proved useful in the new version as well, but the new layers were implemented mainly based on the example provided by our TA and online tutorials, as these concepts were new to us and thus difficult to plan ourselves. Our main takeaway from this project is that a smooth design process requires a thorough understanding of the expectations for the program and the structures and frameworks to be used.

## 8\. Use of AI

We have planned and implemented the program ourselves, using AI only to assist in the following issues:

- Learning use of JSONObjects and JSONArrays, as Java is a new programming language to us
- Asking about the best coding style regarding private/public class attributes
- Troubleshooting a problem with calling the Open Charge Map API. Instead of data it returned “{"status":"error","description":"API requests by robots are temporarily disabled."}”. The fix was adding a User-Agent header.
- Clarifying what are considered program components and modules
- Some help with parsing the ticketmaster API data for HandleEventData. It was primarily used with parsing json objects and arrays.
- Fixing package imports and dependencies while rebasing MRs.
- Figuring out what styling parameters are available in Javafx. Javafx doesn’t really have documentation for paddings, borders and backgrounds.
- Understanding the use of DTOs and how to perform the mapping
- Helping with syntax while implementing endpoint mappings in controllers.
- Helping to understand how to use mappoints.
- How to round map corners
- Helping to fix errors when the app did not compile.
- Creating mock event data