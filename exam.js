
// Java Backend URL
const API_URL = "http://localhost:8080";

// Examination Submission
document.addEventListener("DOMContentLoaded", function () {

    const examForm = document.getElementById("examForm");

    if (!examForm) {
        console.error("Exam form not found!");
        return;
    }

    examForm.addEventListener("submit", async function (event) {

        event.preventDefault();

        const username = localStorage.getItem("studentUsername");

        if (!username) {
            alert("Please login first!");
            window.location.href = "index.html";
            return;
        }

        // Get student answers
        const answers = {};

        for (let i = 1; i <= 5; i++) {

            const selectedAnswer = document.querySelector(
                `input[name="q${i}"]:checked`
            );

            if (!selectedAnswer) {
                alert("Please answer all questions.");
                return;
            }

            answers["q" + i] = selectedAnswer.value;
        }

        const message = document.getElementById("examMessage");

        const submitButton = examForm.querySelector(
            'button[type="submit"]'
        );

        message.textContent = "Submitting examination...";
        submitButton.disabled = true;

        try {

            // Send answers to Java Backend
            const formData = {
                username: username,
                ...answers
            };

            const response = await fetch(
                API_URL + "/api/student/exam/submit",
                {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/x-www-form-urlencoded"
                    },
                    body: new URLSearchParams(formData).toString()
                }
            );

            const result = await response.text();

            if (!response.ok ||
                !result.includes("Exam Submitted Successfully")) {

                throw new Error(result || "Submission failed.");
            }

            // Save result for result page
            localStorage.setItem("examResult", result);

            // Open Result Page
            window.location.href = "result.html";

        } catch (error) {

            message.textContent =
                error.message || "Backend connection failed.";

            console.error("Exam Error:", error);

            submitButton.disabled = false;
        }

    });

});
