const express = require('express');
const cors = require('cors');
const bodyParser = require('body-parser');
const dotenv = require('dotenv');

dotenv.config();
const app = express();
const PORT = process.env.PORT || 5000;
app.use(cors({
  origin: 'http://localhost:5173' // allow requests from Vite
}));
app.get('/', (req,res) => {
    res.send('Hello World!');
});
app.get('/api/jokes',(req,res) => {
    const jokes = [
        { id: 1, joke: 'Why did the chicken cross the road? To get to the other side!' },
        { id: 2, joke: 'Why don\'t scientists trust atoms? Because they make up everything!' },
        { id: 3, joke: 'Why did the scarecrow win an award? Because he was outstanding in his field!' },
        { id: 4, joke: 'Why did the bicycle fall over? Because it was two-tired!' },
        { id: 5, joke: 'What do you call fake spaghetti? An impasta!' }
    ]
    res.json(jokes);

})
app.use(cors());
// console.log("Hiii")
app.listen(PORT, () => {
    console.log(`Server is running on port ${PORT}`);
});
app.use(bodyParser.json());
