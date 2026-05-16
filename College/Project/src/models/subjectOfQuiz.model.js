import mongoose from "mongoose";
import Quiz from "./quiz.model";

const subjectOfQuizSchema = new mongoose.Schema({
    subject: {
        type: String,
        required: true,
        trim: true,
        unique: true
    },
    quizzes: {
        type: [Quiz.schema],
        required: true,
        validate: function(quizzes) {
                return quizzes.length > 0 && quizzes.every(quiz => quiz.subject === this.subject);
            },
            message: "All quizzes must belong to the subject specified."
    }
},{
    timestamps: true
}
);
const SubjectOfQuiz = mongoose.model("SubjectOfQuiz", subjectOfQuizSchema);
export default SubjectOfQuiz;