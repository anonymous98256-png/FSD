const output = document.getElementById("output");

const fakeApi = () =>
    new Promise(resolve => {
        setTimeout(() => resolve(["JavaScript", "React", "Spring Boot"]), 1000);
    });

const render = (items) => {
    output.textContent = items.join("\n");
};

const loadData = async () => {
    try {
        output.textContent = "Loading...";
        const data = await fakeApi();
        render(data);
    } catch (err) {
        console.error(err);
    }
};
document.getElementById("loadBtn").addEventListener("click", loadData);

// Demonstration: intentionally failing fetch to show DevTools errors
document.getElementById("loadBrokenBtn").addEventListener("click", async () => {
    try {
        output.textContent = "Loading broken data...";
        const resp = await fetch('/__non_existent_endpoint__');
        if (!resp.ok) throw new Error(`HTTP ${resp.status}`);
        const data = await resp.json();
        render(data);
    } catch (err) {
        console.error('Failed to load broken data:', err);
        output.textContent = 'Error occurred — open DevTools console to inspect.';
    }
});