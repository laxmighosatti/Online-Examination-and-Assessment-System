const API_URL = "http://localhost:8080";

// Go to Examination
function goToLogin() {
    const username = localStorage.getItem("studentUsername");

    if (username) {
        window.location.href = "exam.html";
    } else {
        document.getElementById("login")
            .scrollIntoView({ behavior: "smooth" });
    }
}


// STUDENT LOGIN
document.getElementById("loginForm")
.addEventListener("submit", async function(event) {

    event.preventDefault();

    const username = document.getElementById("loginUsername").value;
    const password = document.getElementById("loginPassword").value;
    const message = document.getElementById("loginMessage");

    message.textContent = "Checking login...";

    try {
        const response = await fetch(API_URL + "/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/x-www-form-urlencoded"
            },
            body: new URLSearchParams({
                username: username,
                password: password
            }).toString()
        });

        const result = await response.text();

        message.textContent = result;

        if (result.includes("Login Successful")) {
            localStorage.setItem("studentUsername", username);
            message.style.color = "green";
            window.location.href = "profile.html";
        } else {
            message.style.color = "red";
        }

    } catch (error) {
        message.textContent = "Backend connection failed.";
        message.style.color = "red";
        console.error(error);
    }
});


// STUDENT REGISTRATION
document.getElementById("registrationForm")
.addEventListener("submit", async function(event) {

    event.preventDefault();

    const student = {
        name: document.getElementById("regName").value,
        username: document.getElementById("regUsername").value,
        email: document.getElementById("regEmail").value,
        phone: document.getElementById("regPhone").value,
        password: document.getElementById("regPassword").value
    };

    const message = document.getElementById("registerMessage");

    message.textContent = "Registering student...";

    try {
        const response = await fetch(API_URL + "/register", {
            method: "POST",
            headers: {
                "Content-Type": "application/x-www-form-urlencoded"
            },
            body: new URLSearchParams(student).toString()
        });

        const result = await response.text();

        message.textContent = result;

        if (result.includes("Registration Successful")) {
            message.style.color = "green";
            document.getElementById("registrationForm").reset();
        } else {
            message.style.color = "red";
        }

    } catch (error) {
        message.textContent = "Backend connection failed.";
        message.style.color = "red";
        console.error(error);
    }
});