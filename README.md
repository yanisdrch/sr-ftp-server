Implementatiton Protocole FTP pour un Serveur dans le cadre du cours de Système Répartis 1 à l'Université de Lille.
Truyen Victor - Yanis Derouiche  
28/02/24

# Introduction

## But du projet
Ce projet a pour but d'implémenter un server respectant le protocole FTP. Le serveur doit être capable de gérer plusieurs clients simultanément. Le serveur doit être capable de gérer plusieurs commandes en provenance du client.  

## Commandes FTP implémentées

| Commande | Etat                                                           |
|----------|----------------------------------------------------------------|
| User     | ✅ Implémenté !                                                 |
| Pass     | ✅ Implémenté !                                                 |
| Pasv     | ✅ Implémenté !                                                 |
| List     | ✅ Implémenté !                                                 |
| Syst     | ✅ Implémenté !                                                 |
| Quit     | ✅ Implémenté !                                                 |
| Cdup     | ✅ Implémenté !                                                 |
| Cwd      | ✅ Implémenté !                                                 |
| Pwd      | ✅ Implémenté !                                                 |
| Stor     | ✅ Implémenté !                                                 |
| Retr     | ✅ Implémenté !                                                 |

# Clonage du projet
Tout d'abord, il faudra cloner le dépôt git à l'adresse suivante : https://gitlab.univ-lille.fr/yanis.derouiche.etu/sr_projet_2_truyen_derouiche

Cliquez sur le bouton `Code` en haut à droite, puis `Clone with SSh` ou bien `Clone with HTTPS`.

Une fois ce lien copié, ouvrez votre terminal et tapez la commande :

    git clone [lien_copié]

Enfin, entrez dans le projet avec la commande :

    cd sr_projet_2_truyen_derouiche

# Lancement du serveur FTP
Vérifiez que vous êtes bien à la racine du projet (vous devriez notamment voir un répertoire src et ce fichier README).

**Créer la javadoc**

    mvn javadoc:javadoc

**Lancez un build**

    mvn package

Cette dernière commande créera un fichier TreeFtp.jar dans le dossier target. Vous pouvez y accéder avec la commande :  
    
    cd target

Et enfin pour lancez le serveur FTP :

    java -jar FtpServer.jar

# Vidéo de démonstration

Une vidéo de démonstration détaillant l'utilisation des commandes dans la pratique est disponible à la racine du projet. Le fichier se nomm `video_demonstration.mp4`.

# Utilisation des commandes

## User (`USER`)

`USER` est utilisé pour spécifier le nom d'utilisateur pour la connexion FTP. Elle est généralement la première commande envoyée après l'établissement de la connexion.

Utilisation : `USER [user]`

## Password (`PASS`)

`PASS` est utilisée pour spécifier le mot de passe pour la connexion FTP. Elle est généralement envoyée immédiatement après la commande `USER`.

Utilisation : `PASS [password]`

## Passive Mode (`PASV`)

`PASV` est utilisée pour demander au serveur FTP de passer en mode passif. En mode passif, le serveur ouvre un port et attend une connexion du client pour établir la connexion de données.

Utilisation : `PASV`

## List (`LIST`)

`LIST` est utilisée pour demander au serveur FTP de lister les fichiers et répertoires du répertoire actuel.

Utilisation : `LIST`

## Système (`SYST`)

`SYST` est utilisée pour demander au serveur FTP de renvoyer des informations sur le type de système d'exploitation du serveur.

Utilisation : `SYST`

## Quit (`QUIT`)

`QUIT` est utilisée pour demander au serveur FTP de fermer la connexion.

Utilisation : `QUIT`

## Changement de répertoire parent (`CDUP`)

`CDUP` est utilisée pour demander au serveur FTP de monter au répertoire parent depuis le répertoire actuel.

Utilisation : `CDUP`

## Changement de répertoire de travail (`CWD`)

`CWD` est utilisée pour demander au serveur FTP de changer le répertoire de travail.

Utilisation : `CWD [directory]`

## Répertoire de travail actuel (`PWD`)

`PWD` est utilisée pour demander au serveur FTP de renvoyer le chemin du répertoire de travail actuel.

Utilisation : `PWD`

## Stockage de fichier (`STOR`)

`STOR` est utilisée pour demander au serveur FTP de stocker un fichier sur le serveur. Cela nécessitera l'utilisation de la commande `PASV`.

Utilisation : `STOR [filename]` puis `PASV` 

## Récupération de fichier (`RETR`)

`RETR` est utilisée pour demander au serveur FTP de récupérer un fichier du serveur. Cela nécessitera l'utilisation de la commande `PASV`.

Utilisation : `RETR [filename]` puis `PASV`


# Architecture
## Core 
- `MainServer` : Classe représentant le serveur FTP, elle permet de gérer les connexions entrantes et de créer un *ClientHandler* pour chaque client
- `ClientHandler` : Classe gérant un client en particulier, elle permet de gérer les commandes envoyées par le client et de lui renvoyer les réponses appropriées
- `Client` : Classe représentant un client, avec son socket et ses flux d'entrée et de sortie

## Interfaces Utilisées
- `ITracer` : Interface permettant de distinguer les messages envoyés par les clients afin de les interpréter pour obtenir des commandes exécutables par le serveur
- `ETracerWrapper`: Enumération encapsulant les différentes implémentations de *ITracer* de manière à pouvoir parser les commandes envoyées par les clients correctement
## Polymorphisme et Classes Abstraites
- le parser `MessageParser` utilise une méthode `parserCmd()`: Permettant de parser des commandes envoyées par le client sous la forme d'objet *Cmd*.

- la classe `Cmd` est une classe abstraite qui permet de définir les méthodes et attributs communs à tous les types de commandes (*User*, *Pass*, *Pasv*, *List*, *Syst*, *Quit*, *Cdup*, *Cwd*, *Pwd*, *Stor*, *Retr*).

- la classe `CmdContext` permet d'obtenir les informations nécessaires pour exécuter une commande, elle permet de stocker les informations nécessaires pour exécuter une commande.
Elle obtenanable par la fonction *createCurrrentCmdContext* de la classe *ClientHandler* en fonction de la commande envoyée par le client.
Cette méthode utilise un builder pour construire un objet *CmdContext* avec uniquement les informations nécessaires pour exécuter la commande.

# UML

L'UML est disponible dans le répertoire `uml` à la racine du projet. Le fichier se nomme `UML_SR2_Projet.svg`.