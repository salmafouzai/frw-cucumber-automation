Feature: enregistrement d un nouveau utilisateur    
  En tant que nouveau utilisatuer je souhaite creer un compte afin de pouvoir acceder au site 

  @enregistrement
  Scenario: enregistrement avec des donnees valides
  Given je redrige vers la page d enregistrement
  When je saisie mon prenom "salma"
  And je saisie mon nom de famille "fouzai"
  And je saisie mon num de telephone "20721708"
  And je saisie mon adresse email "salmafouzai@yahoo.fr"
  And je saisie mon adresse "residence el basatine cite hedi nouira ariana"
  And je saisie mon gouvernerat "ariana"
  And je saisie mon district "borj louzir"
  And je saisie le code postal "2073"
  And je saisie la pays de residence
  And je saisie le userName "salma"
  And je saisie le mot de passe "fouzai123"
  And je saisie une autre fois le mot de passe "fouzai123"
  And je clique sur le bouton envoyer 
  Then le compte est creer "Thank you for registering."






   