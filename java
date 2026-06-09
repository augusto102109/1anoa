// 1. GATILHO DE URGÊNCIA: Contador Regressivo (15 Minutos)
function iniciarCronometro(duracaoSegundos, display) {
    let timer = duracaoSegundos, minutos, segundos;
    
    const intervalo = setInterval(function () {
        minutos = parseInt(timer / 60, 10);
        segundos = parseInt(timer % 60, 10);

        // Formatação de dois dígitos (ex: 09:05)
        minutos = minutos < 10 ? "0" + minutos : minutos;
        segundos = segundos < 10 ? "0" + segundos : segundos;

        display.textContent = minutos + ":" + segundos;

        if (--timer < 0) {
            clearInterval(intervalo);
            display.textContent = "EXPIRADO";
            document.getElementById('timer').style.color = "#718096";
        }
    }, 1000);
}

// Inicializa o contador assim que a página carrega
window.onload = function () {
    const quinzeMinutos = 60 * 15;
    const display = document.querySelector('#countdown');
    iniciarCronometro(quinzeMinutos, display);
};

// 2. CAPTURA DO FORMULÁRIO SEM RECARREGAR A PÁGINA (AJAX)
document.getElementById('formAgro').addEventListener('submit', function(event) {
    event.preventDefault(); // Impede a página de recarregar
    
    // Coleta as informações digitadas pelo produtor
    const nome = document.getElementById('nome').value;
    const email = document.getElementById('email').value;
    
    // Log simulando o envio para uma plataforma de CRM (ex: RD Station, Hubspot, ActiveCampaign)
    console.log("Lead Enviado com Sucesso para a Base:", { nome, email });
    
    // Esconde o formulário e o contador para exibir a mensagem de sucesso
    document.getElementById('formAgro').style.display = 'none';
    document.getElementById('timer').style.display = 'none';
    
    // Mostra a caixa de sucesso
    document.getElementById('mensagemSucesso').style.display = 'block';
});