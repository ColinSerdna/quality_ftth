function uploadFile(formElement, endpointUrl, targetElementId) {
    if (!formElement) return;

    formElement.addEventListener("submit", function (e) {
        e.preventDefault();

        const formData = new FormData(formElement);

        fetch(endpointUrl, {
            method: "POST",
            body: formData
        })
        .then(response => {
            if (response.ok) return response.json();
            throw new Error("Error uploading file");
        })
        .then(data => {
            if (data) {
                let result = `<div class="table-responsive"><table class='table table-striped table-bordered table-hover text-center'><thead class=table-dark>
                                <tr>
                                      <th>Id</th>
                                      <th>Fecha</th>
                                      <th>Reactivación candado</th>
                                      <th>Estatus</th>
                                </tr>
                              </thead><tbody>`;
                data.forEach((elem) => {
                    result += `<tr>
                                <td class="v-align-middle">${elem.idPhone}</td>
                                <td class="v-align-middle">${elem.date}</td>
                                <td class="v-align-middle">${elem.padlockReactivation}</td>
                                <td class="v-align-middle">${elem.status}</td>
                              </tr>`;
                });
                result += `</tbody></table></div>`;
				

				
                document.getElementById(targetElementId).innerHTML = result;
            } else {
                document.getElementById(targetElementId).innerHTML = "<p>No data found</p>";
            }
        })
        .catch(err => {
            console.error(err);
            document.getElementById(targetElementId).innerHTML = "<p>Error uploading file</p>";
        });
    });
}

uploadFile(
    document.getElementById("uploadForm1"),
        "http://127.0.0.1:8090/api/query/v1/upload-vw-03",
        "file1"
);

uploadFile(
    document.getElementById("uploadForm2"),
        "http://127.0.0.1:8090/api/query/v1/upload-vw-04",
        "file2"
);

uploadFile(
	document.getElementById("uploadForm3"),
        "http://127.0.0.1:8090/api/query/v1/upload-vw-03-04",
        "file3"
);