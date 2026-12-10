const prompt = require("prompt-sync")();

let students = Number(prompt("Enter number of students: "));

let quizzes = Number(prompt("Enter number of quiz: "));
let totalScores = 0;
let scores = []

for (let index = 0; index < students; index++){
    scores[index] = []
    let studentTotal = 0;
    console.log(`---- Student ${index + 1} ----`);

    for(let count = 0; count < quizzes; count++){
        let quizScores = Number(prompt(`enter scores for quiz ${count + 1}: `));
           while(quizScores < 0 || quizScores > 100){
              quizScores = Number(prompt(`Invalid number enter scores for quiz ${count + 1}: `)); 
            }       
        scores[index][count] = quizScores;

        studentTotal += quizScores
        totalScores += quizScores 
        scores[index][count] = totalScores
        console.log(scores)
        }
        let studentAverage = studentTotal / quizzes;
        console.log(`Student ${index + 1} Total: ${studentTotal}`);
        console.log(`Student ${index + 1} Average: ${studentAverage}`);

    }
