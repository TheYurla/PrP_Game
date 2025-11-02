import java.util.Scanner;
import java.time.Year;

public class Game {
    private static Scanner scanner;
    private static int score = 0;
    private static boolean hasChronoCrystal = false;
    private static boolean hasSecretDocs = false;
    private static boolean hasMegaphone = false;
    private static boolean calibrated = false; 
    private static boolean docsDelivered = false;
    private static boolean visitedSCW = false;
    private static boolean visitedWWII = false;
    private static boolean visitedMOON = false;
    private static boolean visitedCUBA = false;
    private static final int LAB = 0;
    private static final int HUB = 10;
    private static final int SCW_1936 = 11;
    private static final int WWII_1939 = 12;
    private static final int MOON_1969 = 13;
    private static final int CUBA_1898 = 14;
    private static final int END = 16;

    // Allowed commands
    private static final String[] VALID_MOVES = {
        "open", "calibrate", "take", "drop", "use", "quit", "report", "return", "scw", "wwii", "cuba", "apollo", "lab", "hub", "no pasaran", "deliver", "betray","destroy", "cuba libre", "board", "launch","observe", "resistance", "influence", "investigate", "rocket", 
    };


    public static void main(String[] args) {
        // Title
        System.out.println(
            "\033[94m" +
            "██████╗  █████╗  ██████╗██╗  ██╗" +
            "    ████████╗ ██████╗     " +
            "\033[93m" +
            "████████╗██╗  ██╗███████╗    ██████╗  █████╗ ███████╗████████╗\n" +
            "\033[94m" +
            "██╔══██╗██╔══██╗██╔════╝██║ ██╔╝" +
            "\033[91m" +
            "    ╚══██╔══╝██╔═══██╗    " +
            "\033[93m" +
            "╚══██╔══╝██║  ██║██╔════╝    ██╔══██╗██╔══██╗██╔════╝╚══██╔══╝\n" +
            "\033[94m" +
            "██████╔╝███████║██║     █████╔╝" +
            "\033[91m" +
            "        ██║   ██║   ██║    " +
            "\033[93m" +
            "   ██║   ███████║█████╗      ██████╔╝███████║███████╗   ██║   \n" +
            "\033[94m" +
            "██╔══██╗██╔══██║██║     ██╔═██╗" +
            "\033[91m" +
            "        ██║   ██║   ██║    " +
            "\033[93m" +
            "   ██║   ██╔══██║██╔══╝      ██╔═══╝ ██╔══██║╚════██║   ██║   \n" +
            "\033[94m" +
            "██████╔╝██║  ██║╚██████╗██║  ██╗" +
            "\033[91m" +
            "       ██║   ╚██████╔╝    " +
            "\033[93m" +
            "   ██║   ██║  ██║███████╗    ██║     ██║  ██║███████║   ██║   \n" +
            "\033[94m" +
            "╚═════╝ ╚═╝  ╚═╝ ╚═════╝╚═╝  ╚═╝" +
            "\033[91m" +
            "       ╚═╝    ╚═════╝     " +
            "\033[93m" +
            "   ╚═╝   ╚═╝  ╚═╝╚══════╝    ╚═╝     ╚═╝  ╚═╝╚══════╝   ╚═╝   \n" +
            "\033[0m" +
            "                                                                                \n" +
            "                  Back to the past                                      \n"+
            "                  by: Anna Balañá Zemanaj                                       \n"
        );

        // This allows the player to type commands and interact with the game. Ask for the player's name to personalize the game experience.
        scanner = new Scanner(System.in);

        System.out.println("What's your name time traveller?");
        String name = scanner.nextLine();

        System.out.println("And what's your year of birth, " + name + "?");
        int year;
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                year = Integer.parseInt(line); 
                break;
            } catch (NumberFormatException nfe) {
                System.out.println("Please type a valid year (e.g., 2004):");
            }
        }

        // Calculate the player's age using their birth year and display it.
        int age = calculateAge(year);
        System.out.println("You have lived " + age + " years of history.");

        // INITIALIZE GAME STATE
        int stateId = LAB; // stateId keeps track of the current game screen.
        int lastState = -1; // lastState helps detect when the player moves to a new state.

        // MAIN GAME LOOP: This loop keeps the game running until the player quits. It repeatedly prints the current state, gets input, and performs actions.
        while (true) {
            if (stateId != lastState) {
                printState(stateId);
                lastState = stateId;
            }

            String action = getInput(stateId);

            if (action.isEmpty()) continue;

            if (action.equals("quit")) {
                System.out.println("Goodbye " + name + "!");
                break;
            }

            if (action.equals("return")) {
                stateId = HUB;
                continue;
            }

            if (action.equals("report")) {
                printReport();
                continue;
            }

            stateId = takeAction(action, stateId); 

            // END CONDITIONS: If the player has visited all time periods, the game should end.
            if (gameShouldEnd() && stateId != END) {
                stateId = END;
            }

            if (stateId == END && lastState != END) {
                printReport();
                System.out.println("Type 'quit' to exit, or 'lab' to return to the lab and replay.");
            }
        }
    }


    /**
     * Calculates the player's age based on their year of birth.
     * This method demonstrates simple arithmetic operations and the use of Java's built-in Year class.
     */
    public static int calculateAge(int birthYear) {
        Year currentYear = Year.now(); // Get the current year from the system clock
        return currentYear.getValue() - birthYear; // Subtract birth year to calculate age
    }

    /**
     * Displays the list of valid commands based on the current game state and reads user input.
     * This method demonstrates input/output handling, conditionals, and string manipulation.
     */
    public static String getInput(int stateId) {
        String options;

        // Choose the valid commands to display based on the current game state.
        // This ensures the player always knows what actions are available.
        switch (stateId) {
            case LAB:
                options = "[valid: open | calibrate | take | drop | quit | report]";
                break;
            case HUB:
                options = "[valid: scw | wwii | cuba | apollo | lab | quit | report]";
                break;
            case SCW_1936:
                options = "[valid: take | deliver | betray | destroy | no pasaran | lab | quit | report]";
                break;
            case WWII_1939:
                options = "[valid: influence | resistance | observe | lab | quit | report]";
                break;
            case MOON_1969:
                options = "[valid: launch | take | destroy | observe | lab | quit | report]";
                break;
            case CUBA_1898:
                options = "[valid: cuba libre | investigate | lab | quit | report]";
                break;
            case END:
                options = "[valid: report | quit | lab ]";
                break;
            default:
                options = "[valid: quit | lab ]";
                break;
        }

        // Ask the player what they want to do and read their input.
        System.out.print("\nWhat would you like to do?\n" + options + "\n> ");
        String action = scanner.nextLine().trim().toLowerCase(); 

        if (contains(VALID_MOVES, action)) {
            System.out.println(action);
            return action; 
        }

        System.out.println("Invalid input, please try again.");
        return "";
    }

    /**
     * Checks if a given string is present inside an array.
     * This helper method is used to validate player commands.
     */
    public static boolean contains(final String[] array, final String v) {
        for (String i : array) if (v.equals(i)) return true; 
        return false; 
    }

    /**
     * Modifies the player's score and displays feedback.
     * This demonstrates the use of parameters and formatted output.
     */
    private static void addScore(int delta, String reason) {
        score += delta; 
        System.out.println("[Score " + (delta >= 0 ? "+" : "") + delta + "] " + reason + " (Total: " + score + ")");
    }

    /**
     * Displays a summary report of the player's progress, including inventory, score, and title.
     * Demonstrates conditionals and string concatenation to format dynamic information.
     */
    private static void printReport() {
        System.out.println("\n---- TEMPORAL REPORT ----");

        System.out.println("Inventory: "
                + (hasChronoCrystal ? "[Chrono-Crystal] " : "")
                + (hasSecretDocs ? "[Secret Documents] " : "")
                + (hasMegaphone ? "[Megaphone] " : "")
                + (!hasChronoCrystal && !hasSecretDocs && !hasMegaphone ? "[empty]" : ""));

        System.out.println("Score: " + score);

        // Assign a title to the player based on their score range.
        String title;
        if (score < 0) {
            title = "Enemy of Time";
        } else if (score < 20) {
            title = "Breaker of History";
        } else if (score < 40) {
            title = "Wanderer Between Timelines";
        } else if (score < 60) {
            title = "Guardian of History";
        } else {
            title = "Master of Time";
        }

        System.out.println("Title: " + title);
    }

    private static boolean visitedAll() {
        return visitedSCW && visitedWWII && visitedMOON && visitedCUBA;
    }

    private static boolean gameShouldEnd() {
        return visitedAll(); // The game ends if the player has visited all eras.
    }

    /**
     * Handles all player actions based on the current game state.
     * This method is the "core logic" of the game: it interprets player commands
     * and updates the game state, inventory, score, and story progression accordingly.
     */
    public static int takeAction(String action, int stateId) {
        // Use a switch to handle different game states (LAB, HUB, SCW_1936, etc.)
        // This ensures code is well structured and readable.
        switch (stateId) {

            // The laboratory is the starting state where the player prepares the Time Machine.
            case LAB:
                // Open the Time Machine door (only possible if conditions are met)
                if (action.equals("open")) {
                    if (hasChronoCrystal && calibrated) {
                        // Transition to HUB if the machine is ready
                        System.out.println(
                            "You step into the chamber and close the heavy door behind you.\n"
                        + "The Time Machine rumbles, lights flicker, and a giant screen lowers from above.\n"
                        + "Destinations scroll across it, fragments of history waiting to be revisited.\n"
                        + "The whole machine vibrates as it prepares to leap through time itself..."
                        );
                        return HUB;
                    } else {
                        // Warn the player if they haven't calibrated the machine yet
                        System.out.println("The door won’t budge. The Time Machine needs the Chrono-Crystal and must be calibrated first (calibrate).");
                        return LAB;
                    }
                }

                // Calibrate or "use" the machine
                if (action.equals("use") || action.equals("calibrate")) {
                    if (!calibrated && hasChronoCrystal) {
                        calibrated = true;
                        System.out.println("You place the Chrono-Crystal into the console. Lights surge to life, and the machine calibrates itself.");
                        System.out.println("Now the chamber seems ready. You may try 'open'.");
                    } else if (calibrated) {
                        System.out.println("The console is already calibrated. The Time Machine hums steadily.");
                    } else {
                        System.out.println("You try to use the console, but it rejects you, the Chrono-Crystal is missing.");
                    }
                    return LAB;
                }

                // Pick up the Chrono-Crystal
                if (action.equals("take")) {
                    if (!hasChronoCrystal) {
                        hasChronoCrystal = true;
                        System.out.println("You picked up the Chrono-Crystal. It vibrates with a faint blue light.");
                    } else {
                        System.out.println("You already have the Chrono-Crystal.");
                    }
                    return LAB;
                }

                // Drop the Chrono-Crystal
                if (action.equals("drop")) {
                    if (hasChronoCrystal) {
                        hasChronoCrystal = false;
                        System.out.println("You placed the Chrono-Crystal back on the pedestal.");
                    } else {
                        System.out.println("You have nothing to drop.");
                    }
                    return LAB;
                }
                return LAB;

            // The HUB is the central point where the player chooses which historical period to visit.
            case HUB:
                if (action.equals("scw")) return SCW_1936;
                if (action.equals("wwii")) return WWII_1939;
                if (action.equals("cuba")) return CUBA_1898;
                if (action.equals("apollo")) return MOON_1969;
                if (action.equals("lab")) return LAB;
                return HUB;

            // Player can influence the Spanish Civil War through different actions.
            case SCW_1936:
                visitedSCW = true; // Mark this era as visited
                if (action.equals("no pasaran")) {
                    addScore(+10, "Morale surges among defenders.");
                    return SCW_1936;
                }
                if (action.equals("take")) {
                    // Collect secret documents if available
                    if (!hasSecretDocs && !docsDelivered) {
                        hasSecretDocs = true;
                        System.out.println("You secure a bundle of Secret Documents from a Republican office. They must reach someone important.");
                    } else {
                        System.out.println("There are no more documents left, history has already been decided here.");
                    }
                    return SCW_1936;
                }
                if (action.equals("deliver") && hasSecretDocs && !docsDelivered) {
                    // Deliver documents to Republicans (positive outcome)
                    docsDelivered = true;
                    hasSecretDocs = false;
                    addScore(+20, "You delivered the documents to a Republican General.");
                    System.out.println(
                        "The Republican General looks up from the documents, his eyes burning with determination.\n"
                    + "He slams his fist on the table: 'At last, we know their plans! Rally the militias!'\n"
                    + "Runners dart into the streets with new orders, and barricades are reinforced.\n"
                    + "Outside, the chants of '¡No pasarán!' thunder louder as the Republic pushes back.\n"
                    + "Though the war will still scar Spain, for a moment, hope blazes bright."
                    );
                    return SCW_1936;
                }
                if (action.equals("betray") && hasSecretDocs && !docsDelivered) {
                    // Betray the Republic (negative outcome)
                    docsDelivered = true;
                    hasSecretDocs = false;
                    addScore(-20, "You handed the documents to Fascist agents.");
                    System.out.println(
                        "As the Fascist officer smirks and pockets the papers, gunfire erupts outside.\n"
                    + "The Republic's defenses crumble faster than expected."
                    );
                    return SCW_1936;
                }
                if (action.equals("destroy") && hasSecretDocs && !docsDelivered) {
                    // Destroy documents (neutral outcome)
                    docsDelivered = true;
                    hasSecretDocs = false;
                    addScore(0, "You destroy the documents. History follows its original course.");
                    return SCW_1936;
                }
                if (action.equals("hub") || action.equals("lab")) return HUB;
                return SCW_1936;

            // Actions that slightly influence the start of World War II.
            case WWII_1939:
                visitedWWII = true;
                if (action.equals("resistance") ) {
                    addScore(+10, "You pass coded warnings to Allied diplomats.");
                    System.out.println(
                        "Under the cover of darkness, you slip coded messages into the hands of Allied envoys.\n"
                    + "Maps are redrawn, alliances whispered into existence a few days earlier than in history.\n"
                    + "The men thank you with hurried nods, their eyes heavy with the weight of nations.\n"
                    + "Your efforts tip the scales slightly. Alliances form faster, though the storm of war still arrives."
                    );
                    return WWII_1939;
                }
                if (action.equals("influence") ) {
                    addScore(+5, "You smuggle ration coupons to a family hiding in the shadows.");
                    System.out.println(
                        "In a dim alley, a desperate family stares at you with hollow eyes.\n"
                    + "You press ration coupons into their trembling hands. A child smiles faintly, clutching bread as though it were treasure.\n"
                    + "Hope flickers in the darkness of occupied Europe, a small flame against a coming inferno."
                    );
                    return WWII_1939;
                }
                if (action.equals("observe")) {
                    addScore(0, "You watch silently as Europe slides into war.");
                    System.out.println(
                        "You stand among diplomats in smoke-choked rooms and generals around war tables.\n"
                    + "No one sees you, no one hears your voice and yet you feel history creaking forward.\n"
                    + "Your silence allows events to march on as they always did, unaltered and merciless."
                    );
                    return WWII_1939;
                }
                if (action.equals("hub") || action.equals("lab")) return HUB;
                return WWII_1939;

            // Player can influence or sabotage the Apollo 11 mission.
            case MOON_1969:
                visitedMOON = true;
                if (action.equals("launch")) {
                    addScore(+15, "You strap in and ride the Saturn V into the heavens.");
                    System.out.println(
                        "The ground trembles as the Saturn V engines ignite, a roar like the voice of gods.\n"
                    + "You feel your body pressed into the seat as Earth falls away beneath you.\n"
                    + "Moments later, silence — the endless void of space cradles you.\n"
                    + "With a final jolt, the lunar module touches down on grey dust.\n"
                    + "You climb down the ladder, leaving the first human footprints on the Moon.\n"
                    + "History bends: it is YOUR name, not Armstrong’s, carved into eternity."
                    );
                    return MOON_1969;
                }
                if (action.equals("take")) {
                    addScore(+5, "You sneak a piece of commemorative memorabilia from Mission Control.");
                    System.out.println(
                        "While the engineers cheer and count telemetry, you quietly slip a mission badge into your pocket.\n"
                    + "A small, forbidden token — proof you stood in the heart of Apollo 11’s triumph."
                    );
                    return MOON_1969;
                }
                if (action.equals("observe") || action.equals("drop")) {
                    System.out.println(
                        "You remain in Mission Control, watching history unfold on flickering screens.\n"
                    + "Voices crackle through headsets, 'The Eagle has landed.'\n"
                    + "Tears and applause erupt around you as Armstrong takes his first step.\n"
                    + "You choose not to interfere, letting the dream of humanity play out untouched."
                    );
                    return MOON_1969;
                }
                if (action.equals("destroy")) {
                    addScore(-30, "You sabotage the Saturn V rocket. Humanity never reaches the Moon.");
                    System.out.println(
                        "You cut wires in the shadows of the towering rocket.\n"
                    + "The countdown reaches zero — and instead of triumph, a deafening explosion engulfs the launch pad.\n"
                    + "Gasps turn to screams in Mission Control. The Moon becomes a dream deferred.\n"
                    + "Smoke rises into the Florida sky, and history shatters.\n"
                    + "Your name is erased, whispered only as a curse among engineers and dreamers."
                    );
                    return MOON_1969;
                }
                if (action.equals("hub") || action.equals("lab")) return HUB;
                return MOON_1969;

            // Actions that influence the events leading up to the Spanish–American War.
            case CUBA_1898:
                visitedCUBA = true;
                if (action.equals("cuba libre")) {
                    addScore(+5, "Your cry stirs the crowd into chants of freedom.");
                    System.out.println(
                        "You leap onto a wooden crate in Havana Harbor and shout: '¡Cuba Libre!'\n"
                    + "At first, silence — then a spark. The crowd erupts, fists raised, voices echoing yours.\n"
                    + "Torches flare, banners rise, and the call for freedom spreads like wildfire through the night."
                    );
                    return CUBA_1898;
                }
                if (action.equals("board") || action.equals("investigate")) {
                    addScore(+15, "You sneak aboard the USS Maine and uncover volatile ammunition.");
                    System.out.println(
                        "Moving under the cover of shadows, you slip past dozing sailors onto the USS Maine.\n"
                    + "Below deck, you find crates stacked high, filled with unstable ammunition sweating in the humid night.\n"
                    + "One spark would ignite a chain reaction — a disaster waiting to happen.\n"
                    + "You step back into the cool night air, the weight of what you saw pressing heavily on your mind."
                    );
                    return CUBA_1898;
                }
                if (action.equals("observe") || action.equals("drop")) {
                    addScore(-5, "You remain a silent observer as the night unfolds.");
                    System.out.println(
                        "You lean against a lamp post, blending into the restless crowd.\n"
                    + "The USS Maine sits proud in the harbor, lanterns glowing faintly on deck.\n"
                    + "You hear whispers of war in hushed Spanish and English voices, but you do nothing.\n"
                    + "Hours later, the night closes over the city, and history marches on without your touch."
                    );
                    return CUBA_1898;
                }
                if (action.equals("hub") || action.equals("lab")) return HUB;
                return CUBA_1898;

            // Final state: show ending text or allow replay.
            case END:
                if (action.equals("lab")) return LAB;
                printState(END);
                return END;

            default:
                return LAB;
        }
    }

    /**
     * Prints the narrative text (story description) associated with the current state of the game.
     * This method is responsible for providing the player with immersive storytelling,
     * contextual information, and instructions on available actions.
     * 
     * It uses a switch statement to select the correct story text based on the current state ID.
     * This demonstrates conditionals and string handling — essential programming concepts.
     */
    public static void printState(int stateId) {
        String story; 

        switch (stateId) {

            // The starting point of the game where the player learns about the Time Machine.
            case LAB:
                story = "You are in a dim laboratory. The smell of old copper wires and ozone fills the air.\n"
                    + "The Time Machine hums faintly at the center of the room, its ring glowing with shifting colors.\n"
                    + "On a pedestal lies a humming Chrono-Crystal, the heart of the machine.\n"
                    + "A console covered in blinking lights stands nearby, waiting to be activated.\n"
                    + "Papers are scattered on the floor, some filled with sketches of strange devices, others with warnings about changing history.\n"
                    + "The air vibrates with anticipation, as if the past itself is calling to you.\n"
                    + "But the chamber will only unlock once you have taken the Chrono-Crystal and calibrated the console with it.\n";
                break;

            // The main menu of the game — where the player chooses which historical period to visit.
            case HUB:
                story = "You stand in the Time Chamber. Four portals shimmer:\n"
                    + "   SCW: Barcelona, **1936** (Spanish Civil War)\n"
                    + "   WWII: Europe, **1939** (WWII outbreak)\n"
                    + "   CUBA: Havana Harbor, **1898** (Spanish–American War)\n"
                    + "   APOLLO: **1969** (Moon Landing)\n"
                    + "   LAB to return to the laboratory at any time.";
                break;

            // Provides historical context and possible actions for the SCW time period.
            case SCW_1936:
                story = "Barcelona, 1936. Barricades and tense voices fill the streets. The Republic scrambles to organize.\n"
                    + "In a dusty office you find **Secret Documents** that could change the course of the war.\n"
                    + "You can **take** to secure them.\n"
                    + "Once taken, decide: **deliver** (to a Republican General), **betray** (to Fascists) or **destroy** them.\n"
                    + "You can also rally spirits with **no pasaran**.\n"
                    + "Type **lab** to return to the Time Chamber.";
                break;

            // Explains the situation in 1939 and hints at possible actions (influence, resistance, observe).
            case WWII_1939:
                story = "Europe, 1939. The world holds its breath as lines on maps harden into frontlines.\n"
                    + "Diplomats shuffle papers in smoke-filled rooms, generals whisper over strategy tables.\n"
                    + "You sense the storm of war coming, and history hangs in the balance.\n"
                    + "Here, you may try to influence events with **influence**, "
                    + "inspire resistance with **resistance** or simply **observe**.\n"
                    + "When your role here is complete, type **lab** to return to the Time Chamber.";
                break;

            // Sets the scene for Apollo 11 and offers choices that affect humanity's greatest achievement.
            case MOON_1969:
                story = "Mission Control, Houston, July 1969. Giant monitors flicker with telemetry, and the room hums with anxious voices.\n"
                    + "The countdown echoes: 'T-minus 30 seconds…'\n"
                    + "You feel a strange tug from the Time Machine, as if it could thrust you onto the rocket itself.\n"
                    + "Will you dare to **launch** and step into the astronaut's boots, becoming part of Apollo 11?\n"
                    + "You could also **destroy** the rocket, sabotaging humanity's greatest dream.\n"
                    + "Or remain in Mission Control with **observe**, watching as Neil Armstrong and Buzz Aldrin make history.\n"
                    + "Type **lab** to return to the Time Chamber when ready.";
                break;

            // Introduces the prelude to the Spanish–American War and the player's possible interventions.
            case CUBA_1898:
                story = "Havana Harbor, 1898. The USS Maine looms at anchor, its crew laughing on deck, unaware of their fate.\n"
                    + "Dockworkers whisper of rising tensions between Spain and the United States.\n"
                    + "You feel the weight of history pressing on your shoulders — the explosion of the Maine will ignite a war.\n"
                    + "Do you dare to intervene? Try **investigate** to sneak aboard the ship.\n"
                    + "Or stir the crowd with a cry of **cuba libre**, fanning revolutionary spirit.\n"
                    + "You may also remain a silent witness with **observe**, letting events play out unchanged.\n"
                    + "Type **lab** to return to the Time Chamber when ready.";
                break;

            // Determines which ending story to show based on player's actions, score, and items collected.
            case END:
                if (visitedAll() && score >= 70 && hasChronoCrystal) {
                    // Best possible ending — player mastered time.
                    story = "The Time Machine roars with divine energy as you return.\n"
                        + "Having visited every turning point and shaped history with wisdom,\n"
                        + "you are crowned *Master of Time*. Your name is etched into eternity,\n"
                        + "whispered by generations across centuries.";
                } else if (visitedAll() && score >= 40) {
                    // Good ending — player guided history but not perfectly.
                    story = "You return to the lab, your journey complete.\n"
                        + "You did not master every event, but you guided history’s flow.\n"
                        + "Legends will call you the *Guardian of History*.";
                } else if (score < 0) {
                    // Worst ending — player's choices harmed history.
                    story = "The Time Machine convulses violently as you stagger back.\n"
                        + "Your meddling has shattered timelines. Empires fall before their time,\n"
                        + "dreams die unborn. You are remembered only as the *Enemy of Time*.";
                } else if (hasChronoCrystal && hasSecretDocs && hasMegaphone) {
                    // Secret ending — player discovered a hidden path.
                    story = "As you place the relics together inside the console, the Time Machine awakens anew.\n"
                        + "A hidden pathway reveals itself — the chance to create a *new history*,\n"
                        + "a world rewritten by your choices alone. Few travellers ever unlock this fate.";
                } else {
                    // Default ending — the player did not influence much.
                    story = "The Machine powers down quietly.\n"
                        + "You drift back into obscurity. The world turns, hardly touched by your hand.\n"
                        + "Perhaps another traveller will succeed where you faltered.";
                }
                story += "\n\nType **report** to see your final score, or **quit** to exit.";
                break;

            default:
                story = "You drift between eras… perhaps return with **lab**.";
                break;
        }

        System.out.println("\n" + story);
    }


}
