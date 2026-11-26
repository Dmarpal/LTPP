import random

#Constantes
TAM = 10                                #Tablero 10x10
FLOTA = [4, 3, 3, 2, 2, 2, 1, 1, 1, 1]
TOTAL_CASILLAS = sum(FLOTA)             #Casillas ocupadas

VACIO = '-'     #Sin disparar
BARCO = 'O'     #Con barco
AGUA = '+'      #Disparo al agua
TOCADO = 'X'    #Disparo tocado

LISTA_LETRAS = ['A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J']
MAP_LETRAS = {'A': 0, 'B': 1, 'C': 2, 'D': 3, 'E': 4, 'F': 5, 'G': 6, 'H': 7, 'I': 8, 'J': 9}


#Tablero
def crear_tablero(): 
    """Devuelve una matriz TAM x TAM (lista de listas) llena de vacio. """
    return [[VACIO] * TAM for i in range(TAM)]
    
def mostrar_tablero(tablero):
    """Imprime el tablero con las letras en las columnas y los números en las filas. """
    print('    ' + ' '.join(LISTA_LETRAS))
    for i in range(TAM):
        print('%2d: ' % (i + 1) + ' '.join(tablero[i]))
        
def dentro(i, j):
    """True si la casilla indicada está dentro del tablero. """
    return 0 <= i < TAM and 0 <= j < TAM
    
def vecinas(i, j): 
    """Casillas que rodean a (i, j) incluidas diagonales y la propia casilla. """
    res = []
    
    for di in (-1, 0, 1): 
        for dj in (-1, 0, 1): 
            if dentro(i + di, j + dj): 
                res.append((i+di, j+dj))
    return res
   

#Coordenadas
def texto_a_coord(texto):
    """Conviarte B3 en (2, 1) y devuelve none si no es valida. """
    texto = texto.strip().upper()
    
    if len(texto) < 2 or len(texto) > 3: 
        return None
    
    letra = texto[0]
    numero = texto[1:]
    if letra not in MAP_LETRAS or not numero.isdigit(): 
        return None
    
    fila = int(numero) - 1
    if fila < 0 or fila >= TAM: 
        return None
    
    return (fila, MAP_LETRAS[letra])
    
def coord_a_texto(fila, columna): 
    """Coonviarte (2, 1) en B3. """
    return LISTA_LETRAS[columna] + str(fila+1)
    
    
#Colocación de la flota en el ordenador
def celdas_barco(i, j, n, horizontal): 
    """Lista de casillas de un barco de n celdas que empieza en (i, j). """
    if horizontal: 
        return [(i, j+k) for k in range(n)]
    else:
        return [(i+k, j) for k in range(n)]
    
def colocar_barco(tablero, i, j, n, horizontal, solo_comprobar):
    """Si solo_comprobar es true, devuelve True si el barco cabe sin tocar a otro, ni siquiera en diagonal, en caso contrario, false. Si solo comprobar_es False, coloca el barco en el tablero. """
    celdas = celdas_barco(i, j, n, horizontal)
    
    if solo_comprobar: 
        for (f, c) in celdas: 
            for (vf, vc) in vecinas(f, c): 
                if tablero[vf][vc] == BARCO: 
                    return False
        return True
    
    for (f, c) in celdas: 
        tablero[f][c] = BARCO
    return True
    
def distribuir_flota(tablero):
    """Coloca al azar todos los Barcos de flota y devuelve la lista de barcos. """
    barcos = []
    
    for n in FLOTA: 
        colocado = False
        while not colocado: 
            horizontal = random.randint(0, 1) == 1
            if horizontal: 
                i = random.randint(0, TAM-1) #fila
                j = random.randint(0, TAM-n) #columna
            else:
                i = random.randint(0, TAM-n) #fila
                j = random.randint(0, TAM-1) #columna
            if colocar_barco(tablero, i, j, n, horizontal, True): 
                colocar_barco(tablero, i, j, n, horizontal, False)
                barcos.append(celdas_barco(i, j, n, horizontal))
                colocado = True
    
    return barcos
    
def buscar_barco(barcos, f, c): 
    """Devuelve el barco de la lista que contiene la casilla (f, c)"""
    for barco in barcos:
        if (f, c) in barco: 
            return barco
       
    return []
    
    
#Turno del usuario
def turno_usuario(tablero_pc, barcos_pc, disparos, tocados): 
    """Pide una jugada al usuario, la valida y comprueba el resultado. """
    coord = None
    
    while coord is None: 
        coord = texto_a_coord(input('Introduce tu jugada: '))
        if coord is None: 
            print('Jugada no válida. Introduce una letra A-J y un número 1-10.')
        elif disparos[coord[0]][coord[1]] != VACIO:
            print('Ya habias disparando ahi, prueba otra casilla.')
            coord = None
            
    f, c = coord
    if tablero_pc[f][c] == BARCO: 
        disparos[f][c] = TOCADO
        tocados.append((f, c))
        barco = buscar_barco(barcos_pc, f, c)
        hundido = True
        for casilla in barco: 
            if casilla not in tocados: 
                hundido = False
        if hundido: 
            print('Tocado y hundido!!')
        else: 
            print('Tocado')
    else: 
        disparos[f][c] = AGUA
        print('Agua, has fallado')
    
    
#Turno del ordenador
def crear_estado_ia():
    """Diccionario con todo lo que el ordenador sabe del usuario"""
    pendientes = []     #Casillas donde aun puede disparar
    
    for i in range(TAM): 
        for j in range(TAM):
            pendientes.append((i, j))
    
    return {
        'pendientes': pendientes, 'objetivo': [], 'mapa': crear_tablero(), 'hundidos': 0
    
    }
    
def descartar(pendientes, casillas): 
    """Quita de pendientes las casillas indicadas"""
    for casilla in casillas: 
        if casilla in pendientes: 
            pendientes.remove(casilla)
           
def candidatos(objetivo, pendientes): 
    """Casillas a las que tiene sentido disparar para ganar la partida/hundir el barco en caza"""
    if len(objetivo) == 1: 
        #Solo una casilla tocada, probar en todas direcciones
        i, j = objetivo[0]
        opciones = [(i-1, j), (i+1, j), (i, j-1), (i, j+1)]
    else: 
        #Para dos o mas casillas conocidas, se prueba por los extremos
        filas = [p[0] for p in objetivo]
        columnas = [p[1] for p in objetivo]
        if min(filas) == max(filas):         #Horizontal
            i = filas[0]
            opciones = [(i, min(columnas)-1), (i, max(columnas)+1)]
        else:                                #Vertical
            j = colunas[0]
            opciones = [(min(filas)-1, j), (max(filas)+1, j)]
            
    return [p for p in opciones if p in pendientes]

def elegir_disparo(estado): 
    """Elige la casilla a la que dispara el ordenador y la quita de pendientes"""
    pendientes = estado['pendientes']
    opciones = []
    
    if len(estado['objetivo']) > 0: 
        opciones = candidatos(estado['objetivo'], pendientes)
        
    if len(opciones) > 0: 
        disparo = opciones[random.randint(0, len(opciones)-1)]
        pendientes.remove(disparo)
    else: 
        p = random.randint(0, len(pendientes)-1)
        disparo = pendientes.pop(p)
    
    return disparo
    
def registrar_respuesta(estado, disparo, respuesta): 
    """Actualiza lo que sabe el ordenador segun la respuesta del usuario"""
    i, j = disparo
    pendientes = estado['pendientes']
    
    if respuesta == 'A': 
        estado['mapa'][i][j] = AGUA
    else: 
        estado['mapa'][i][j] = TOCADO
        estado['objetivo'].append(disparo)
        #Descartar diagonales
        descartar(pendientes, [(i-1, j-1), (i+1, j-1), (i-1, j+1), (i+1, j+1)])
       
        if respuesta == 'H': 
            #Los barcos no se tocan
            for (f, c) in estado['objetivo']:
                descartar(pendientes, vecinas(f, c))
            estado['objetivo'] = []
            estado['hundidos'] = estado['hundidos']+1
            
def turno_ordenador(estado): 
    """El ordenador dispara y el usuario le dice el resultado"""
    disparo = elegir_disparo(estado)
    print('Ahora tiro yo: ' + coord_a_texto(disparo[0], disparo[1]))
    
    respuesta = ''
    while respuesta not in ('A', 'T', 'H'):
        respuesta = input('Como ha resultado mi disparo?: ' '(A:agua, T:tocado, H:hundido)').strip().upper()
        if respuesta not in ('A', 'T', 'H'):
            print('Respuesta no valida, escribe A, T o H.')
            
    registrar_respuesta(estado, disparo, respuesta)
    if respuesta == 'A': 
        print('Vaya... a la próxima no fallaré. ')
    elif respuesta == 'T': 
        print('Voy a por ti jejej. ')
    else: 
        print(' Hundido! Ya queda menos. ')
        
        
#Main
def jugar(): 
    print('Bienvenido a hundir la flota!!!')
    print('Voy a repartir mis barcos por el tablero...')
    tablero_pc = crear_tablero()
    barcos_pc = distribuir_flota(tablero_pc)
    disparos = crear_tablero()
    tocados = []
    estado = crear_estado_ia()
    print('Ya está, podemos empezar: ')
    
    num_disparos = 0
    fin = False
    while not fin: 
        mostrar_tablero(tablero_pc)
        mostrar_tablero(disparos)
        turno_usuario(tablero_pc, barcos_pc, disparos, tocados)
        num_disparos = num_disparos+1
        
        if len(tocados) == TOTAL_CASILLAS:
            print('Muy bien!! Has hundido toda mi flota, ganaste en %d disparos.' % num_disparos)
            fin = True
        elif len(estado['pendientes']) == 0: 
            print('No me quedan casillas a las que disparar, seguro que no mentiste?')
            fin = True
        else: 
            turno_ordenador(estado)
            if estado['hundidos'] == len(FLOTA): 
                print ('He ganado yo!!!')
                fin = True
        
    
if __name__ == '__main__': 
    jugar()
 
    
