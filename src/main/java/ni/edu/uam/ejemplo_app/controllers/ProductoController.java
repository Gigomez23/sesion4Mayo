package ni.edu.uam.ejemplo_app.controllers;


import ni.edu.uam.ejemplo_app.models.Producto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @PostMapping
    public Map<String, Object> calcularDescuento(@RequestBody Producto producto) {
        Map<String, Object> response = new HashMap<>();
        double precio = producto.getPrecio();
        double descuento = producto.getDescuento();
        double precioFinal = precio - (precio * descuento);
        response.put("nombre", producto.getNombre());
        response.put("codigo", producto.getCodigo());
        response.put("precioOriginal", precio);
        response.put("descuento", descuento);
        response.put("precioFinal", precioFinal);
        return response;
    }
}
