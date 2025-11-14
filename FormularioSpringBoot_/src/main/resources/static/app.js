const form = document.getElementById("FormularioSpringBoot");

form.addEventListener("submit", async (event) => {
    event.preventDefault();

    const datos = {
        nombre: document.getElementById("nombre").value,
        apellidopaterno: document.getElementById("apellidopaterno").value,
        apellidomaterno: document.getElementById("apellidomaterno").value,
        email: document.getElementById("email").value
    };

    const respuesta = await fetch("/formulario", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(datos)
    });

    const json = await respuesta.json();
    document.getElementById("respuesta").textContent = json.mensaje;
});
