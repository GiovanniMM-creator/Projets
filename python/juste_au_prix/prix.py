import random

def main():
    print("Binvenue dans le jeu du Prix Mystère !")
    print("Le but du jeu de deviner un nombre entre 1 et 100")
    prix = random.randint(1,100)
    trouve = False
    tentative = 0
    while not trouve:
        reponse = int(input("Votre proposition: "))
        tentative += 1
        if reponse > prix :
            print("C'est moins 🔽")
        elif reponse < prix :
            print("c'est plus 🔼 ")
        else:
            print(f"Bravo, vous avez trouvé le prix mystére {reponse} en {tentative} tentatives.")
            trouve = True

if __name__ == "__main__":
    main()