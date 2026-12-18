# Tourism Management System (Java Swing)

OOP lab project: manage tour packages and tourists, create bookings, and cancel bookings.

## Java files

- `src/main/Main.java` — starts the application.
- `src/model/Person.java` — abstract parent class.
- `src/model/Tourist.java` — tourist model extending `Person`.
- `src/model/TourPackage.java` — destination, duration, price, and seat count.
- `src/model/Booking.java` — booking information and date.
- `src/service/TourismService.java` — adds/searches/updates/deletes packages, registers tourists, and handles bookings.
- `src/ui/TourismManagementGUI.java` — Swing user interface.

## Run in Eclipse IDE

1. Extract `TourismManagementSystem.zip` to a folder.
2. Open Eclipse and choose **File > Import...**.
3. Select **General > Existing Projects into Workspace**, then click **Next**.
4. Browse to the extracted `TourismManagementSystem` folder. Make sure the project is checked, then click **Finish**.
5. In Package Explorer, expand the project and open `src > main > Main.java`.
6. Right-click `Main.java`, choose **Run As > Java Application**.

Use Java 8 or later. If Eclipse asks for a JRE, select an installed JDK/JRE from **Window > Preferences > Java > Installed JREs**.

## Try the application

Five sample packages are included: P001 (Cox's Bazar), P002 (Sajek Valley), P003 (Sundarbans), P004 (Bandarban), and P005 (Sylhet). A sample tourist is included with ID `T001`. Try a booking with any package ID from P001 to P005 and `T001`. The program displays the generated Booking ID in a message; use that ID to cancel the booking.

All records are held in memory while the app is running. Closing the program clears the records and sample data is loaded again at the next launch.

## Submission reminders

Take your own screenshots from Eclipse showing the Package Explorer project structure and the running application. Add the GitHub repository link after you upload the project. Rename the final submission file with your Student ID as required by your instructor.
