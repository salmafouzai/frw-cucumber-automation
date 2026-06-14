Feature: je verifie la page de connexion   
  En tant qu utilisatuer je souhaite m authentifier au site mercury

  @connexion
  Scenario: je verifie la page de connexion
   Given je me connect sur lapplication Mercury
   When je saisie le username "test"
   And je saisie le passeword "test"
   And je clique sur le bouton submit 
   Then je me redirige vers la page home "Login Successfully"
   