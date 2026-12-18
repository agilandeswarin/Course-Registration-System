
function showCourses() {

    fetch("http://localhost:8080/courses")
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to fetch courses");
            }
            return response.json();
        })
        .then((data) => {

            const courseTableBody =
                document.getElementById("courseTableBody");

            courseTableBody.innerHTML = "";

            if (data.length === 0) {
                courseTableBody.innerHTML =
                    "<tr><td colspan='4'>No courses available</td></tr>";
                updateTableCount("courseCount", 0, "course");
                return;
            }

            window.allCourses = data;
            renderCourseRows(data);
            updateTableCount("courseCount", data.length, "course");

            const search = document.getElementById("courseSearch");
            if (search) {
                search.addEventListener("input", event => {
                    const term = event.target.value.toLowerCase().trim();
                    const filtered = window.allCourses.filter(course =>
                        Object.values(course).some(value =>
                            String(value ?? "").toLowerCase().includes(term)
                        )
                    );
                    renderCourseRows(filtered);
                    updateTableCount("courseCount", filtered.length, "course");
                });
            }
        })
        .catch(error => {
            console.error("Error:", error);
            alert("Unable to load courses. Check backend connection.");
        });
}


function showEnrolledCourses() {

    fetch("http://localhost:8080/courses/enrolled")
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to fetch enrolled courses");
            }
            return response.json();
        })
        .then((data) => {

            const enrolledTableBody =
                document.getElementById("enrolledTableBody");

            enrolledTableBody.innerHTML = "";

            if (data.length === 0) {
                enrolledTableBody.innerHTML =
                    "<tr><td colspan='3'>No students enrolled yet</td></tr>";
                updateTableCount("studentCount", 0, "student");
                return;
            }

            window.allEnrolledCourses = data;
            renderEnrolledRows(data);
            updateTableCount("studentCount", data.length, "student");

            const search = document.getElementById("studentSearch");
            if (search) {
                search.addEventListener("input", event => {
                    const term = event.target.value.toLowerCase().trim();
                    const filtered = window.allEnrolledCourses.filter(student =>
                        Object.values(student).some(value =>
                            String(value ?? "").toLowerCase().includes(term)
                        )
                    );
                    renderEnrolledRows(filtered);
                    updateTableCount("studentCount", filtered.length, "student");
                });
            }
        })
        .catch(error => {
            console.error("Error:", error);
            alert("Unable to load enrolled students.");
        });
}

function escapeHtml(value) {
    return String(value ?? "")
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;");
}

function renderCourseRows(courses) {
    const courseTableBody = document.getElementById("courseTableBody");
    if (!courseTableBody) return;

    if (courses.length === 0) {
        courseTableBody.innerHTML = "<tr class='empty-row'><td colspan='4'>No matching courses found</td></tr>";
        return;
    }

    courseTableBody.innerHTML = courses.map(course => `
        <tr>
            <td><span class="status-badge">#${escapeHtml(course.courseId)}</span></td>
            <td><strong>${escapeHtml(course.courseName)}</strong></td>
            <td>${escapeHtml(course.trainer)}</td>
            <td>${escapeHtml(course.durationInWeeks ?? course.DurationInWeeks)} weeks</td>
        </tr>
    `).join("");
}

function renderEnrolledRows(students) {
    const enrolledTableBody = document.getElementById("enrolledTableBody");
    if (!enrolledTableBody) return;

    if (students.length === 0) {
        enrolledTableBody.innerHTML = "<tr class='empty-row'><td colspan='3'>No matching students found</td></tr>";
        return;
    }

    enrolledTableBody.innerHTML = students.map(student => `
        <tr>
            <td><strong>${escapeHtml(student.name)}</strong></td>
            <td>${escapeHtml(student.emailId)}</td>
            <td><span class="course-badge">${escapeHtml(student.courseName)}</span></td>
        </tr>
    `).join("");
}

function updateTableCount(elementId, count, label) {
    const element = document.getElementById(elementId);
    if (!element) return;
    element.textContent = `${count} ${label}${count === 1 ? "" : "s"}`;
}
