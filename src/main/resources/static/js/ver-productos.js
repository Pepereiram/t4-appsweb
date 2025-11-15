
const rows = document.querySelectorAll('.table tbody tr');

rows.forEach((row, index) => {
    row.addEventListener('click', () => {
        const rowURL = `/informacion-producto?row=${index}`;
        window.location.href = rowURL;
    });
});

document.getElementById('previous').addEventListener('click', () => {
    const params = new URLSearchParams(window.location.search);
    const current_offset = parseInt(params.get('offset') || 0);
    window.location.href = `/ver-productos?offset=${Math.max(0, current_offset - 5)}`;
});

document.getElementById('next').addEventListener('click', () => {
    const params = new URLSearchParams(window.location.search);
    const current_offset = parseInt(params.get('offset') || 0);
    window.location.href = `/ver-productos?offset=${current_offset + 5}`;
});
