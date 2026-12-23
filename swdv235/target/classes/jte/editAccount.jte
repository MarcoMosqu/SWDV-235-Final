
@import edu.cwi.data.User

@param User user

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>QuickOrder - Edit Account</title>

    <!-- Bootstrap 5.3 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
        rel="stylesheet">

    <style>
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #eff6ff, #dbeafe);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 30px 15px;
        }

        .edit-container {
            background-color: white;
            width: 100%;
            max-width: 480px;
            padding: 35px;
            border-radius: 15px;
            box-shadow: 0 8px 25px rgba(0, 0, 0, 0.1);
        }

        .logo {
            font-size: 30px;
            font-weight: bold;
            color: #2563eb;
        }

        .welcome {
            color: #1e293b;
            font-size: 24px;
            margin-top: 15px;
        }

        .description {
            color: #64748b;
            font-size: 14px;
            margin-bottom: 25px;
        }

        .form-label {
            color: #334155;
            font-weight: 600;
            font-size: 14px;
        }

        .form-control {
            padding: 11px;
            border-radius: 7px;
        }

        .form-control:focus {
            border-color: #2563eb;
            box-shadow: 0 0 0 0.2rem rgba(37, 99, 235, 0.15);
        }

        .btn-update {
            background-color: #2563eb;
            color: white;
            padding: 12px;
            font-weight: bold;
            border: none;
            border-radius: 7px;
        }

        .btn-update:hover {
            background-color: #1d4ed8;
            color: white;
        }

        .btn-update:disabled {
            background-color: #64748b;
            cursor: not-allowed;
        }

        .cancel-link {
            color: #64748b;
            text-decoration: none;
            font-weight: bold;
        }

        .cancel-link:hover {
            color: #2563eb;
        }

        .footer {
            font-size: 12px;
            color: #94a3b8;
            margin-top: 25px;
        }
    </style>
</head>

<body>

    <div class="edit-container">

        <!-- Logo -->
        <div class="text-center">

            <div class="logo">QuickOrder 🛒</div>

            <h1 class="welcome">Edit Your Account</h1>

            <p class="description">
                Keep your account information up to date.
            </p>

        </div>

        <!-- Edit Account Form -->
        <form id="editAccountForm">

            <!-- Error / Success Message -->
            <div id="message" class="alert d-none" role="alert"></div>

            <!-- First and Last Name -->
            <div class="row">

                <div class="col-md-6 mb-3">

                    <label for="firstName" class="form-label">
                        First Name
                    </label>

                    <input
                        type="text"
                        class="form-control"
                        id="firstName"
                        name="firstName"
                        value="${user.getFirstName()}"
                        required
                    >

                </div>

                <div class="col-md-6 mb-3">

                    <label for="lastName" class="form-label">
                        Last Name
                    </label>

                    <input
                        type="text"
                        class="form-control"
                        id="lastName"
                        name="lastName"
                        value="${user.getLastName()}"
                        required
                    >

                </div>

            </div>

            <!-- Username -->
            <div class="mb-3">

                <label for="username" class="form-label">
                    Username
                </label>

                <input
                    type="text"
                    class="form-control"
                    id="username"
                    name="username"
                    value="${user.getUsername()}"
                    required
                >

            </div>

            <!-- Email -->
            <div class="mb-4">

                <label for="email" class="form-label">
                    Email Address
                </label>

                <input
                    type="email"
                    class="form-control"
                    id="email"
                    name="email"
                    value="${user.getEmail()}"
                    required
                >

            </div>

            <!-- Update Button -->
            <button type="submit" id="updateButton"
                class="btn btn-update w-100">

                Save Changes

            </button>

        </form>

        <!-- Cancel Link -->
        <div class="text-center mt-4">

            <a href="/account" class="cancel-link">
                Cancel and Go Back
            </a>

        </div>

        <!-- Footer -->
        <div class="footer text-center">
            © 2026 QuickOrder. All rights reserved.
        </div>

    </div>

    <!-- Edit Account JavaScript -->
    <script>

        const editAccountForm = document.getElementById("editAccountForm");
        const message = document.getElementById("message");
        const updateButton = document.getElementById("updateButton");

        editAccountForm.addEventListener("submit", async function(event) {

            // Prevent traditional form submission
            event.preventDefault();

            // Create User object
            const user = {

                firstName: document.getElementById("firstName").value.trim(),
                lastName: document.getElementById("lastName").value.trim(),
                username: document.getElementById("username").value.trim(),
                email: document.getElementById("email").value.trim()

            };

            try {

                // Disable button while processing
                updateButton.disabled = true;
                updateButton.textContent = "Updating Account...";

                message.className = "alert d-none";

                // Send JSON to Javalin
                const response = await fetch("/account/edit", {

                    method: "PUT",

                    headers: {
                        "Content-Type": "application/json"
                    },

                    body: JSON.stringify(user)

                });

                if (response.ok) {

                    message.className = "alert alert-success";
                    message.textContent = "Account updated successfully! Redirecting...";

                    setTimeout(function() {
                        window.location.href = "/account";
                    }, 1500);

                } else {

                    const error = await response.text();

                    message.className = "alert alert-danger";
                    message.textContent = error || "Account update failed.";

                    updateButton.disabled = false;
                    updateButton.textContent = "Save Changes";

                }

            } catch (error) {

                console.error("Account update error:", error);

                message.className = "alert alert-danger";
                message.textContent = "Something went wrong. Please try again.";

                updateButton.disabled = false;
                updateButton.textContent = "Save Changes";

            }

        });

    </script>

</body>
</html>
