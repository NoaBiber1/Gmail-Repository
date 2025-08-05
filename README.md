  <img width="100" alt="image" src="https://github.com/user-attachments/assets/65777939-a69f-4417-8e78-cf3ad9d03896" />
 
#   "Me-Mail" - Gmail-like REST API – Fullstack Project


##  System Overview

This project implements a modular fullstack Gmail-like mail system with:
-  A **C++ TCP Server** for blacklist validation (Bloom Filter logic).
-  A **Node.js + Express REST API** to manage users, mails, labels, spam filtering, and favorites.
-  A **React Frontend** simulating a Gmail-style user interface.
- **Bootstrap** - A CSS framework for building responsive desktop websites
- An **Android App** built with MVVM + Room + Retrofit to send, receive, and search emails on mobile.
- The system uses the MVC architecture and allows real-time validation between the Node.js backend and the C++ server over TCP.
-  **MongoDB** used for persistent storage of users, mails, labels, and drafts.




---

##  Features
- JWT-based user authentication.
- Mail creation, deletion, draft saving, spam marking, and favorites.
- Blacklist support with automatic updates from the C++ server.
- Custom routing in React using React Router.
- Drafts and real-time spam filtering logic.
- Advanced filters on backend (`/api/mails?isSpam=true&isFavorite=false`, etc).
- MongoDB persistence with Mongoose (Node.js).

---

## Running with Docker Compose
To simplify deployment and development, the system supports Docker Compose with three services:

- cpp-server: C++ TCP server for Bloom filter operations.
- node-server: RESTful API written in Node.js/Express.
- react-app: Frontend UI built with React.

### Setup
1. Build and start all services with Docker Compose:

```bash
docker compose up --build
```
2. Open the client in your browser (for the react app):
Navigate to `http://localhost:3000` to access the client application.

3. Running Android App
- Clone the project and open the Android module in Android Studio (branch Main)
-  Make sure the backend is running (Docker Compose in step 1)
- Click ▶️ Run from the top toolbar in Android Studio.


### Ports
- React App: `http://localhost:3000`
- Node.js API: `http://localhost:9090`
- C++ Bloom Server: `localhost:7070` (TCP socket)

Example: Advanced Mail Search
Use the following curl command to test advanced filtering
```bash
curl -X GET "http://localhost:9090/api/mails/advanced?folder=inbox&isFavorite=true&sender=1&startDate=2025-06-01&endDate=2025-06-30" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

> ***Note:*** Replace YOUR_TOKEN with your valid JWT.



### Compiling & Running Documentation (via WSL):
![image](https://github.com/user-attachments/assets/76b95638-0fe7-45ea-b6f8-08e484468a1c)

![image](https://github.com/user-attachments/assets/6b61dea9-5a69-45ba-8d7f-667f2ee4af30)

---
## System Features
* To use two users simultaneously, you need to log in to one as usual and the other in an incognito window.
* The .env file is exposed here, although it should be hidden, for exercise purposes only.
* All mails that contain blacklisted URLs go to spam automatically.
* When a user edits an email, the updated version is visible only to them.
* You can't edit an email that's in the Spam folder. To edit it, you'll need to remove it from Spam first.
---


##  User Operations Via React App

### Registration and Login

#### Create A New MeMail User:
<img width="750" height="300" alt="image" src="https://github.com/user-attachments/assets/579a6b8d-e92e-46d6-94fa-a532f1258655" />


Registers a new user by providing a unique username and password, creating an account in the system.
> To register, you can go to the following API: `http://localhost:3000/register`

#### Login To MeMail:
<img width="500" alt="image" src="https://github.com/user-attachments/assets/5213b4b4-51d7-4c2e-ba85-2c49d4ea9461" />

Authenticates an existing user by verifying their credentials and returning a valid access token.
> To log in, you can go to the following API: `http://localhost:3000/login`




### Managing emails

#### Send A New Mail:
Sends a new email by specifying the recipient, subject, and content. The mail is saved in the "Sent" folder.

![image](https://github.com/user-attachments/assets/6612c9f1-87d9-4493-a1a1-7895e99e157d)

1. After login, find the "Compose" button on the top left of the screen, press it.
<img width="350" alt="image" src="https://github.com/user-attachments/assets/8b7361d8-a4b6-46ee-97ab-adbf85af01cf" />
  
2. A new mail window will be opened - fill the relevant fields and write there the mail content. Then press the "Send" button.



#### Edit A Mail:
<img width="120" alt="image" src="https://github.com/user-attachments/assets/f7cc5f1d-0840-4290-9910-84aa85ffff6b" />

Allows editing a draft or previously saved mail before sending or re-saving it.

> ***Note:*** When a user edits an email, the updated version is visible only to them.
> 
> You can't edit an email that's in the Spam folder. To edit it, you'll need to remove it from Spam first.

#### Mark / Remove Mail From Favorites:
<img width="300" alt="image" src="https://github.com/user-attachments/assets/ada1c802-f139-436e-922d-6bea6aed678d" />

Marks an email as a favorite for quick access, or removes it from the favorites list.


#### Mark / Remove Mail As Spam:

<img width="300" alt="image" src="https://github.com/user-attachments/assets/e5ea489a-eb95-42c6-ac09-6e510086d72b" />


Flags an email as spam, moving it to the "Spam" folder, it can also be unmarked. These actions remove/ adds all the URLs to black list.
> ***Note:*** All future mails that will contain blacklisted URLs will go to spam automatically.

#### Delete Mail:
<img width="300" alt="image" src="https://github.com/user-attachments/assets/0663ab9b-67d1-4065-8a65-56262a947616" />

removes an email from the user's mailbox

#### Mark Mail As Read / Unread:
<img width="300" alt="image" src="https://github.com/user-attachments/assets/8cc4ff7b-e460-411d-9d44-f2266d9a5393" />

For user's convenience.

#### Add A New Label:
![image](https://github.com/user-attachments/assets/8a90eb65-d807-4133-95e4-e6092519e6fe)

Add a new label for future mail assignments.

#### Edit / Delete A Label:
![image](https://github.com/user-attachments/assets/2f1b0a95-622e-4b4f-ae5e-376b210e8eb5) 
<img width="200" alt="image" src="https://github.com/user-attachments/assets/322632a0-1f09-4db7-868e-5777b26d174e" />

By clicking the 3-dots next to the label name, you can:
* Modify the name of an existing label to better suit your organizational preferences.
* Permanently remove a label from your account. Emails previously labeled will no longer have that label.

#### Assign Label / Remove Assignment To Mail:
![image](https://github.com/user-attachments/assets/43cd6cad-a3b6-489f-aaf5-787b85de8ba3) 
![image](https://github.com/user-attachments/assets/77537e96-ba04-49dd-98af-ce41a4e16544)

By clicking the 3-dots located at the top-right corner of the mail window, you can:
* Add a specific label to an email to categorize or organize it for easier retrieval.
* Detach a label from an email, removing its association with that category.

#### Search For A Mail:
![image](https://github.com/user-attachments/assets/0be645a0-c2bf-4963-8087-305ac04f70be)

Allows searching for emails based on content and subject.
You can also use advanced-search by clicking the filtering button.




### More Features

#### Left Menu:
![image](https://github.com/user-attachments/assets/2a8ee472-f5fa-4900-a68f-f9a63643a0e4)

Includes all the folders and labels so that the user will be able to see all the relevant mails in there.

#### Dark Mode Button:
![image](https://github.com/user-attachments/assets/bb807361-dd37-41b0-a5b9-0fc6287f0b15)

Located at the top-right corner of all screens, this toggles the program between light & dark modes.

#### User Window:
<img width="250" alt="image" src="https://github.com/user-attachments/assets/1d0920e0-5c33-438a-90cd-b5a47bf600d7" />

In this window the user can see all his relevant information such as name, email address, and avatar.
This window also contains a *log out button*.

#### Log Out Button:
![image](https://github.com/user-attachments/assets/77f6ad5c-6041-465a-a178-2fef80a11feb)

Located in the user window.

#### Drafts handling:
![image](https://github.com/user-attachments/assets/3e84dae2-d654-4f84-ad06-bea55d58d998)

When a user starts composing an email and leaves the window, the email is saved as a draft.
Later, the user can continue writing and finish the email, or alternatively delete the draft.

_________________________
##  User Operations Via Android App

### Registration and Login

#### Create A New MeMail User:
<img width="232" height="475" alt="image" src="https://github.com/user-attachments/assets/13c21036-d6dc-4cab-b0cb-26ac1e766aa4" />


Registers a new user by providing a unique username and password, creating an account in the system.

#### Login To MeMail:
<img width="236" height="471" alt="image" src="https://github.com/user-attachments/assets/0bf503b6-bb7e-4ecf-8128-549e47ff2564" />

Authenticates an existing user by verifying their credentials and returning a valid access token.



### Managing emails

#### Send A New Mail:
Sends a new email by specifying the recipient, subject, and content. The mail is saved in the "Sent" folder.


1. After login, find the "Compose" button on the corrner in the rigt of the screen, press it.
<img width="128" height="190" alt="image" src="https://github.com/user-attachments/assets/43dc9ea7-1a2c-4f07-9976-47268d5819e0" />
  
2. A new mail window will be opened - fill the relevant fields and write there the mail content. Then press the "Send" button.
<img width="236" height="473" alt="image" src="https://github.com/user-attachments/assets/a14007f3-c518-4e4c-a85e-3d906205a6df" />



#### Mark / Remove Mail From Favorites:
look for the "favorite" section in the left pane:
<img width="232" height="100" alt="image" src="https://github.com/user-attachments/assets/b03dcc7c-f683-42ad-b7c4-d540aa6c17f0" />

you can marks an email as a favorite for quick access, or removes it from the favorites list.


#### Mark / Remove Mail As Spam:
<img width="236" height="125" alt="image" src="https://github.com/user-attachments/assets/b522e7e0-36a6-4c93-9500-ce6da41a1522" />

Flags an email as spam, moving it to the "Spam" folder, it can also be unmarked. These actions remove/ adds all the URLs to black list.
> ***Note:*** All future mails that will contain blacklisted URLs will go to spam automatically.



#### Add A New Label:
in the left pane look for this button:
<img width="129" height="131" alt="image" src="https://github.com/user-attachments/assets/95653922-e3cb-4a45-88a3-2acad6987132" />

Add a new label for future mail assignments.

#TODO:
#### Assign Label / Remove Assignment To Mail:
![image](https://github.com/user-attachments/assets/43cd6cad-a3b6-489f-aaf5-787b85de8ba3) 
![image](https://github.com/user-attachments/assets/77537e96-ba04-49dd-98af-ce41a4e16544)

By clicking the 3-dots located at the top-right corner of the mail window, you can:
* Add a specific label to an email to categorize or organize it for easier retrieval.
* Detach a label from an email, removing its association with that category.

#### Search For A Mail:
<img width="247" height="122" alt="image" src="https://github.com/user-attachments/assets/f19764ad-7061-4580-94a6-51ee73c3d67c" />

Allows searching for emails based on content and subject.
You can also use advanced-search by clicking the filtering button.




### More Features

#### Left Menu:
<img width="116" height="182" alt="image" src="https://github.com/user-attachments/assets/51a97452-d899-4aba-851e-cabf65aa2b70" />

Includes all the folders and labels so that the user will be able to see all the relevant mails in there.

#### logout buttum:
<img width="157" height="134" alt="image" src="https://github.com/user-attachments/assets/0fe3e8c9-0347-4400-8dca-7a6e92153588" />

In this window the user can see all his relevant information such as name, email address, and avatar.
This window also contains a *log out button*.

#### Log Out Button:
![image](https://github.com/user-attachments/assets/77f6ad5c-6041-465a-a178-2fef80a11feb)

Located in the right corner window.

#### Drafts handling:
<img width="107" height="206" alt="image" src="https://github.com/user-attachments/assets/806bf3c6-8eed-4ed0-8e0d-1fd5fbcde349" />

When a user starts composing an email and leaves the window, the email is saved as a draft.
Later, the user can continue writing and finish the email, or alternatively delete the draft.

