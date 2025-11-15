const frutas = [
    "Arándano", "Frambuesa", "Frutilla", "Grosella",
    "Mora", "Limón", "Mandarina", "Naranja",
    "Pomelo", "Melón", "Sandía", "Palta",
    "Chirimoya", "Coco", "Dátil", "Kiwi",
    "Mango", "Papaya", "Piña", "Plátano",
    "Damasco", "Cereza", "Ciruela", "Higo",
    "Kaki", "Manzana", "Durazno", "Nectarin",
    "Níspero", "Pera", "Uva", "Almendra",
    "Avellana", "Maní", "Castaña", "Nuez", "Pistacho"
];

const verduras = [
    "Brócoli", "Repollo", "Coliflor", "Rábano",
    "Alcachofa", "Lechuga", "Zapallo", "Pepino",
    "Haba", "Maíz", "Champiñón", "Acelga",
    "Apio", "Espinaca", "Perejil", "Ajo",
    "Cebolla", "Espárrago", "Puerro", "Acelga",
    "Remolacha", "Berenjena", "Papa",
    "Pimiento", "Tomate", "Zanahoria"
];

var regiones = [
    "Arica y Parinacota",
    "Tarapacá",
    "Antofagasta",
    "Atacama",
    "Coquimbo",
    "Valparaíso",
    "Región del Libertador Gral. Bernardo O'Higgins",
    "Región del Maule",
    "Región del Biobío",
    "Región de la Araucanía",
    "Región de Los Ríos",
    "Región de Los Lagos",
    "Región Aisén del Gral. Carlos Ibáñez del Campo",
    "Región de Magallanes y de la Antárctica Chilena",
    "Región Metropolitana de Santiago"
];

var comunas = [
    ["Arica", "Camarones", "Putre", "General Lagos"],
    ["Iquique", "Alto Hospicio", "Pozo Almonte", "Camiña", "Colchane", "Huara", "Pica"],
    ["Antofagasta", "Mejillones", "Sierra Gorda", "Taltal", "Calama", "Ollagüe", "San Pedro de Atacama", "Tocopilla", "María Elena"],
    ["Copiapó", "Caldera", "Tierra Amarilla", "Chañaral", "Diego de Almagro", "Vallenar", "Alto del Carmen", "Freirina", "Huasco"],
    ["La Serena", "Coquimbo", "Andacollo", "La Higuera", "Paiguano", "Vicuña", "Illapel", "Canela", "Los Vilos", "Salamanca", "Ovalle", "Combarbalá", "Monte Patria", "Punitaqui", "Río Hurtado"],
    ["Valparaíso", "Casablanca", "Concón", "Juan Fernández", "Puchuncaví", "Quintero", "Viña del Mar", "Isla de Pascua", "Los Andes", "Calle Larga", "Rinconada", "San Esteban", "La Ligua", "Cabildo", "Papudo", "Petorca", "Zapallar", "Quillota", "Calera", "Hijuelas", "La Cruz", "Nogales", "San Antonio", "Algarrobo", "Cartagena", "El Quisco", "El Tabo", "Santo Domingo", "San Felipe", "Catemu", "Llaillay", "Panquehue", "Putaendo", "Santa María", "Quilpué", "Limache", "Olmué", "Villa Alemana"],
    ["Rancagua", "Codegua", "Coinco", "Coltauco", "Doñihue", "Graneros", "Las Cabras", "Machalí", "Malloa", "Mostazal", "Olivar", "Peumo", "Pichidegua", "Quinta de Tilcoco", "Rengo", "Requínoa", "San Vicente", "Pichilemu", "La Estrella", "Litueche", "Marchihue", "Navidad", "Paredones", "San Fernando", "Chépica", "Chimbarongo", "Lolol", "Nancagua", "Palmilla", "Peralillo", "Placilla", "Pumanque", "Santa Cruz"],
    ["Talca", "Constitución", "Curepto", "Empedrado", "Maule", "Pelarco", "Pencahue", "Río Claro", "San Clemente", "San Rafael", "Cauquenes", "Chanco", "Pelluhue", "Curicó", "Hualañé", "Licantén", "Molina", "Rauco", "Romeral", "Sagrada Familia", "Teno", "Vichuquén", "Linares", "Colbún", "Longaví", "Parral", "Retiro", "San Javier", "Villa Alegre", "Yerbas Buenas"],
    ["Concepción", "Coronel", "Chiguayante", "Florida", "Hualqui", "Lota", "Penco", "San Pedro de la Paz", "Santa Juana", "Talcahuano", "Tomé", "Hualpén", "Lebu", "Arauco", "Cañete", "Contulmo", "Curanilahue", "Los Álamos", "Tirúa", "Los Ángeles", "Antuco", "Cabrero", "Laja", "Mulchén", "Nacimiento", "Negrete", "Quilaco", "Quilleco", "San Rosendo", "Santa Bárbara", "Tucapel", "Yumbel", "Alto Biobío", "Chillán", "Bulnes", "Cobquecura", "Coelemu", "Coihueco", "Chillán Viejo", "El Carmen", "Ninhue", "Ñiquén", "Pemuco", "Pinto", "Portezuelo", "Quillón", "Quirihue", "Ránquil", "San Carlos", "San Fabián", "San Ignacio", "San Nicolás", "Treguaco", "Yungay"],
    ["Temuco", "Carahue", "Cunco", "Curarrehue", "Freire", "Galvarino", "Gorbea", "Lautaro", "Loncoche", "Melipeuco", "Nueva Imperial", "Padre las Casas", "Perquenco", "Pitrufquén", "Pucón", "Saavedra", "Teodoro Schmidt", "Toltén", "Vilcún", "Villarrica", "Cholchol", "Angol", "Collipulli", "Curacautín", "Ercilla", "Lonquimay", "Los Sauces", "Lumaco", "Purén", "Renaico", "Traiguén", "Victoria"],
    ["Valdivia", "Corral", "Lanco", "Los Lagos", "Máfil", "Mariquina", "Paillaco", "Panguipulli", "La Unión", "Futrono", "Lago Ranco", "Río Bueno"],
    ["Puerto Montt", "Calbuco", "Cochamó", "Fresia", "Frutillar", "Los Muermos", "Llanquihue", "Maullín", "Puerto Varas", "Castro", "Ancud", "Chonchi", "Curaco de Vélez", "Dalcahue", "Puqueldón", "Queilén", "Quellón", "Quemchi", "Quinchao", "Osorno", "Puerto Octay", "Purranque", "Puyehue", "Río Negro", "San Juan de la Costa", "San Pablo", "Chaitén", "Futaleufú", "Hualaihué", "Palena"],
    ["Coihaique", "Lago Verde", "Aisén", "Cisnes", "Guaitecas", "Cochrane", "O'Higgins", "Tortel", "Chile Chico", "Río Ibáñez"],
    ["Punta Arenas", "Laguna Blanca", "Río Verde", "San Gregorio", "Cabo de Hornos (Ex Navarino)", "Antártica", "Porvenir", "Primavera", "Timaukel", "Natales", "Torres del Paine"],
    ["Cerrillos", "Cerro Navia", "Conchalí", "El Bosque", "Estación Central", "Huechuraba", "Independencia", "La Cisterna", "La Florida", "La Granja", "La Pintana", "La Reina", "Las Condes", "Lo Barnechea", "Lo Espejo", "Lo Prado", "Macul", "Maipú", "Ñuñoa", "Pedro Aguirre Cerda", "Peñalolén", "Providencia", "Pudahuel", "Quilicura", "Quinta Normal", "Recoleta", "Renca", "San Joaquín", "San Miguel", "San Ramón", "Vitacura", "Puente Alto", "Pirque", "San José de Maipo", "Colina", "Lampa", "Tiltil", "San Bernardo", "Buin", "Calera de Tango", "Paine", "Melipilla", "Alhué", "Curacaví", "María Pinto", "San Pedro", "Talagante", "El Monte", "Isla de Maipo", "Padre Hurtado", "Peñaflor"]
];

// Verificamos que el documento esté cargado antes de dejar que se envie el formulario
document.addEventListener("DOMContentLoaded", function() {
    document.getElementById("validar").addEventListener("click", formValidation);
});

let checkboxes = document.querySelectorAll('input[name="product"]');
let productError = document.getElementById('product-error');

checkboxes.forEach(checkbox => {
    checkbox.addEventListener('change', function() {
        checkboxes.forEach(otherCheckbox => {
            if (otherCheckbox !== this) {
                otherCheckbox.checked = false;
            }
        });
        productError.textContent = '';
    });
});

const frutasCheckbox = document.getElementById("fruta");
const verdurasCheckbox = document.getElementById("verdura");
const dropdownBox = document.getElementById("dropdowns");
const dropdownProd = document.getElementById("dropdown-product-1");
let productCount = 1;

document.getElementById('add-product').addEventListener('click', function(event) {
    event.preventDefault();

    if (productCount < 5) {
        productCount++;
        const newDropdown = dropdownProd.cloneNode(true);
        newDropdown.id = `dropdown-product-${productCount}`;
        newDropdown.name = `producto[]`;
        dropdownBox.appendChild(newDropdown);
    }
});

function updateDropdownOptions(dropdown) {
    dropdown.replaceChildren()

    if (frutasCheckbox.checked) {
        frutas.forEach(function(fruta) {
            let option = document.createElement("option");
            option.text = fruta;
            dropdown.add(option);
        });
        dropdown.style.display = "block";
    } else if (verdurasCheckbox.checked) {
        verduras.forEach(function(verdura) {
            let option = document.createElement("option");
            option.text = verdura;
            dropdown.add(option);
        });
        dropdown.style.display = "block";
    }
}

frutasCheckbox.addEventListener("change", function() {
    document.querySelectorAll('select[id^="dropdown-product"]').forEach(dropdown => {
        updateDropdownOptions(dropdown);
    });
});

verdurasCheckbox.addEventListener("change", function() {
    document.querySelectorAll('select[id^="dropdown-product"]').forEach(dropdown => {
        updateDropdownOptions(dropdown);
    });
});

const imgContainer = document.getElementById("image-container");
const pictureInput = document.getElementById("picture-1");
let imgCount = 1;
document.getElementById('add-picture').addEventListener('click', function(event) {
    event.preventDefault();

    if (imgCount < 3) {
        imgCount++;
        const newPicture = pictureInput.cloneNode(true);
        newPicture.id = `picture-${imgCount}`;
        imgContainer.appendChild(newPicture);
    }
});

// Validadores

const validateName = name => name && name.length > 2;

const validateEmail = email => {
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return emailRegex.test(email);
};

const validatePhone = phone => {
    const phoneRegex = /^(\+?56)?(\s?)(0?9)(\s?)[98765432]\d{7}$/;
    return phoneRegex.test(phone) || phone.trim() === '';
};

const validateImg = () => {
    let imgValCount = 1;
    let imageSelected = false;
    let input = document.getElementById(`picture-${imgValCount}`);

    if (input.files && input.files.length > 0) {imageSelected = true;}
    return imageSelected;
};

const validateRegion = (region) => {
    return regiones.includes(region);
};

const validateComuna = (comuna, region) => {
    const index = regiones.indexOf(region);
    if (index !== -1) {
        return comunas[index].includes(comuna);
    }
    return false;
};

const validateType = () => {
    const checkboxes = document.querySelectorAll('input[type="checkbox"][name="product"]');
    let checked = false;
    checkboxes.forEach(checkbox => {
        if (checkbox.checked) {
            checked = true;
        }
    });
    return checked;
};

const validateProduct = product => {
    const checkboxes = document.querySelectorAll('input[type="checkbox"][name="product"]');
    let selectedCheckbox = null;

    checkboxes.forEach(checkbox => {
        if (checkbox.checked) {
            selectedCheckbox = checkbox;
        }
    });

    if (selectedCheckbox && selectedCheckbox.id === "fruta" && frutas.includes(product)) {
        return true;
    } else if (selectedCheckbox && selectedCheckbox.id === "verdura" && verduras.includes(product)) {
        return true;
    } else {
        return false;
    }
}

const validateDescription = (text) => {
    const regex = /^[a-zA-Z0-9.,\s-]*$/;
    return regex.test(text);
};

const redirect = (page) => {
    window.location.href = `../html/${page}.html`;
}

function showPopup() {
    document.getElementById("bg").style.display = "block";
    document.getElementById("popup").style.display = "block";
}

function closePopup() {
    document.getElementById("bg").style.display = "none";
    document.getElementById("popup").style.display = "none";
}


const formValidation = () => {
    let isValid = true;

    const name = document.getElementById('name').value;
    const email = document.getElementById('email').value;
    const phone = document.getElementById('phone').value;
    const region = document.getElementById('region-select').value;
    const comuna = document.getElementById('comuna-select').value;
    const description = document.getElementById('description').value;
    const product = document.getElementById('dropdown-product-1').value;

    let nameError = document.getElementById("name-error");
    let emailError = document.getElementById("email-error");
    let phoneError = document.getElementById("phone-error");
    let regionError = document.getElementById("region-error");
    let comunaError = document.getElementById("comuna-error");
    let descriptionError = document.getElementById("description-error");
    let typeError = document.getElementById("type-error");
    let productError = document.getElementById("product-error");
    let imageError = document.getElementById("image-error");

    if (!validateName(name)) {
        isValid = false;
        nameError.textContent = "Nombre Incorrecto. Mínimo 3 caractéres.";
        nameError.style.display = "block";
    } else {
        nameError.style.display = "none";
    }

    if (!validateEmail(email)) {
        isValid = false;
        emailError.textContent = "Email Incorrecto.";
        emailError.style.display = "block";
    } else {
        emailError.style.display = "none";
    }

    if(!validateImg()) {
        isValid = false;
        imageError.textContent = "Archivo Imagen incorrecto o faltante.";
        imageError.style.display = "block";
    } else {
        imageError.style.display = "none";
    }

    if (!validatePhone(phone)) {
        isValid = false;
        phoneError.textContent = "Teléfono Incorrecto.";
        phoneError.style.display = "block";
    } else {
        phoneError.style.display = "none";
    }

    if (!validateRegion(region)) {
        isValid = false;
        regionError.textContent = "Región Incorrecta.";
        regionError.style.display = "block";
    } else {
        regionError.style.display = "none";
    }

    if (!validateComuna(comuna, region)) {
        isValid = false;
        comunaError.textContent = "Comuna Incorrecta.";
        comunaError.style.display = "block";
    } else {
        comunaError.style.display = "none";
    }

    if (!validateType()) {
        isValid = false;
        typeError.textContent = "Debe seleccionar un tipo de producto.";
        typeError.style.display = "block";
    } else {
        typeError.style.display = "none";
    }

    if (!validateProduct(product)) {
        isValid = false;
        productError.textContent = "Producto Incorrecto o no seleccionado.";
        productError.style.display = "block";
    } else {
        productError.style.display = "none";
    }

    if (!validateDescription(description)) {
        isValid = false;
        descriptionError.textContent = "Descripción Incorrecta.";
        descriptionError.style.display = "block";
    } else {
        descriptionError.style.display = "none";
    }

    if (isValid){
        showPopup();
    };
    return isValid;
};

