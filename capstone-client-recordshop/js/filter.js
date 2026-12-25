


function loadCategories(categories)
{
    const select = document.getElementById('category-select');

    categories.forEach(c => {
        const option = document.createElement('option');
        option.setAttribute('value', c.categoryId);
        option.innerText = c.name;
        select.appendChild(option);
    })
}

function initializePriceSliders(products)
{
    const highestPrice = Math.ceil(
        Math.max(0, ...products.map(product => Number(product.price)))
    );

    const minSlider = document.getElementById("min-price");
    const maxSlider = document.getElementById("max-price");

    minSlider.max = highestPrice;
    maxSlider.max = highestPrice;

    minSlider.value = 0;
    maxSlider.value = highestPrice;

    document.getElementById("min-price-display").innerText = 0;
    document.getElementById("max-price-display").innerText = highestPrice;
}

document.addEventListener('DOMContentLoaded', () => {
})
