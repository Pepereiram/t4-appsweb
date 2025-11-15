const URLParams = (param) => {
    const params = new URLSearchParams(window.location.search);
    return params.get(param);
}

const type = document.getElementById("type");
const product = document.getElementById("product");
const description = document.getElementById("description");
const region = document.getElementById("region");
const comuna = document.getElementById("comuna");
const nameComp = document.getElementById("name");
const email = document.getElementById("email");
const phone = document.getElementById("phone");

const data = [
    {
        type: "Verduras",
        product: "Zapallo",
        description: "Lo más pronto posible por favor.",
        region: "Región del Arica y Parinacota",
        comuna: "Arica",
        name: "Patricio Pimienta",
        email: "patito1977@gmail.com",
        phone: "+569 4455 6677"
    },
    {
        type: "Frutas",
        product: "Naranja",
        description: "10 kilos porfa",
        region: "Región Metropolitana de Santiago",
        comuna: "Talagante",
        name: "José Pereira",
        email: "jpepereira.m@gmail.cl",
        phone: "+569 5394 5706"
    },
    {
        type: "Frutas",
        product: "Arándano",
        description: "Pal cumpleaños de mi mami",
        region: "Región de Ñuble",
        comuna: "Chillan",
        name: "John Cena",
        email: "ucantCme@gmail.cl",
        phone: "+569 0000 0000"
    },
    {
        type: "Verduras",
        product: "Brócoli",
        description: "Enteros por favor,",
        region: "Región del Los Lagos",
        comuna: "Puerto Montt",
        name: "Tomás Araya",
        email: "tommyTheGod@gmail.cl",
        phone: "+569 8765 5322"
    },
    {
        type: "Frutas",
        product: "Limón",
        description: "NECESITO PA LA ENSALADA AHORAAA",
        region: "Región Metropolitana de Santiago",
        comuna: "Estación Central",
        name: "Catalina López",
        email: "c_lopez17@gmail.cl",
        phone: "+569 3232 6776"
    }
];

const row = URLParams('row');
const selectedIndex = data[row];

if (selectedIndex) {
    type.textContent = selectedIndex.type;
    product.textContent = selectedIndex.product;
    description.textContent = selectedIndex.description;
    region.textContent = selectedIndex.region;
    comuna.textContent = selectedIndex.comuna;
    nameComp.textContent = selectedIndex.name;
    email.textContent = selectedIndex.email;
    phone.textContent = selectedIndex.phone;
} else {
    console.error("Datos no encontrados para la fila seleccionada.");
}