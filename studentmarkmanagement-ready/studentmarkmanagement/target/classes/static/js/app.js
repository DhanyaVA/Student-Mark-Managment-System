
const API = "/api/v1/marks";

const form = document.getElementById("markForm");
const tableBody = document.getElementById("marksTable");
const studentId = document.getElementById("studentId");

// Load all student records
async function loadMarks() {
    try {
        const response = await fetch(API);
        if (!response.ok) throw new Error("Failed to load");

        const marks = await response.json();
        displayRecords(marks);
    } catch (error) {
        alert("Unable to load student marks.");
    }
}

// Display records in table
function displayRecords(marks) {
    tableBody.innerHTML = "";

    marks.forEach(mark => {
        const row = document.createElement("tr");

        [mark.studentId, mark.studentName, mark.subject,
         mark.marks, mark.examDate].forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value;
            row.appendChild(cell);
        });

        const actions = document.createElement("td");

        const editButton = document.createElement("button");
        editButton.textContent = "Edit";
        editButton.className = "btn btn-warning btn-sm me-2";
        editButton.onclick = () => editMark(mark);

        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Delete";
        deleteButton.className = "btn btn-danger btn-sm";
        deleteButton.onclick = () => deleteMark(mark.studentId);

        actions.append(editButton, deleteButton);
        row.appendChild(actions);
        tableBody.appendChild(row);
    });
}

// Add or update student record
form.addEventListener("submit", async function(event) {
    event.preventDefault();

    const data = {
        studentName: document.getElementById("studentName").value.trim(),
        subject: document.getElementById("subject").value.trim(),
        marks: Number(document.getElementById("marks").value),
        examDate: document.getElementById("examDate").value
    };

    if (!data.studentName || !data.subject || !data.examDate ||
        data.marks < 0 || data.marks > 100) {
        alert("Enter valid details. Marks must be between 0 and 100.");
        return;
    }

    const id = studentId.value;
    const url = id ? `${API}/${id}` : API;
    const method = id ? "PUT" : "POST";

    try {
        const response = await fetch(url, {
            method: method,
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(data)
        });

        if (!response.ok) {
            alert("Error saving record. Check the entered details.");
            return;
        }

        alert(id ? "Record updated successfully!" : "Record added successfully!");
        form.reset();
        studentId.value = "";
        loadMarks();
    } catch (error) {
        alert("Server connection failed.");
    }
});

// Edit record
function editMark(mark) {
    studentId.value = mark.studentId;
    document.getElementById("studentName").value = mark.studentName;
    document.getElementById("subject").value = mark.subject;
    document.getElementById("marks").value = mark.marks;
    document.getElementById("examDate").value = mark.examDate;

    window.scrollTo(0, 0);
}

// Delete record
async function deleteMark(id) {
    if (!confirm("Are you sure you want to delete this record?")) return;

    try {
        const response = await fetch(`${API}/${id}`, {
            method: "DELETE"
        });

        if (response.ok) {
            alert("Record deleted successfully!");
            loadMarks();
        } else {
            alert("Unable to delete record.");
        }
    } catch (error) {
        alert("Server connection failed.");
    }
}

// Threshold report
async function thresholdReport() {
    const value = document.getElementById("minMarks").value;

    if (value === "") return alert("Enter minimum marks.");

    const response = await fetch(
        `${API}/reports/threshold?minMarks=${value}`
    );

    displayRecords(await response.json());
}

// Subject report
async function subjectReport() {
    const value = document.getElementById("reportSubject").value.trim();

    if (!value) return alert("Enter subject.");

    const response = await fetch(
        `${API}/reports/subject?subject=${encodeURIComponent(value)}`
    );

    displayRecords(await response.json());
}

// Top scorers report
async function topReport() {
    const value = document.getElementById("topLimit").value;

    if (!value || Number(value) < 1) {
        return alert("Enter a valid limit.");
    }

    const response = await fetch(`${API}/reports/top?limit=${value}`);
    displayRecords(await response.json());
}

// Show all records
document.getElementById("showAll").addEventListener("click", loadMarks);

loadMarks();
