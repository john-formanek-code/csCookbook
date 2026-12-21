![[1. Operační systém#Definice OS]]

# Info o systému
- <font color="#ffff00">Aplikace system infromation</font>
# Distribuce
## Použití
- @ Né každá distribuce je vhodná pro všechny věci.
- Red Hat Enterprise - <font color="#ffff00">Serverový Linux</font>
- CentOS - Serverový Linux
- Ubuntu - <font color="#ffff00">Desktop Experience</font>
- Mint - Desktop Experince
- Arch - <font color="#ffff00">Cutting edge vývoje</font>
## Live OS
- OS co se <font color="#ffff00">nemusí instalovat</font>
- Clonezilla, Gparted, Parted magic - <font color="#ffff00">Plně Live</font>
- Ubuntu, Mint - <font color="#ffff00">Dá se spustit i live</font>
----
## Uživatelské rozhraní
- Velmi populřní jsou GNOME a KDE
	- Gnome
		- Používá ho <font color="#ffff00">Ubuntu</font>
		- Měně náročné
	- KDE
		- <font color="#ffff00">Vše lze customizovat</font>
		- <font color="#ffff00">Resource intensive</font>
---

# Terminal
- @ Terminal aka příkazová řádka aka command line aka programmer věc je aplikace ze které se dají spouštět příkazy a aplikace.
- Je to <font color="#ffff00">čistě textová záležitost.</font>
- Příkazy se píšou do <font color="#ffff00">prompt</font>
## Instalace aplikací
Přes command line
```
sudo apt-get update //updatuje index
sudo apt-get install stellarium //nainstaluje stellarium
```
Přes GUI
- V obchodě aplikací
BASH Aplikace
```
#!/bin/bash
ls ./ludek
```
Spustit bash
```
bash skript.sh
```

---
## Soubory a složky
Vytvoření adresáře
```
adam@AdamLinux:~$ mkdir test
adam@AdamLinux:~$ mkdir -p test/more/evenMore //Vytvoří i neexistující parents
```
Odstranení adresáře
```
adam@AdamLinux:~$ rmdir test //odstrani prazdnou složku
adam@AdamLinux:~$ rm -r test //odstrani všechny složka a vše co je v ní
```
Přejmenovat složku
```
adam@AdamLinux:~$ mv test ludek //Přejmenuje test na ludek
```
Vytváření souboru
```
adam@AdamLinux:~/test$ touch ludek //vytvoří soubour ludek
adam@AdamLinux:~/test$ nano ludek //editor pro editovani souboru ludek
adam@AdamLinux:~/test$ cat ludek //zobrazi obsah souboru ludek
```
Odstraňování soubrů
```
adam@AdamLinux:~/test$ rm ludek //odstrani soubor ludek
```
Stromová struktura
```
adam@AdamLinux:~/test$ tree //stromová struktura pro aktuální adresář
```
Vytvoření linku
```
adam@AdamLinux:~/test/more$ ln -s ../ludek ludekLinker3 //vytvoří odkaz na soubor ludek a link se bude jmenovat ludekLinker3
```
Přesměrovávání vstupu do souboru
```
adam@AdamLinux:~/test/more$ tree > ludkuvStrom.txt //Přesměruje stromovou strukturu do ludkuvstrom.txt
```
Změna oprávnění souboru
```
adam@AdamLinux:~/test/more$ chmod 111 ludkuvStrom.txt //Zmena oprvneni na ludkuvstrom.txt
```
Zobrazit oprávnění
```
adam@AdamLinux:~/test/more$ ls -all //zobrazi info o celem adresari
```
---
## Uživatelé
Vytvoření uživatele
```
adam@AdamLinux:~/test/more$ sudo useradd -m ludek //Vytvoří uživatele
adam@AdamLinux:~/test/more$ sudo passwd ludek //Zmeni mi heslo
```
Odstranení uživatele
```
adam@AdamLinux:~/test/more$ sudo userdel ludek
```
Přidání a odstranění skupiny
```
adam@AdamLinux:~/test/more$ sudo groupadd ludkovaSkupina //přidá skupinu
adam@AdamLinux:~/test/more$ sudo groupdel ludkovaSkupina //odstraní skupinu
adam@AdamLinux:~/test/more$ sudo usermod -a -G ludkovaSkupina ludek //Přidáni uživatele do skupiny
```
Změnění vlastníka soboru
```
adam@AdamLinux:~/test/more$ sudo chown file ludek //změní vlastníka souboru file na vlastníka ludek
```
## Flashdisky
Mount flshky
```
lsblk //zobrazi informace o zarizenich
sudo mount /dev/sda3 ~/mountpoint/sda3 // Mountne flashdisk na mountpoint
sudo umount ~/mountpoint/sda3 //unmountne flashku
```
---
