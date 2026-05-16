import { useState } from "react";

export default function App() {
  const names = ["Alice", "Bob", "Charlie", "David", "Eva", "John", "Deepak"];
  const [inputText, setInputText] = useState("");

  // Filter names dynamically based on user input
  const matchedNames = names.filter((name) =>
    inputText.toLowerCase().includes(name.toLowerCase())
  );

  return (
    <div className="p-6 max-w-xl mx-auto">
      <h1 className="text-2xl font-bold mb-4">Name Finder</h1>

      <textarea
        className="w-full p-3 border rounded-lg shadow-sm focus:outline-none focus:ring-2 focus:ring-blue-500"
        rows="4"
        placeholder="Type some text here..."
        value={inputText}
        onChange={(e) => setInputText(e.target.value)}
      />

      <h2 className="text-xl font-semibold mt-4">Matched Names:</h2>
      <ul className="list-disc pl-6 mt-2">
        {matchedNames.length > 0 ? (
          matchedNames.map((name, index) => (
            <li key={index} className="text-green-700 font-medium">
              {name}
            </li>
          ))
        ) : (
          <p className="text-gray-500">No names matched yet...</p>
        )}
      </ul>
    </div>
  );
}
