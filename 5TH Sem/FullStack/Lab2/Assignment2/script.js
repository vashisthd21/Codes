function validateHTML() {
  const htmlCode = document.getElementById("htmlInput").value.trim();
  const tableBody = document.querySelector("#outputTable tbody");
  tableBody.innerHTML = "";

  if (!htmlCode) {
    tableBody.innerHTML = `<tr><td colspan="2" style="text-align:center;">Please enter some HTML code</td></tr>`;
    return;
  }

  const checks = [
    {
      name: "Basic HTML Structure",
      validate: () => {
        const hasDoctype = /<!DOCTYPE\s+html>/i.test(htmlCode);
        const hasHtml = /<html\b[^>]*>/i.test(htmlCode);
        const hasHead = /<head\b[^>]*>/i.test(htmlCode);
        const hasBody = /<body\b[^>]*>/i.test(htmlCode);
        return hasDoctype && hasHtml && hasHead && hasBody ? "Present" : "Missing or incomplete structure";
      }
    },
    {
      name: "Tag Nesting",
      validate: () => {
        const tags = htmlCode.match(/<\/?[\w\s="'-]+\/?>/g) || [];
        const stack = [];
        const voidElements = ['area', 'base', 'br', 'col', 'embed', 'hr', 'img', 'input', 'link', 'meta', 'param', 'source', 'track', 'wbr'];
        for (let tag of tags) {
          if (tag.startsWith("</")) {
            const tagName = tag.match(/<\/([\w]+)/)[1].toLowerCase();
            if (stack.length === 0 || stack.pop() !== tagName) {
              return "Improper nesting detected";
            }
          } else if (!tag.endsWith("/>")) {
            const tagName = tag.match(/<([\w]+)/)[1].toLowerCase();
            if (!voidElements.includes(tagName)) {
              stack.push(tagName);
            }
          }
        }
        return stack.length === 0 ? "Properly nested" : "Unclosed tags detected";
      }
    },
    {
      name: "Invalid Characters",
      validate: () => {
        const invalidChars = /[^\x20-\x7E\t\n\r<>&"']/.test(htmlCode.replace(/<!--[\s\S]*?-->/g, ""));
        return invalidChars ? "Invalid characters found" : "No invalid characters";
      }
    },
    {
      name: "Attribute Syntax",
      validate: () => {
        const attributes = htmlCode.match(/\b[\w-]+=(?:"[^"]*"|'[^']*')/g) || [];
        const invalidAttrs = htmlCode.match(/\b[\w-]+=[^\s"'>]+/g) || [];
        return invalidAttrs.length === 0 ? "Attributes properly formatted" : "Invalid attribute syntax detected";
      }
    }
  ];

  let rows = "";
  checks.forEach(check => {
    const result = check.validate();
    const statusClass = result.includes("Missing") || result.includes("Improper") || result.includes("Invalid") ? "error" : "success";
    rows += `<tr><td>${check.name}</td><td class="${statusClass}">${result}</td></tr>`;
  });

  tableBody.innerHTML = rows;
}

document.getElementById("validateBtn").addEventListener("click", validateHTML);