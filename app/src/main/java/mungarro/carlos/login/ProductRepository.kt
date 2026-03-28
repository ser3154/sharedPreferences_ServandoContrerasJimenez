package mungarro.carlos.login

object ProductRepository{

    val listaProductos = listOf(Producto(
        id = 1, name = "The leyend of Zelda: Breath of the Wild", precio = 999.99, image = R.drawable.botw, description = "Explora el vasto reino de Hyrule en este épico juego de aventura y acción de mundo abierto. Resuelve acertijos, descubre santuarios y derrota a Calamity Ganon."),
        Producto(id = 2, name = "God of War Ragnarök", precio = 1199.99, image = R.drawable.god_of_war_ragnarok, description = "Kratos y Atreus emprenden un viaje épico por los nueve reinos nórdicos. Prepárate para intensos combates y una historia emocionante llena de mitología."),
        Producto(id = 3, name = "Elden Ring", precio = 1099.99, image = R.drawable.elden_ring, description = "EUn RPG de acción de mundo abierto creado por FromSoftware y George R.R. Martin. Explora las Tierras Intermedias y desafía a poderosos jefes."),
        Producto(id = 4, name = "Red Dead Redemption 2", precio = 849.99, image = R.drawable.red_dead_redemption_2, description = "Vive la historia de Arthur Morgan en el ocaso del Salvaje Oeste americano. Un mundo abierto inmersivo con gráficos impresionantes y narrativa profunda."),
        Producto(id = 5, name = "Cyberpunk 2077", precio = 799.99, image = R.drawable.cyberpunk_2077, description = "Un RPG de acción en primera persona ambientado en Night City, una megalópolis obsesionada con el poder y las modificaciones corporales."),
        Producto(id = 6, name = "Spider-Man 2", precio = 1249.99, image = R.drawable.spider_man2, description = "Peter Parker y Miles Morales unen fuerzas para proteger Nueva York de nuevas y poderosas amenazas, incluyendo al simbionte Venom."),
        Producto(id = 7, name = "Hollow Knight", precio = 249.99, image = R.drawable.hollow_knight, description = "Un juego de acción-aventura tipo metroidvania ambientado en el reino subterráneo de Hallownest. Arte hermoso, combate preciso y mundo enorme."),
        Producto(id = 8, name = "Hades", precio = 449.99, image = R.drawable.hades, description = "Un roguelike de acción donde juegas como el hijo del dios del inframundo intentando escapar. Combate frenético y narrativa excepcional."),
        Producto(id = 9, name = "Stardew Valley", precio = 199.99, image = R.drawable.stardew_valley, description = "Construye y gestiona tu propia granja en este encantador juego de simulación. Cultiva, pesca, mina y establece relaciones con los habitantes del pueblo."),
        Producto( id = 10, name = "Minecraft", precio = 549.99, image = R.drawable.minecraft, description = "El juego sandbox más popular del mundo. Construye, explora y sobrevive en un mundo generado proceduralmente hecho de bloques. Creatividad sin límites."))


    fun filtrarPorNombre(query: String): List<Producto>{
        if (query.isBlank()) return listaProductos
        return listaProductos.filter{
            it.name.contains(query, ignoreCase = true)
        }
    }

    fun obtenerPorId(id: Int): Producto?{
        return listaProductos.find{it.id == id}
    }

}