#include <iostream>
#include <string>
#include <cctype>
#include <windows.h>

int countVowels(const std::string& sentence) {
    int vowelCount = 0;
    for (char ch : sentence) {
        ch = std::tolower(ch);
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            vowelCount++;
        }
    }
    return vowelCount;
}

int countWords(const std::string& sentence) {
    int wordCount = 0;
    bool isInWord = false;
    for (char ch : sentence) {
        if (std::isspace(ch)) {
            isInWord = false;
        } else if (!isInWord) {
            isInWord = true;
            wordCount++;
        }
    }
    return wordCount;
}

int main(int argc, char* argv[]) {
    if (argc > 1 && std::string(argv[1]) == "child") {
        std::string sentence(argv[2]);
        int wordCount = countWords(sentence);
        std::cout << "Child process: Number of words = " << wordCount << std::endl;
        return 0;
    }

    std::string sentence;
    std::cout << "Enter a sentence: ";
    std::getline(std::cin, sentence);

    if (sentence.empty()) {
        std::cerr << "Error: Empty sentence entered." << std::endl;
        return 1;
    }

    std::cout << "Input sentence: " << sentence << std::endl;

    int vowelCount = countVowels(sentence);
    std::cout << "Parent process: Number of vowels = " << vowelCount << std::endl;

    STARTUPINFO startupInfo = { sizeof(startupInfo) };
    PROCESS_INFORMATION processInfo;

    std::string command = "\"" + std::string(argv[0]) + "\" child \"" + sentence + "\"";

    BOOL success = CreateProcess(NULL, const_cast<char*>(command.c_str()), NULL, NULL, FALSE, 0, NULL, NULL, &startupInfo, &processInfo);

    if (!success) {
        std::cerr << "CreateProcess failed: " << GetLastError() << std::endl;
        return 1;
    }

    WaitForSingleObject(processInfo.hProcess, INFINITE);

    CloseHandle(processInfo.hProcess);
    CloseHandle(processInfo.hThread);

    std::cout << "Parent process: Child has completed." << std::endl;

    return 0;
}
