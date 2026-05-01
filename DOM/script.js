const title = document.getElementById("title");
const container = document.getElementById("container");
const input = document.getElementById("textInput");
const removeBtn = document.getElementById("removeBtn");
const editAttrBtn = document.getElementById("editAttrBtn");

document.getElementById("addBtn").addEventListener("click", () => {
    const node = document.createElement("div");
    node.classList.add("item");
    node.setAttribute("data-created", new Date().toISOString());
    node.textContent = input.value || "New DOM Node";
    container.appendChild(node);
    input.value = "";
});

document.getElementById("toggleBtn").addEventListener("click", () => {
    title.classList.toggle("red");
});

removeBtn.addEventListener("click", () => {
    const last = container.lastElementChild;
    if (last) container.removeChild(last);
});

editAttrBtn.addEventListener("click", () => {
    const last = container.lastElementChild;
    if (!last) return;
    last.setAttribute('data-modified', new Date().toISOString());
    last.style.fontStyle = 'italic';
});