const API_BASE_URL = "http://localhost:8080/api";

// GET CITIZEN COMPLAINTS
async function getCitizenComplaints(citizenId) {
  const url = `${API_BASE_URL}/complaints/citizen/${citizenId}`;

  const response = await fetch(url);

  const result = await response.text();

  console.log("API STATUS:", response.status);
  console.log("API RESPONSE:", result);

  if (!response.ok) {
    throw new Error(result || "Unable to fetch complaints");
  }

  return JSON.parse(result);
}

// SUBMIT COMPLAINT
async function submitComplaint(complaintData) {
  try {
    const response = await fetch(`${API_BASE_URL}/complaints/submit`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(complaintData),
    });

    const result = await response.json();

    if (!response.ok) {
      throw new Error(
        typeof result === "string" ? result : "Complaint submission failed",
      );
    }

    return result;
  } catch (error) {
    console.error("Error:", error);
    throw error;
  }
}

// UPLOAD COMPLAINT PHOTOS

async function uploadComplaintPhotos(complaintId, files) {
  const formData = new FormData();

  for (const file of files) {
    formData.append("files", file);
  }

  const response = await fetch(
    `${API_BASE_URL}/complaint-images/upload/${complaintId}`,
    {
      method: "POST",
      body: formData,
    },
  );

  const result = await response.json();

  if (!response.ok) {
    throw new Error(
      typeof result === "string" ? result : "Photo upload failed",
    );
  }

  return result;
}

// GET COMPLAINT PHOTOS

async function getComplaintImages(complaintId) {
  const response = await fetch(
    `${API_BASE_URL}/complaint-images/${complaintId}`,
  );

  if (!response.ok) {
    throw new Error("Unable to load complaint photos");
  }

  return await response.json();
}
// REGISTER USER
async function registerUser(userData) {
  const response = await fetch(`${API_BASE_URL}/users/register`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(userData),
  });

  const result = await response.text();

  if (!response.ok) {
    throw new Error(result || "Registration failed");
  }

  return result;
}

// LOGIN USER

async function loginUser(userData) {
  const response = await fetch(`${API_BASE_URL}/users/login`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(userData),
  });

  const result = await response.text();

  if (!response.ok) {
    throw new Error(result || "Login failed");
  }

  return JSON.parse(result);
}
