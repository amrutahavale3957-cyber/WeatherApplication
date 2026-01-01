function getWeather() {
    const city = document.getElementById("city").value;

    fetch(`http://localhost:8080/api/weather?city=${city}`)
        .then(res => res.json())
        .then(data => {
            document.getElementById("card").innerHTML = `
                <h3>${data.city}</h3>
                <p><b>Temperature:</b> ${data.temperature}°C</p>
                <p><b>Description:</b> ${data.description}</p>
                <p><b>Humidity:</b> ${data.humidity}%</p>
            `;
        });
}
