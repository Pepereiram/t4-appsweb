
const redirect = (page) => {
    window.location.href = `/${page}`;
}

let agrProd = document.getElementById("agregar-producto");
agrProd.addEventListener("click", () => redirect("agregar-producto"));

let agrPed = document.getElementById("agregar-pedido");
agrPed.addEventListener("click", () => redirect("agregar-pedido"));

let verProd = document.getElementById("ver-productos");
verProd.addEventListener("click", () => redirect("ver-productos"));

let verPed = document.getElementById("ver-pedidos");
verPed.addEventListener("click", () => redirect("ver-pedidos"));

let verFotos = document.getElementById("fotos");
verFotos.addEventListener("click", () => redirect("fotos"));