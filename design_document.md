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

* Programming language: **Java**
* IDE / Editor: **IntelliJ Idea / VSCode**
* Version Control: **Gitlab**
* API platform: **Postman**
* Data fetching library: **Apache HttpClient**
* Code formatter: TBD

## 3\. Main components

The program consists of three pages.

#### 3.1. Landing page

The landing page consists of a sidebar on the left and a search view on the right. The sidebar component shows the user’s saved events for easy access to events the user plans to attend or finds interesting. The right side area is divided into a filters section and list view of event cards, with a search bar up at the top. The event cards will be populated with data fetched from the Ticketmaster API and each filter set by the user will edit the GET call to be sent. These filters could include the city, price range, date, etc.

The event card components will contain a summary of the event with the main details. Clicking on an event card will lead the user to the event page.

#### 3.2 Event page

The event page opens up as a full page height card that contains more info from the event the user picked. This screen will include more fields of data fetched from the TicketMaster API. From here the user will be prompted to search charging locations near to the event.

####  3.3 Charger view

Similar to the event view, this screen shows a list of card elements populated with data from the Open Charge Map API. On this screen the user can see the chargers that are nearest to the chosen events location with all relevant information about the charger.

## 4\. Structure of the program

The program follows the Model-View-Controller architectural pattern. Since our application consists of multiple views and two main types of data (Event and Charger), the model, view and controller are presented as packages that contain multiple classes.

The model contains the Charger and Event objects. The private parameters of these are updated via public setters and instances of both can be created and removed where needed.

The controller is responsible for the handlers. These take in a raw JSON response from the respective API endpoints, parse the relevant fields from the JSON and update the public setter methods of our Charger or Event objects.

The application consists of multiple views, which are all located under the view package. This also contains the UI component classes defined for card components, the searchbar and the sidebar.

The program can be divided into 4 components, that can be further divided into classes as follows:

* Data fetching: Retrieves data based on given API and parameters.
    * Params Class: parses given search parameters into string suitable for FetchData
    * FetchData Class: makes API call based on given API and parameters, returns raw JSON data

* Events: Receives fetched event data, handles, stores and passes it to UI
    * Class HandleEventData: parses fetched data, creates related Event objects.
    * Class Event: stores all relevant event data and passes it to UI when asked.

* Chargers: Receives fetched charger data, handles, stores and passes it to UI
    * Class HandleChargerData: parses fetched data, creates related Charger objects.
    * Class Charger: stores all relevant charger data and passes it to UI when asked. Contains one or more Connection objects.
    * Class Connection: holds data relating to charger connection, as one charger can have several connections.

* UI: Allows the user to make searches, displays resulting data objects and visualizes locations on a map.
    * JavaFX.
    * Gluon maps: Most likely candidate for map rendering and usage.

## 5\. Interfaces and information flow

Events  
The Event class consists of private string and float attributes, as well as public setters and getters for those attributes.

The EventHandler class parses the raw JSON output from the TicketMaster api, creates Event objects, stores them in a list attribute and populates all of the private fields of an event via the setter methods. The api provides a lot of information about events, but only a few of the most relevant pieces of information were chosen.

Chargers  
The Charger class has all private attributes, and public setters and getters for these attributes. One of the Charger attributes is a list of Connection objects that also have private attributes but public getters for these attributes.

The Handler class calls the constructors for the Charger and Connection classes, and sets the attributes according to the data provided by the FetchData class. The Connection attributes are set directly through the Connection constructor, and the Charger attributes are set using the Charger setter methods. The created Charger objects are returned as a list at the end of the parseChargerData function.

Frontend  
The frontend of our application uses Javafx. Once the application is launched, the first window that opens is the MainView. Each of the views use a BorderPane for the root layout, which allows for easy separation between the left, right and center of the screen. The UI has been broken into components, which are their own classes, such as the sidebar, searchbar and event cards. These components consist of stylized VBoxes and can easily be added to any section within the BorderPane.

The MainView is responsible for calling the FetchData class for the event information from TicketMaster. The response from the Eventhandler’s parse method is stored as a list, from which EventCard components will be created for each returned event.

Clicking on an event opens up the EventView. This view displays the detailed information about an event and includes more fields than the MainView. The idea is that from here, the user could navigate to the ChargerView based on the latitude and longitude parameters of an event.

Switching between views is currently handled in a Presenter class, which controls which stage object to show. This made initial development easy, since views could be worked on separately without paying attention to shared components. In the future, to make switching of the views faster and more user friendly, the approach could be adjusted to only render the necessary components.

Class diagram

![Class Diagram](images/class_diagram.png)
Figure 1: Class diagram

Sequence diagram

![Sequence Diagram](images/sequence_diagram.png)
Figure 2: Sequence diagram

## 6\. Reasoning behind the design

We are using the ModelViewController framework to separate different parts of functionality. We also try to separate classes into easy to understand and functional pieces for easy integration and testing.

The fetching of data, handling of events, handling of chargers and UI felt like the clearest separate parts of the program. Even though the event- and charger handler classes only have one function, we decided to separate them from the events and chargers to keep the blocks as small as possible, as the parsing of JSON data did not seem like a relevant part of the objects themselves. While implementing the Charger class we decided to also make the charger connections into objects of their own, as it seemed like the simplest way to save several types of connections to one charger object.

## 7\. Self-evaluation

We spent around two weeks just planning the design of the application, focusing mostly on the backend part of the program: fetching and handling of data. The plan has provided great help in the implementation, as we have been able to focus mostly on just writing the code, and we have stuck quite well to the original design.

During the implementation process we did notice some small parts of the plan weren’t ideal, and made changes to these parts. Changes were made mainly to the Charger attributes, as closer inspection of the data returned by the API revealed some fields were inconsistent, and that one charger location can have several chargers listed.

The biggest problem in our implementation process has been our lack of planning the frontend/UI. Because of this there was some uncertainty in how the handlers should store/pass the data to the frontend, and it is possible that we will need to make some changes to the backend to fulfil the needs of the frontend. This was mostly due to Java being a new programming language for our group and no-one in the team having prior experience with Javafx.

Regarding Events, we realized that the ticketmaster API lacks a consistent field for a detailed event description. We decided to pull the info field, which is mostly meant for explaining venue details, instead.

Our Figma prototype proved to be a good reference while developing the UI with Javafx. We tried to keep the initial design simple enough, so that we wouldn’t run into issues during development. We managed to get the base layout and card components quite close to the original prototype.

## 8\. Use of AI

We have planned and implemented the program ourselves, using AI only to assist in the following issues:

- Learning use of JSONObjects and JSONArrays, as Java is a new programming language to us
- Asking about the best coding style regarding private/public class attributes
- Troubleshooting a problem with calling the Open Charge Map API. Instead of data it returned “{"status":"error","description":"API requests by robots are temporarily disabled."}”. The fix was adding a User-Agent header.
- Generating the map with over 200 countries and their IDs
- Clarifying what are considered program components and modules
- Some help with parsing the ticketmaster API data for HandleEventData. It was primarily used with parsing json objects and arrays.
- Fixing package imports and dependencies while rebasing MRs.
- Figuring out what styling parameters are available in Javafx. Javafx doesn’t really have documentation for paddings, borders and backgrounds.