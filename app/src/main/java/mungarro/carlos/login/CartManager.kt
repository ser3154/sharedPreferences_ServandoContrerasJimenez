package mungarro.carlos.login

import android.content.Context
import android.content.SharedPreferences

class CartManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("cart_prefs", Context.MODE_PRIVATE)

    fun agregarProducto(productoId: Int){
        val carrito = obtenerCarritoMap().toMutableMap()
        carrito[productoId] = (carrito[productoId] ?: 0) + 1
        guardarCarritoMap(carrito)
    }

    fun eliminarProducto(productoId: Int){
        val carrito = obtenerCarritoMap().toMutableMap()
        val cantidad = carrito[productoId] ?: 0
        if (cantidad <= 1){
            carrito.remove(productoId)
        }else{
            carrito[productoId] = cantidad - 1
        }
        guardarCarritoMap(carrito)
    }

    fun obtenerCarrito(): List<Pair<Producto, Int>>{
        val carritoMap = obtenerCarritoMap()
        return carritoMap.mapNotNull {(id, cantidad) ->
            ProductRepository.obtenerPorId(id)?.let {producto ->
                Pair(producto, cantidad)
            }
        }
    }

    fun obtenerTotal(): Double{
        return obtenerCarrito().sumOf { (producto, cantidad) ->
            producto.precio * cantidad
        }
    }

    fun obtenerCantidadTotal(): Int{
        return obtenerCarritoMap().values.sum()
    }

    fun vaciarCarrito(){
        prefs.edit().remove("carrito").apply()
    }

    private fun obtenerCarritoMap(): Map<Int, Int>{
        val raw = prefs.getString("carrito", "") ?: ""
        if (raw.isBlank()) return emptyMap()
        return raw.split(",").mapNotNull { entry ->
            val parts = entry.split(":")
            if (parts.size == 2){
                val id = parts[0].toIntOrNull()
                val cantidad = parts[1].toIntOrNull()
                if (id != null && cantidad != null) id to cantidad else null
            }else null
        }.toMap()
    }

    private fun guardarCarritoMap(map: Map<Int, Int>){
        val raw = map.entries.joinToString(","){"${it.key}:${it.value}"}
        prefs.edit().putString("carrito", raw).apply()
    }
}