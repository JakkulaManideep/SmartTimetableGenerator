/**
 * Smart Timetable Generator - Client-side JavaScript
 * Handles form validation, UI interactions, and confirmations.
 */

// ---- Form Validation ----
function validateLoginForm() {
    const u = document.getElementById('username');
    const p = document.getElementById('password');
    if (!u.value.trim()) { alert('Please enter username.'); u.focus(); return false; }
    if (!p.value.trim()) { alert('Please enter password.'); p.focus(); return false; }
    return true;
}

function validateSubjectForm() {
    const n = document.getElementById('subjectName');
    const h = document.getElementById('weeklyHours');
    if (!n.value.trim()) { alert('Please enter subject name.'); n.focus(); return false; }
    if (!h.value.trim() || isNaN(h.value) || h.value < 1 || h.value > 30) {
        alert('Weekly hours must be between 1 and 30.'); h.focus(); return false;
    }
    return true;
}

function validateFacultyForm() {
    const n = document.getElementById('facultyName');
    const s = document.getElementById('subjectId');
    if (!n.value.trim()) { alert('Please enter faculty name.'); n.focus(); return false; }
    if (!s.value) { alert('Please select a subject.'); s.focus(); return false; }
    return true;
}

function validateRoomForm() {
    const n = document.getElementById('roomName');
    const t = document.getElementById('roomType');
    if (!n.value.trim()) { alert('Please enter room name.'); n.focus(); return false; }
    if (!t.value) { alert('Please select room type.'); t.focus(); return false; }
    return true;
}

function validateSlotForm() {
    const s = document.getElementById('startTime');
    const e = document.getElementById('endTime');
    if (!s.value.trim()) { alert('Please enter start time.'); s.focus(); return false; }
    if (!e.value.trim()) { alert('Please enter end time.'); e.focus(); return false; }
    return true;
}

// ---- Confirm Actions ----
function confirmDelete(name) {
    return true; // confirm('Are you sure you want to delete "' + name + '"? This action cannot be undone.');
}

function confirmGenerate() {
    return confirm('This will replace the existing timetable. Are you sure you want to generate a new timetable?');
}

// ---- Edit Form Population ----
function cancelEdit() {
    // Reset form to add mode by redirecting without action param
    const path = window.location.pathname;
    window.location.href = path;
}

// ---- Auto-dismiss alerts ----
document.addEventListener('DOMContentLoaded', function() {
    const alerts = document.querySelectorAll('.alert');
    alerts.forEach(function(alert) {
        setTimeout(function() {
            alert.style.opacity = '0';
            alert.style.transform = 'translateY(-10px)';
            setTimeout(function() { alert.remove(); }, 300);
        }, 5000);
    });
});

// ---- Mobile sidebar toggle ----
function toggleSidebar() {
    const sidebar = document.querySelector('.sidebar');
    sidebar.classList.toggle('open');
}

// ---- Search timetable (client-side filter) ----
function searchTimetable() {
    const query = document.getElementById('searchInput').value.toLowerCase();
    const cells = document.querySelectorAll('.timetable-grid td:not(.slot-cell)');
    cells.forEach(function(cell) {
        if (cell.classList.contains('empty-cell')) return;
        const text = cell.textContent.toLowerCase();
        if (query && !text.includes(query)) {
            cell.style.opacity = '0.2';
        } else {
            cell.style.opacity = '1';
        }
    });
}
