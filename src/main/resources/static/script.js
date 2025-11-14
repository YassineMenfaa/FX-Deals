async function uploadFile() {
    const fileInput = document.getElementById("fileInput");
    const file = fileInput.files[0];

    if (!file) {
        alert("⚠️ Veuillez sélectionner un fichier CSV avant d'importer.");
        return;
    }

    const formData = new FormData();
    formData.append("file", file);

    try {
        const response = await fetch("/api/deals/import", {
            method: "POST",
            body: formData
        });

        if (!response.ok) {
            throw new Error("Erreur serveur : " + response.status);
        }

        const result = await response.json();

        let html = `
          <h3>Résultat de l'import</h3>
          <p><span class="success">✔️ Saved:</span> ${result.savedCount}</p>
          <p><span class="success">📊 Valid:</span> ${result.validCount}</p>
          <p><span class="error">❌ Invalid:</span> ${result.invalidCount}</p>
        `;

        if (result.errors && result.errors.length > 0) {
            html += "<h4>Erreurs détectées :</h4><ul>";
            result.errors.forEach(err => {
                html += `<li class="error">Ligne ${err.rowNumber} → ${err.errorMessage}</li>`;
            });
            html += "</ul>";
        }

        document.getElementById("result").innerHTML = html;
    } catch (error) {
        document.getElementById("result").textContent = "❌ Erreur : " + error.message;
    }
}
