const stripe = Stripe('VOTRE_PUBLIC_KEY_STRIPE'); // Remplace par ta clé publique Stripe

document.getElementById('pay-button').addEventListener('click', async () => {
  // Demander au serveur de créer un paiement
  const response = await fetch('/create-payment-intent', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
  });
  const paymentIntentResponse = await response.json();

  const clientSecret = paymentIntentResponse.clientSecret;

  // Crée un élément de paiement Stripe
  const { error, paymentMethod } = await stripe.confirmCardPayment(clientSecret, {
    payment_method: {
      card: {
        // Ce code serait un peu plus complexe si tu veux intégrer un formulaire de carte
        number: '4242424242424242', // Utilisation de la carte test Stripe
        exp_month: 12,
        exp_year: 2024,
        cvc: '123',
      },
    },
  });

  if (error) {
    alert(error.message);
  } else {
    alert('Paiement effectué avec succès!');
  }
});