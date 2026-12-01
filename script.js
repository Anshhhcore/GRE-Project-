let activeFilter = "all";
let sortKey = "id";
let sortAsc = true;

function updateSummaryCounts(data) {
    const total = data.length;
    const easy = data.filter(q => q.difficulty === "Easy").length;
    const medium = data.filter(q => q.difficulty === "Medium").length;
    const hard = data.filter(q => q.difficulty === "Hard").length;

    document.getElementById("totalCount").textContent = total;
    document.getElementById("easyCount").textContent = easy;
    document.getElementById("mediumCount").textContent = medium;
    document.getElementById("hardCount").textContent = hard;
}

function showStatus(message) {
    const statusEl = document.getElementById("statusMessage");
    if (!message) {
        statusEl.hidden = true;
        statusEl.textContent = "";
        return;
    }
    statusEl.hidden = false;
    statusEl.textContent = message;
}

function getSortedAndFilteredData(data) {
    const query = document.getElementById("searchInput").value.trim();

    const filtered = data.filter(q => {
        const matchesFilter = activeFilter === "all" || q.difficulty.toLowerCase() === activeFilter;
        const matchesQuery = query === "" || String(q.id).includes(query);
        return matchesFilter && matchesQuery;
    });

    const difficultyOrder = { Easy: 1, Medium: 2, Hard: 3 };

    return filtered.slice().sort((a, b) => {
        let valA = a[sortKey];
        let valB = b[sortKey];

        if (sortKey === "difficulty") {
            valA = difficultyOrder[valA] || 0;
            valB = difficultyOrder[valB] || 0;
        }

        if (valA < valB) return sortAsc ? -1 : 1;
        if (valA > valB) return sortAsc ? 1 : -1;
        return 0;
    });
}

function renderTable(rows) {
    const tbody = document.getElementById("tableBody");
    tbody.innerHTML = "";

    if (rows.length === 0) {
        const emptyRow = document.createElement("tr");
        const emptyCell = document.createElement("td");
        emptyCell.colSpan = 6;
        emptyCell.textContent = "No matching questions found.";
        emptyRow.appendChild(emptyCell);
        tbody.appendChild(emptyRow);
        return;
    }

    const fragment = document.createDocumentFragment();

    rows.forEach(q => {
        const tr = document.createElement("tr");

        const idCell = document.createElement("td");
        idCell.textContent = q.id;

        const accCell = document.createElement("td");
        accCell.textContent = `${q.accuracy}%`;

        const timeCell = document.createElement("td");
        timeCell.textContent = `${q.avgTime}s`;

        const compCell = document.createElement("td");
        compCell.textContent = q.complexity;

        const scoreCell = document.createElement("td");
        scoreCell.textContent = typeof q.score === "number" ? q.score.toFixed(3) : "-";

        const diffCell = document.createElement("td");
        const badge = document.createElement("span");
        const tierClass = q.difficulty ? q.difficulty.toLowerCase() : "easy";
        badge.className = `badge ${tierClass}`;
        badge.textContent = q.difficulty;
        diffCell.appendChild(badge);

        tr.append(idCell, accCell, timeCell, compCell, scoreCell, diffCell);
        fragment.appendChild(tr);
    });

    tbody.appendChild(fragment);
}

function loadData() {
    if (typeof questionsData === "undefined" || !Array.isArray(questionsData)) {
        showStatus("Data not found! Run DifficultyRankingEngine.java first to generate data.js.");
        document.getElementById("tableBody").innerHTML = "";
        return;
    }

    showStatus("");
    updateSummaryCounts(questionsData);
    renderTable(getSortedAndFilteredData(questionsData));
}

document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".filter-btn").forEach(btn => {
        btn.addEventListener("click", () => {
            document.querySelectorAll(".filter-btn").forEach(b => b.classList.remove("active"));
            btn.classList.add("active");
            activeFilter = btn.dataset.filter;
            loadData();
        });
    });

    document.getElementById("searchInput").addEventListener("input", loadData);
    document.getElementById("reloadBtn").addEventListener("click", loadData);

    document.querySelectorAll("th.sortable").forEach(th => {
        th.addEventListener("click", () => {
            const key = th.dataset.sort;
            if (sortKey === key) {
                sortAsc = !sortAsc;
            } else {
                sortKey = key;
                sortAsc = true;
            }
            loadData();
        });
    });

    loadData();
});
