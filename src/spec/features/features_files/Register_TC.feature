Feature: enregistrement des nouveaux utilisateurs 
  En tant que nouveau utilisatuer je souhaite creer un compte afin de pouvoir acceder au site 

  @register
Scenario Outline: enregistrement multiple 


Given je redrige vers la page d enregistrement
  When je saisie le prenom "<firstname>"
  And je saisie le nom de famille "<lastname>"
  And je saisie le num de telephone "<phone>"
  And je saisie le adresse email "<email>"
  And je saisie le adresse "<adress>"
  And je saisie le gouvernerat "<city>"
  And je saisie le district "<state>"
  And je saisie les code postal "<postalcode>"
  And je saisie les pays de residence
  And je saisie l userName "<username>"
  And je saisie l mot de passe "<password>"
  And je saisie une deuxieme fois le mot de passe "<confimPassword>"
  And je clique sur le bouton envoyerr 
  Then le compte est creer deux fois "<message>"



  Examples: 

    | firstname | lastname |phone      |email        |adress    |city  | state      |postalcode | username | password |confimPassword                             |message                           |      
    | imen        |   chalbi   |   20203344  | imen@imen.com   |   33 rue     | ariana   |  ariana      |   2000      |  imen      | 1234       |   1234          | Note: Your user name is imen.      |  
    | nouh        |   ismail   |   22334455  | nouh@nouh.com   |   44 rue     | tunis    |  tunis       |   3000      |  nouh      | 5678       |   5678          | Note: Your user name is nouh.      | 
    