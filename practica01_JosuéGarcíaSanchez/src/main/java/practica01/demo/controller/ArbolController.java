package practica01.demo.controller;

import practica01.demo.domain.Arbol;
import practica01.demo.service.ArbolService;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/arbol")
public class ArbolController {

    @Autowired
    private ArbolService arbolService;

    @Value("${app.upload.dir:src/main/resources/static/img/arbol}")
    private String uploadDir;

    @GetMapping("/listado")
    public String listado(Model model) {
        var lista = arbolService.getArboles();
        model.addAttribute("arboles", lista);
        model.addAttribute("totalArboles", lista.size());
        return "arbol/listado";
    }

    @GetMapping("/nuevo")
    public String arbolNuevo(Arbol arbol) {
        return "arbol/modifica";
    }

    @PostMapping("/guardar")
    public String guardar(Arbol arbol,
            @RequestParam("archivoImagen") MultipartFile archivoImagen,
            RedirectAttributes redirectAttributes) {

        if (archivoImagen != null && !archivoImagen.isEmpty()) {
            try {
                File carpeta = new File(uploadDir);
                if (!carpeta.exists()) {
                    carpeta.mkdirs();
                }

                String nombreOriginal = StringUtils.cleanPath(archivoImagen.getOriginalFilename());
                String nombreFinal = System.currentTimeMillis() + "_" + nombreOriginal;

                Path rutaFinal = Paths.get(uploadDir, nombreFinal);
                Files.write(rutaFinal, archivoImagen.getBytes());

                arbol.setRutaImagen("/img/arbol/" + nombreFinal);

            } catch (IOException e) {
                redirectAttributes.addFlashAttribute("error", "Error al guardar la imagen: " + e.getMessage());
                return "redirect:/arbol/listado";
            }
        }

        if (arbol.getIdArbol() == null) {
            arbol.setActivo(true);
        }

        arbolService.save(arbol);
        redirectAttributes.addFlashAttribute("exito", "Registro guardado correctamente");
        return "redirect:/arbol/listado";
    }

    @GetMapping("/modificar/{idArbol}")
    public String modificar(Arbol arbol, Model model) {
        arbol = arbolService.getArbol(arbol);
        model.addAttribute("arbol", arbol);
        return "arbol/modifica";
    }

    @GetMapping("/eliminar/{idArbol}")
    public String eliminar(Arbol arbol, RedirectAttributes redirectAttributes) {

        Arbol arbolDB = arbolService.getArbol(arbol);
        if (arbolDB != null && arbolDB.getRutaImagen() != null && !arbolDB.getRutaImagen().isBlank()) {
            try {
                String nombreArchivo = arbolDB.getRutaImagen().replace("/img/arbol/", "");
                Path path = Paths.get(uploadDir, nombreArchivo);
                Files.deleteIfExists(path);
            } catch (IOException e) {
                redirectAttributes.addFlashAttribute("error",
                        "Se eliminó el registro, pero no se pudo borrar la imagen: " + e.getMessage());
            }
        }

        arbolService.delete(arbol);
        redirectAttributes.addFlashAttribute("exito", "Registro eliminado correctamente");
        return "redirect:/arbol/listado";
    }
}
