const URLParams = (param) => {
    const params = new URLSearchParams(window.location.search);
    return params.get(param);
}

const type = document.getElementById("type");
const product = document.getElementById("product");
const description = document.getElementById("description");
const picture = document.getElementById("picture");
const region = document.getElementById("region");
const comuna = document.getElementById("comuna");
const nameProd = document.getElementById("name");
const email = document.getElementById("email");
const phone = document.getElementById("phone");

const data = [
    {
        type: "Verduras",
        product: "Tomate, Zapallo, Brócoli",
        description: "Cosechados en la zona!",
        picture: ["../img/tomate.jpg","../img/zapallo.jpg","../img/brocoli.jpg"],
        region: "Región del Maule",
        comuna: "Talca",
        name: "Juan Lechuga",
        email: "xxletucexx@gmail.com",
        phone: "+569 0123 3210"
    },
    {
        type: "Frutas",
        product: "Limón, Arándano, Naranja",
        description: "Frescas y listas para tu mesa!",
        picture: ["../img/limon.jpg","../img/arandano.jpg","../img/naranja.jpg"],
        region: "Región de Valparaíso",
        comuna: "Viña del Mar",
        name: "Ana Espinosa",
        email: "anaespinosa@gmail.cl",
        phone: "+569 9876 5432"
    },
    {
        type: "Frutas",
        product: "Naranja",
        description: "¡Las mejores de la región!",
        picture: ["../img/naranja.jpg"],
        region: "Región Metropolitana de Santiago",
        comuna: "Paine",
        name: "Tomás Rozas",
        email: "najaras_rozas@gmail.cl",
        phone: "+569 4444 5555"
    },
    {
        type: "Verduras",
        product: "Zapallo",
        description: "Los zapallos más grandes de Chile!",
        picture: ["../img/zapallo.jpg"],
        region: "Región del Biobío",
        comuna: "Laja",
        name: "Carolina Rojas",
        email: "crojas87@gmail.cl",
        phone: "+569 9245 7357"
    },
    {
        type: "Frutas",
        product: "Arándano",
        description: "De la zona. Recién cultivadas.",
        picture: ["../img/arandano.jpg"],
        region: "Región de la Araucanía",
        comuna: "Curarrehue",
        name: "María Mora",
        email: "arandanos_maria@gmail.cl",
        phone: "+569 9835 7334"
    }
];

const row = URLParams('row');
const selectedIndex = data[row];

if (selectedIndex) {
    type.textContent = selectedIndex.type;
    product.textContent = selectedIndex.product;
    description.textContent = selectedIndex.description;
    picture.src = selectedIndex.picture[0];
    region.textContent = selectedIndex.region;
    comuna.textContent = selectedIndex.comuna;
    nameProd.textContent = selectedIndex.name;
    email.textContent = selectedIndex.email;
    phone.textContent = selectedIndex.phone;
} else {
    console.error("Datos no encontrados para la fila seleccionada.");
}

const nextImageBtn = document.getElementById("nextImage");
const prevImageBtn = document.getElementById("prevImage");
let currentIndex = 0;

if (selectedIndex && selectedIndex.picture.length > 0) {
    picture.src = selectedIndex.picture[currentIndex];
}

function updateImage(index) {
    currentIndex = index;
    picture.src = selectedIndex.picture[currentIndex];
}

nextImageBtn.addEventListener("click", function() {
    if (currentIndex < selectedIndex.picture.length - 1) {
        updateImage(currentIndex + 1);
    }
});

prevImageBtn.addEventListener("click", function() {
    if (currentIndex > 0) {
        updateImage(currentIndex - 1);
    }
});

const overlay = document.getElementById("overlay");
const overlayImage = overlay.querySelector("img");

picture.addEventListener("click", function() {
    overlayImage.src = selectedIndex.picture[currentIndex];
    overlay.style.display = "flex";
});

function closeOverlay() {
    overlay.style.display = "none";
}

overlay.addEventListener("click", function(event) {
    if (event.target === overlay) {
        closeOverlay();
    }
});