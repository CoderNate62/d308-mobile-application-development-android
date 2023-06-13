Mobile Application Development (Android)
D308
Student: Nathaniel Allen

Note: The project instructions do not state which type of device(s) to test the app on, so a variety of different devices were used for testing. The most used two devices for testing was a Pixel 2 and Pixel 4 with API 30 installed. Also, “working_branch” of main project was used via git for all changes. No merge request has yet been entered.

App Information (From Section F):
Title of App: Vacation Scheduler
Purpose of App: To help with scheduling vacations.
Directions for how to operate app and reach all the rubric aspects: 
1. Home screen will show upcoming vacations (if any), ability to view full vacation list, or create new vacation.
2. Create new vacation with the following information: vacation title, hotel name, start date, end date, and whether an alert is desired. (Note: End date must fall after start date.) Click “Save This Vacation To List” after information is entered.
3. After all desired vacations are created, click on any vacation from list to view it.
4. From the Vacation Details screen, it is possible to: navigate to an existing excursion (if any exist), add excursions, edit the vacation details (changing or deleting), share the vacation, or go back to the vacations list.
5. If an excursion is desired, click “Add Excursion To Vacation”. Required information is: excursion title, excursion description, excursion date, excursion time, and whether an alert is desired. (Note: The excursion date must fall during the vacation time period.) When saved, the user is returned to the Vacation Details screen again.
6. After an excursion is created, it is possible to click on an excursion from the list presented to go to the Excursion Details page. On this page, it is possible to edit or delete the excursion.
7. From the Vacation Details page, it is also possible to click “Edit Vacation Details” which would allow any of the previously entered vacation information to be updated.
8. From the Vacation Details page, it is also possible to click “Share This Vacation” which will bring up the phone options to share via Bluetooth, email, SMS message, etc.
9. Returning to the full list of vacations from the Vacation Details page is also possible.
Which Android version to which the signed APK is deployed: API 30
Link to the git repository: https://gitlab.com/wgu-gitlab-environment/student-repos/nall171/d308-mobile-application-development-android.git (“working_branch” used for all changes)
Section A:
Initial setup of project completed on GitLab.
Git repository URL:
https://gitlab.com/wgu-gitlab-environment/student-repos/nall171/d308-mobile-application-development-android.git (“working_branch” used for all changes)
Git branch history (from GitLab Repository graph):


Section B:
Section B, Part 1
An example Android mobile application was created with Android Studio that would be compatible with Android 8.0 and higher.
Add/commit/push changes to working_branch via git.
An initial basic user interface was added by adding the following files:
app/src/main/res/layout/activity_main.xml
app/src/main/java/com/example/d308/MainActivity.java
app/src/main/AndroidManifest.xml
These additions were then tested and the Vacation Scheduler was shown to display without functionality.
A Vacation.java model file was made to: app/src/main/java/com/example/d308/model/Vacation.java
An Excursion.java model file was made to: app/src/main/java/com/example/d308/model/Excursion.java
Two Data Access Object (DAO) files for connecting to the database were made to:
app/src/main/java/com/example/d308/dao/ExcursionDao.java
app/src/main/java/com/example/d308/dao/VacationDao.java
Add/commit/push changes to working_branch via git.

Section B, Part 2:
Largely accomplished in the previous step with the additions of fields for title and hotel, along with buttons to select the start and end date, nonetheless some small fixes were made to previously created files.
Add/commit/push changes to working_branch via git.

Section B, Part 3:
Many of the letter subsections in Part 3 were worked on simultaneously. Initially, to make sure the prototype app was working properly in terms of having the ability to save vacations with the vacation name, hotel name, and dates, the following files were created or edited:
app/src/main/java/com/example/d308/dao/ExcursionDao.java
app/src/main/java/com/example/d308/dao/VacationDao.java
app/src/main/java/com/example/d308/model/Excursion.java
app/src/main/java/com/example/d308/model/Vacation.java
app/src/main/java/com/example/d308/repository/VacationRepository.java
app/src/main/java/com/example/d308/util/Converters.java
app/src/main/java/com/example/d308/viewmodel/VacationViewModel.java
app/src/main/java/com/example/d308/MainActivity.java
app/src/main/java/com/example/d308/VacationDetailActivity.java
app/src/main/java/com/example/d308/VacationListActivity.java
app/src/main/java/com/example/d308/VacationListAdapter.java
app/src/main/java/com/example/d308/VacationViewModel.java
app/src/main/java/database/AppDatabase.java
app/src/main/res/layout/activity_main.xml
app/src/main/res/layout/activity_vacation_detail.xml
app/src/main/res/layout/activity_vacation_list.xml
app/src/main/res/layout/vacation_item.xml 
app/src/main/AndroidManifest.xml

These additions allowed for a basic control of the app to add vacations, and a button to click that would show the list of vacations pulled from the database. The ability to select dates from a calendar was also incorporated into this basic initial app setup
Example screenshots from this early version:
   
Add/commit/push changes to working_branch via git.

Several fixes related to navigation, titles of screens, buttons, and enforcing the end date being after the beginning date were implemented.
The files affected in these changes were the following:
app/src/main/java/com/example/d308/dao/VacationDao.java
app/src/main/java/com/example/d308/model/Vacation.java
app/src/main/java/com/example/d308/repository/VacationRepository.java
app/src/main/java/com/example/d308/EditVacationActivity.java
app/src/main/java/com/example/d308/MainActivity.java
app/src/main/java/com/example/d308/VacationListActivity.java
app/src/main/java/com/example/d308/VacationListAdapter.java
app/src/main/java/com/example/d308/VacationViewModel.java
app/src/main/AndroidManifest.xml
app/build.gradle

Example screenshots:
  

Add/commit/push changes to working_branch via git.

Next, an alert was added per the instructions in 3e. Alert will trigger when a vacation is starting or ending. A checkbox was added to alert the user via the phone’s alert settings. The alert can be checked either in the initial creation of the vacation on the creation screen or when editing an existing vacation. Additionally, a “Toast” alert was set so that when a user sets an alert, a pop up message at the bottom of the screen reminds the user that the alert is set. Information stored as boolean in the database and checkbox is either checked or not when edited later, depending on value set.

Files created or changed for this operation:
app/src/main/java/com/example/d308/AlertReceiver.java
app/src/main/res/layout/activity_main.xml
app/src/main/res/layout/activity_edit_vacation.xml
app/src/main/java/com/example/d308/model/Vacation.java
app/src/main/java/com/example/d308/EditVacationActivity.java
app/src/main/AndroidManifest.xml


Example screenshots:
  


Add/commit/push changes to working_branch via git.

After this step, it was realized that there should be a vacation detail page that is displayed when the user clicks on an individual vacation in the list of vacations. This detail page should display the relevant details of the vacation, and give the option of editing the vacation instead of going directly to the edit page when the user clicks on the vacation. In response, a detail page was added “in between” the clicking of the vacation and the edit page for the user to view.
Files created or changed for this operation:
app/src/main/java/com/example/d308/VacationDetailActivity.java
app/src/main/java/com/example/d308/dao/VacationDao.java
app/src/main/java/com/example/d308/model/Vacation.java
app/src/main/java/com/example/d308/repository/VacationRepository.java
app/src/main/java/com/example/d308/MainActivity.java
app/src/main/java/com/example/d308/VacationListActivity.java
app/src/main/res/layout/activity_vacation_detail.xml
app/src/main/res/layout/activity_edit_vacation.xml

Example screenshots:

 

Add/commit/push changes to working_branch via git.

Next, per the instructions for B3f, a button was added to share the vacation details via the sharing feature. (Via the built in mobile apps, such as email, SMS, etc.) It is automatically populated with the displayed vacation details on the vacation detail page when the button is pressed by the user.
Files created or changed during this operation:
app/src/main/java/com/example/d308/VacationDetailActivity.java
app/src/main/res/layout/activity_vacation_detail.xml
Example screenshots:
 
Add/commit/push changes to working_branch via git.

Subsequently, functionality surrounding excursions was added to the app. These additions took the form of adding the ability for users to add excursions from the individual vacation view, displaying the added excursions as a list in the individual vacation view, the ability to click on an individual excursion and then update or delete the excursion. Some other minor visual and layout changes were also completed during this process.
Files created or changed for this operation:
app/src/main/java/com/example/d308/dao/ExcursionDao.java
app/src/main/java/com/example/d308/dao/VacationDao.java
app/src/main/java/com/example/d308/model/Excursion.java
app/src/main/java/com/example/d308/model/Vacation.java
app/src/main/java/com/example/d308/repository/ExcursionRepository.java
app/src/main/java/com/example/d308/repository/VacationRepository.java
app/src/main/java/com/example/d308/util/Converters.java
app/src/main/java/com/example/d308/CreateExcursionActivity.java
app/src/main/java/com/example/d308/EditExcursionActivity.java
app/src/main/java/com/example/d308/EditVacationActivity.java
app/src/main/java/com/example/d308/ExcursionListActivity.java
app/src/main/java/com/example/d308/ExcursionDetailActivity.java
app/src/main/java/com/example/d308/ExcursionListAdapter.java
app/src/main/java/com/example/d308/ExcursionViewModel.java
app/src/main/java/com/example/d308/MainActivity.java
app/src/main/java/com/example/d308/VacationDetailActivity.java
app/src/main/java/com/example/d308/VacationListActivity.java
app/src/main/java/com/example/d308/VacationListAdapter.java
app/src/main/java/com/example/d308/VacationViewModel.java
app/src/main/java/database/AppDatabase.java
app/src/main/java/com/example/d308/AlertReceiver.java
app/src/main/res/layout/activity_create_excursion.xml
app/src/main/res/layout/activity_edit_excursion.xml
app/src/main/res/layout/activity_edit_vacation.xml
app/src/main/res/layout/activity_excursion_detail.xml
app/src/main/res/layout/activity_excursion_list.xml
app/src/main/res/layout/activity_main.xml
app/src/main/res/layout/activity_vacation_detail.xml
app/src/main/res/layout/activity_vacation_list.xml
app/src/main/res/layout/excursion_item.xml
app/src/main/res/layout/vacation_item.xml
app/src/main/AndroidManifest.xml
app/build.gradle
build.gradle

Example screenshots:
       

Add/commit/push changes to working_branch via git.

Subsequently, an alert was set for excursions in the same manner that an alert is set for vacations, by a checkbox.

Files created or changed for this operation:
app/src/main/java/com/example/d308/model/Excursion.java
app/src/main/java/com/example/d308/dao/ExcursionDao.java
app/src/main/java/com/example/d308/repository/ExcursionRepository.java
app/src/main/java/com/example/d308/EditExcursionActivity.java
app/src/main/java/com/example/d308/EditVacationActivity.java
app/src/main/java/com/example/d308/ExcursionDetailActivity.java
app/src/main/java/com/example/d308/ExcursionListActivity.java
app/src/main/java/com/example/d308/ExcursionListAdapter.java
app/src/main/java/com/example/d308/ExcursionViewModel.java
app/src/main/java/database/AppDatabase.java

Example screenshots:
   

Add/commit/push changes to working_branch via git.

Next, per instructions for B4, “Excursion name” was changed to “Excursion title”. Also, date was adjusted to the same MMMM dd, yyyy format used elsewhere in the app, to maintain conformity.
Add/commit/push changes to working_branch via git.

Section C:
For Section C, most of the elements had already been created in Section B. However, the instructions seemed to indicate that the home screen should be something other than just the addition of a new vacation, which it had originally been. So, a redesigned home screen was created, which included a welcome message at the top, the text of the next upcoming vacation in the user’s list (or a message that says “No upcoming vacations.” if none are yet present in the list, and buttons to view the full vacations list or create a new vacation. The other screens mentioned for C had previously been created in B, so there did not seem to be a need to do anything else in this step.

Files created or changed for this operation:
app/src/main/java/com/example/d308/dao/VacationDao.java
app/src/main/java/com/example/d308/repository/VacationRepository.java
app/src/main/java/com/example/d308/HomeActivity.java
app/src/main/java/com/example/d308/VacationViewModel.java
app/src/main/res/layout/activity_home.xml

New home screen example screenshot:


Add/commit/push changes to working_branch via git.

Afterwards, there were a few minor titling fixes that were implemented.
Add/commit/push changes to working_branch via git.


Section D:
A storyboard was created to demonstrate the application flow.

Section D, Storyboards:


Section F:
A signed APK was created with screenshots of the process.
In Android Studio, click Build -->Generate Signed Bundle / APK…

Select “APK” radio button.

Select “Create new…” to create a new Key store path if one has never been created, then locate a Key store path, assign a Key store password, Key alias, Key Password, and Certificate fields.

When returned to the previous screen, click “Next”.

Select “release” for the Build Variant.

A pop up message gives the relevant information for the APK creation.

As a test, a new phone emulation was created, and the newly created .apk file (“app-release.apk”) was installed on the new phone emulation. (Pixel 4, API 30) The Vacation Scheduler was seen on the apps page and tested.
  
File “app-release.apk” included in files for project upload in the zip file, in the following path: \d308-mobile-application-development-android\app\release\

Section F:
Readme file created from this (current) document. Per instructions, the following information is included:
Title of App: Vacation Scheduler
Purpose of App: To help with scheduling vacations.
Directions for how to operate app and reach all the rubric aspects: 
1. Home screen will show upcoming vacations (if any), ability to view full vacation list, or create new vacation.
2. Create new vacation with the following information: vacation title, hotel name, start date, end date, and whether an alert is desired. (Note: End date must fall after start date.) Click “Save This Vacation To List” after information is entered.
3. After all desired vacations are created, click on any vacation from list to view it.
4. From the Vacation Details screen, it is possible to: navigate to an existing excursion (if any exist), add excursions, edit the vacation details (changing or deleting), share the vacation, or go back to the vacations list.
5. If an excursion is desired, click “Add Excursion To Vacation”. Required information is: excursion title, excursion description, excursion date, excursion time, and whether an alert is desired. (Note: The excursion date must fall during the vacation time period.) When saved, the user is returned to the Vacation Details screen again.
6. After an excursion is created, it is possible to click on an excursion from the list presented to go to the Excursion Details page. On this page, it is possible to edit or delete the excursion.
7. From the Vacation Details page, it is also possible to click “Edit Vacation Details” which would allow any of the previously entered vacation information to be updated.
8. From the Vacation Details page, it is also possible to click “Share This Vacation” which will bring up the phone options to share via Bluetooth, email, SMS message, etc.
9. Returning to the full list of vacations from the Vacation Details page is also possible.
Which Android version to which the signed APK is deployed: API 30
Link to the git repository: https://gitlab.com/wgu-gitlab-environment/student-repos/nall171/d308-mobile-application-development-android.git (“working_branch” used for all changes)

Part G:
Final project exported to zip file.
