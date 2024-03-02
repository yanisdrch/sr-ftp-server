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
| Pasv     | A adapter pour plus de commandes                               |
| List     | A adapter pour prendre en compte la concatenation des chemins  |
| Syst     | ✅ Implémenté !                                                 |
| Quit     | ✅ Implémenté !                                                 |
| Cdup     | ✅ Implémenté !                                                 |
| Cwd      | ✅ Implémenté !                                                 |
| Pwd      | ✅ Implémenté !                                                 |
| Stor     | ✅ Non Implémenté !                                             |
| Retr     | ❌ Non Implémenté !                                             |

# Clonage du projet
Tout d'abord, il faudra cloner le dépôt git à l'adresse suivante : https://gitlab.univ-lille.fr/yanis.derouiche.etu/sr_projet_2_truyen_derouiche

Cliquez sur le bouton `Code` en haut à droite, puis `Clone with SSh` ou bien `Clone with HTTPS`.

Une fois ce lien copié, ouvrez votre terminal et tapez la commande :

    git clone [lien_copié]

Enfin, entrez dans le projet avec la commande :

    cd sr_projet_2_truyen_derouiche

# Lancement du serveur FTP
Vérifiez que vous êtes bien à la racine du projet (vous devriez notamment voir un répertoire src et ce fichier README).

**Lancez un build**

    mvn package

Cette dernière coommande créera un fichier TreeFtp.jar dans le dossier target. Vous pouvez y accéder avec la commande :  
    
    cd target

Et enfin pour lancez le serveur FTP :

    java -jar FtpServer.jar



# Architecture
## Core 
- `MainServer` : Classe représentant le serveur FTP, elle permet de gérer les connexions entrantes et de créer un *ClientHandler* pour chaque client
- `ClientHandler` : Classe gérant un client en particulier, elle permet de gérer les commandes envoyées par le client et de lui renvoyer les réponses appropriées
- `Client` : Classe représentant un client, avec son socket et ses flux d'entrée et de sortie

## Interface Utilisées
- `ITracer` : Interface permettant de distinguer les messages envoyés par les clients afin de les interpréter pour obtenir des commandes executables par le serveur
- `ETracerWrapper`: Enumération encapsulant les différentes implémentations de *ITracer* de manière à pouvoir parser les commandes envoyées par les clients correctement
## Polymorphisme et Classes Abstraites
- le parser `MessageParser` utilise une méthode `parserCmd()`: Permettant de parser des commandes envoyées par le client sous la forme d'objet *Cmd*.

- la classe `Cmd` est une classe abstraite qui permet de définir les méthodes et attributs communs à tous les types de commandes (*User*, *Pass*, *Pasv*, *List*, *Syst*, *Quit*, *Cdup*, *Cwd*, *Pwd*, *Stor*, *Retr*).

- la classe `CmdContext` permet d'obtenir les informations nécessaires pour executer une commande, elle permet de stocker les informations nécessaires pour executer une commande.
Elle obtenanable par la fonction *createCurrrentCmdContext* de la classe *ClientHandler* en fonction de la commande envoyée par le client.
Cette méthode utilise un builder pour construire un objet *CmdContext* avec uniquement les informations necessaires pour executer la commande.

## Code Sample

*TODO: Ajouter un exemple de code ici*
