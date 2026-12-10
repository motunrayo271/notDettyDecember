const prompt = require ("prompt-sync")();

console.log(`MENU
        1 -> Phone book
        2 -> Messages
        3 -> Chat
        4 -> Call Register
        5 -> Tones
        6 -> Settings
        7 -> Call Divert
        8 -> Music
        9 -> Games
        10 -> calculator
        11 -> Reminders
        12 -> Clock
        13 -> profiles
        14 -> services
        15 -> SIM services
        16 -> Exit`);

let userInput = prompt("Enter any number of your choice");

   switch(userInput){
                case 1 : phoneBook();
                case 2 : Messages();
                case 3 : Chat();
                case 4 : callRegister();
                case 5 : tones();
                case 6 : settings();
                case 7 : callDivert();
                case 8 : music();
                case 9 : games();
                case 10 : calculator();
                case 11 : reminders();
                case 12 : clock();
                case 13 : console.log("profiles");
                case 14 : console.log("services");
                case 15 : console.log("simServices");
                case 16 : console.log("exit");



        }


console.log(`phoneBookFunctions

        1 -> Search
        2 -> Service numbers
        3 -> Add Name
        4 -> Erase
        5 -> Edit
        6 -> Copy
        7 -> Assign Tone
        8 -> Send b'card
        9 -> Options
       10 -> Speed Dials
       11 -> Voice Tags
        0 -> Go back to main menu`);

let userInput = prompt("Enter any of your choice");

       switch(userInput){ 
        phoneBookFunctions 
        case 1 : console.log(Search);
        case 2 : console.log(Service numbers);
        case 3 : console.log(Add Name);
        case 4 : console.log(Erase);
        case 5 : console.log(Edit);
        case 6 : console.log(Copy);
        case 7 : console.log(Assign Tone);
        case 8 : console.log(Send b'card);
        case 9 : console.log(Speed Dials);
        case 10 : console.log(Voice Tags);
        case 0 : console.log(Go back to main menu);
        default : console.log("________________");
        
        }


console.log(`Options
        
        1 -> Memory in use
        2 -> Type of view
        3 -> Memory status`);
          
let userInput = prompt("Enter any of your choice");

                   switch(Options){
                        case 1 : console.log(" Memory in use");
                        case 2 : console.log("Type of view");
                        case 3 : console.log("Memory status");
                         default -> console.log("________________");
                  } 


console.log(`Messages
         
           1 -> Write Messages
           2 -> Inbox
           3 -> Outbox
           4 -> Picture Messages
           5 -> Templates
           6 -> Smileys
           7 -> Message Settings
           8 -> info Service
           9 -> Voice mailbox number
           10 -> Service command editor
            0 -> Go back to main menu`);
             
let userInput = ("Enter any of your choice");
                  switch(Messages){
                      case 1 : console.log("Write Messages");
                      case 2 : console.log("Inbox");
                      case 3 : console.log("Outbox");
                      case 4 : console.log("Picture Messages");
                      case 5 : console.log("Templates");
                      case 6 : console.log("Smileys");
                      case 7 : messageSettings();
                      case 8 : console.log("info Service");
                      case 9 : console.log(" Voice mailbox number");
                      case 10 : console.log("Service command editor");
                      default : console.log("________________");
              }

