function runExtract() {
  const text = document.getElementById("input").value.trim();
  const tableBody = document.querySelector("#outputTable tbody");

  tableBody.innerHTML = ""; 

  if (!text) {
    tableBody.innerHTML = `<tr><td colspan="2" style="text-align:center;">Please enter some text</td></tr>`;
    return;
  }

  const patterns = {
    "Email": /\b[A-Za-z0-9._-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}\b/,
    "Phone": /\b(\+?\d{1,3}[-.\s]?)?\(?\d{3}\)?[-.\s]?\d{3}[-.\s]?\d{4}\b/,
    "Pincode": /\b\d{6}\b/,
    "IP Address": /\b(?:(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.){3}(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\b/,
    "Date of Birth": /\b(0[1-9]|[12][0-9]|3[01])\/(0[1-9]|1[0-2])\/(19|20)\d{2}\b/
  };

  let rows = "";

  for (let field in patterns) {
    let match = text.match(patterns[field]);
    let value = match ? match[0] : " ";
    rows += `<tr>
               <td>${field}</td>
               <td>${value}</td>
             </tr>`;
  }

  tableBody.innerHTML = rows;
}

document.getElementById("extractBtn").addEventListener("click", runExtract);