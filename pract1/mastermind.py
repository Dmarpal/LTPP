import random

#Mensaje de bienvenida
print("Hola campeón, vamos a jugar.")
print("Dejame que piense... hmmmm... ya he elegido la lista de números")

#Generar lista de 5 números entre 1 y 10
secreta = []
i = 0
while i < 5:
	secreta = secreta + [random.randint(1,10)]
	i = i+1
	
intentos = 0

#Bucle principal del juego
while True: 
	entrada = input("Adivinala: ")
	
	if entrada == "respuestas":
		print("Mi respuesta es: --- La solución es: ", secreta)
	else: 
		intento = []
		num_str = ""
		j = 0
		while j < len(entrada):
			caracter = entrada[j]
			if caracter >= "0" and caracter <= "9":
				num_str = num_str + caracter
			else:
				if num_str != "":
					intento = intento + [int(num_str)]
					num_str = ""
			j = j + 1
			
		if num_str != "":
			intento = intento + [int(num_str)]
			
		intentos = intentos + 1
			
		respuesta = [] 
		k = 0
		while k < 5: 
			if k < len(intento) and intento[k] == secreta[k]:
				respuesta = respuesta + [1]
			else:
				respuesta = respuesta + [0]
			k = k + 1
				
		if respuesta == [1, 1, 1, 1, 1]:
			print("Muy bien!!! Has ganado!!! Has necesitado", intentos, "intentos. ")
			break
		else:
			print("Mi respuesta es: ", respuesta)
