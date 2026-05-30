//documentation https://engineeringdigest.medium.com/multithreading-in-java-39f34724bbf6 -----------------------------------------------------
What is Multithreading?

Imagine you are doing multiple things at the same time:

Listening to music 🎧
Typing a message 💬
Downloading a file 📥

Your brain handles all of these simultaneously.

👉 Similarly, multithreading means a program can do multiple tasks at the same time using threads.

🔹 What is a Thread?

A thread is just a small unit of a program that can run independently.

👉 Think of it like:

A program = a big task
Thread = a small part of that task
🔧 Why use Multithreading?

Without multithreading:

Tasks run one after another → slow ⏳

With multithreading:

Tasks run at the same time → fast ⚡

Example:

Downloading a file + watching video = possible because of threads
💡 Real-Life Example

Think of a restaurant 🍽️:

One chef doing everything → slow
Multiple chefs working together → fast

👉 Each chef = a thread

//----------------------------------------------
How to create threads in java?
1.by extending Thread class and overriding run method
2.by implementing Runnable interface and overriding run method

//---------------------------------------
thread lifecycle
1.new  (Hel thread = new Hel())
2.runnable  (thread.start())
3.runinng
4.blocked/waiting
5.terminated
