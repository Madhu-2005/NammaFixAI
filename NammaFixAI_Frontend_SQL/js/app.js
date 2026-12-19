const STORAGE_KEY = "nammafix_demo_complaints";
const readComplaints = () => {
  try {
    return JSON.parse(localStorage.getItem(STORAGE_KEY) || "[]");
  } catch {
    return [];
  }
};
const saveComplaints = (items) =>
  localStorage.setItem(STORAGE_KEY, JSON.stringify(items));

const menuToggle = document.getElementById("menuToggle");
const navMenu = document.getElementById("navMenu");
if (menuToggle && navMenu) {
  menuToggle.addEventListener("click", () => navMenu.classList.toggle("open"));
  navMenu
    .querySelectorAll("a")
    .forEach((a) =>
      a.addEventListener("click", () => navMenu.classList.remove("open")),
    );
}

const registerForm = document.getElementById("registerForm");
if (registerForm) {
  registerForm.addEventListener("submit", (event) => {
    event.preventDefault();
    const name = document.getElementById("regName").value.trim();
    const email = document.getElementById("regEmail").value.trim();
    const phone = document.getElementById("regPhone").value.trim();
    const password = document.getElementById("regPassword").value;
    if (password.length < 6) return;
    localStorage.setItem(
      "nammafix_demo_user",
      JSON.stringify({ name, email, phone }),
    );
    document.getElementById("registerMessage").textContent =
      "Demo account details saved in this browser. Backend registration will be connected later.";
    document.getElementById("registerMessage").className =
      "form-message success-message";
    registerForm.reset();
  });
}

const loginForm = document.getElementById("loginForm");
if (loginForm) {
  loginForm.addEventListener("submit", (event) => {
    event.preventDefault();
    const email = document.getElementById("loginEmail").value.trim();
    const user = JSON.parse(
      localStorage.getItem("nammafix_demo_user") || "null",
    );
    const message = document.getElementById("loginMessage");
    if (user && user.email === email) {
      message.textContent =
        "Frontend demo: account details found. Secure login will work after backend integration.";
      message.className = "form-message success-message";
    } else {
      message.textContent =
        "Demo account not found in this browser. Try the Register page first.";
      message.className = "form-message error-message";
    }
  });
}

const complaintForm = document.getElementById("complaintForm");

if (complaintForm) {
  complaintForm.addEventListener("submit", async (event) => {
    event.preventDefault();

    const message = document.getElementById("complaintMessage");
    const submitButton = complaintForm.querySelector('button[type="submit"]');

    const complaintData = {
      citizenId: Number(localStorage.getItem("userId") || 2),
      category: document.getElementById("category").value,
      title: document.getElementById("title").value.trim(),
      description: document.getElementById("description").value.trim(),
      address: document.getElementById("address").value.trim(),
      area: document.getElementById("area").value.trim(),
      priority: document.getElementById("priority").value,
    };

    const photos = document.getElementById("photos").files;

    try {
      submitButton.disabled = true;
      message.textContent = "Submitting complaint...";

      // FIRST: SAVE COMPLAINT
      const result = await submitComplaint(complaintData);

      // SECOND: UPLOAD PHOTOS
      if (photos.length > 0) {
        message.textContent = "Uploading photos...";

        await uploadComplaintPhotos(result.complaintId, photos);
      }

      message.textContent =
        "Complaint submitted successfully! Reference: " + result.referenceCode;

      message.className = "form-message success-message";

      complaintForm.reset();
    } catch (error) {
      message.textContent = "Submission failed: " + error.message;
      message.className = "form-message";
      console.error(error);
    } finally {
      submitButton.disabled = false;
    }
  });
}
