let generatedOTP = "";

// Generate OTP on login
function generateOTP() {
    generatedOTP = Math.floor(1000 + Math.random() * 9000).toString();

    alert("Demo OTP Generated: " + generatedOTP);

    sessionStorage.setItem("otp", generatedOTP);
    window.location.href = "otp.html";
}

// Verify OTP
function verifyOTP() {
    const userOTP = document.getElementById("otp").value;
    const realOTP = sessionStorage.getItem("otp");

    if (userOTP === realOTP) {
        window.location.href = "success.html";
    } else {
        alert("Invalid OTP. Please try again.");
    }
}