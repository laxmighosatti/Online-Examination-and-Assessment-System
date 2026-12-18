
// Java Backend URL
const API_URL = "http://localhost:8080";

// Load Student Examination Result
async function loadResult() {

    const message =
        document.getElementById("resultMessage");

    try {

        message.textContent = "Loading your result...";

        // Connect to Java Backend
        const response = await fetch(
            API_URL + "/api/student/result",
            {
                method: "GET",
                headers: {
                    "Content-Type": "application/json"
                }
            }
        );

        if (!response.ok) {
            throw new Error("Result not found");
        }

        // Get JSON data from backend
        const result = await response.json();

        // Display Student Details
        document.getElementById("studentName").textContent =
            result.studentName || "Student";

        document.getElementById("subject").textContent =
            result.subject || "Online Examination";

        document.getElementById("totalQuestions").textContent =
            result.totalQuestions ?? 0;

        document.getElementById("correctAnswers").textContent =
            result.correctAnswers ?? 0;

        document.getElementById("totalMarks").textContent =
            result.totalMarks ?? 0;

        document.getElementById("percentage").textContent =
            (result.percentage ?? 0) + "%";

        document.getElementById("grade").textContent =
            result.grade || "-";

        // Display Pass or Fail
        const statusElement =
            document.getElementById("status");

        const status = result.status || "Pending";

        statusElement.textContent = status;

        statusElement.className =
            status.toLowerCase() === "pass"
                ? "pass"
                : "fail";

        message.textContent =
            "Examination Result Loaded Successfully!";

    }

    catch (error) {

        message.textContent =
            "Unable to load result. Please check your backend server.";

        console.error("Result Error:", error);

    }

}


// Go to Home Page
function goHome() {

    window.location.href = "index.html";

}


// Print Examination Result
function printResult() {

    window.print();

}


// Load Result When Page Opens
document.addEventListener("DOMContentLoaded", function() {

    loadResult();

});
