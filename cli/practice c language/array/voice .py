

import speech_recognition as sr
import pyttsx3

# Initialize the recognizer
recognizer = sr.Recognizer()
microphone = sr.Microphone()

# Initialize the text-to-speech engine
engine = pyttsx3.init()

def listen_and_respond():
    with microphone as source:
        print("Listening...")
        recognizer.adjust_for_ambient_noise(source)
        audio = recognizer.listen(source)

    try:
        recognized_text = recognizer.recognize_google(audio)
        print("You said: " + recognized_text)
        respond_to_command(recognized_text)
    except sr.UnknownValueError:
        print("Sorry, I couldn't understand your audio.")
    except sr.RequestError as e:
        print("Sorry, I encountered an error while processing your request: {0}".format(e))

def respond_to_command(command):
    if "hello" in command.lower():
        speak("Hello! How can I assist you today?")
    elif "bye" in command.lower():
        speak("Goodbye!")
        exit()
    else:
        speak("I didn't understand your request. Can you please repeat it?")

def speak(text):
    engine.say(text)
    engine.runAndWait()

while True:
    listen_and_respond()
