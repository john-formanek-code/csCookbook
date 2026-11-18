// registrace sw - default
if ("serviceWorker" in navigator) {
    window.addEventListener("load", () => {
        navigator.serviceWorker.register("./sw.js")
            .then(registration => {
                console.log("Service Worker registered with scope:", registration.scope);
            })
            .catch(error => {
                console.log("Service Worker registration failed:", error);
            });
    });
}

function updateView() {
    const weapon = document.getElementById("weaponSelect").value;
    const skin = document.getElementById("skinCheck").checked;
    const wrap = document.getElementById("wrapCheck").checked;
    //kontrola
    console.log("Zbran: " + weapon + ", skin: " + skin + ", wrap: " + wrap);

    //slepime nazev obrazku, napr. BR+Skin+Wrap.png
    let imgName = weapon;
    if(weapon !== "Empty") { // pokračuji poutze kdyz s vybral 
        if(skin) imgName += "+Skin"; //if (skin === true){imgName = imgName + "+Skin";}
        if(wrap) imgName += "+Wrap";
    }

    // nová vlasnostnost src
    document.getElementById("weaponImg").src = "imgB/" + imgName + ".png";
    document.getElementById("weaponImg").alt = imgName;
}
// async protože ukladani do IndexedDB je async a my chceme vědet zda operace uspěla
async function saveFavorite() {
    const weapon = document.getElementById("weaponSelect").value;
    const skin = document.getElementById("skinCheck").checked;
    const wrap = document.getElementById("wrapCheck").checked;

    if(weapon === "Empty") {
        alert("Nejdriv vyber zbran nebo si vyberu ja");
        return; // ukončuje aktualni funkci, pokud je empty necheme aby pokraovala
    }

    try {
        await addFavorite(weapon, skin, wrap);
        alert("Zbran ulozena do oblibenych");
    } catch(error) {
        alert("Chyba pri ukladani zbrane");
    }
}

window.onload = async function() {
    // priprava DB
    await initDB();

    document.getElementById("weaponSelect").addEventListener("change", updateView);
    document.getElementById("skinCheck").addEventListener("change", updateView);
    document.getElementById("wrapCheck").addEventListener("change", updateView);
    document.getElementById("saveBtn").addEventListener("click", saveFavorite);

    //zkusime nacist konfiguraci z URL
    const paramsFromURL = new URLSearchParams(window.location.search); // objekt ze ktereho se daji cist jednotlive parametry - index.html?weapon=BR&skin=true&wrap=false
    const weaponFromURL = paramsFromURL.get("weapon"); //"BR"
    const skinFromURL = paramsFromURL.get("skin"); //"true" - string!
    const wrapFromURL = paramsFromURL.get("wrap");

    if(weaponFromURL !== null) {
        document.getElementById("weaponSelect").value = weaponFromURL; //pokud weaponFromURL obsahuje BR nasatvime v HTML selectu hodnotu BR
    }
    if(skinFromURL !== null) {
        document.getElementById("skinCheck").checked = skinFromURL === "true"; // z url string - potrebuji boolen
    }   

    if(wrapFromURL !== null) {
        document.getElementById("wrapCheck").checked = wrapFromURL === "true";
    }
    //"true"	"true" === "true"	true
    //"false"	"false" === "true"	false
    //"abc"	"abc" === "true"	false

    updateView();
};