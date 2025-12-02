# COMP.SE.110 — Group assignment repository

# EventPower

This is a Java application for locating the nearest electric car chargers for an event.

# Used Apis
- TicketMaster
- OpenChargeMap

# API keys
API keys are stored as environment variables. These will need to be exported in order for the program to run. 
Follow these instructions for your operating system

## Windows

1. Open resources/application.properties
2. Replace the following variables with the api keys
  
```bash
ticketmaster.api.key=${TICKET_MASTER_API_KEY}
openchargemap.api.key=${OPEN_CHARGE_MAP_KEY}
```

Example
```bash
ticketmaster.api.key=xxxxxxxxx
openchargemap.api.key=yyyyyyyy
```

## Linux

1. Open up a terminal window from your ide
2. Run the following commands

```bash
export TICKET_MASTER_API_KEY=
export OPEN_CHARGE_MAP_KEY=
```

Example
```bash
export TICKET_MASTER_API_KEY=xxxxxxxxx
export OPEN_CHARGE_MAP_KEY=yyyyyyyy
```

## Mac

1. Open up a terminal window from your ide
2. Run the following commands

```bash
export TICKET_MASTER_API_KEY=
export OPEN_CHARGE_MAP_KEY=
```

Example
```bash
export TICKET_MASTER_API_KEY=xxxxxxxxx
export OPEN_CHARGE_MAP_KEY=yyyyyyyy
```


# Running the application

1. Make sure that you have the environment variables set up for the api keys
2. Navigate to the EventPower folder
3. Install dependencies with 
```bash
mvn clean install
```
4. Run the application with:

```bash
mvn javafx:run
```

# Tested platforms

The application has been tested in Windows 11 and Omarchy Linux 3.1 operating systems with Java 25 installed.

