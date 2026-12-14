import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    try {
      String archivo;
      String tipo;

      if (args.length >= 2) {
        archivo = args[0];
        tipo = args[1].trim().toLowerCase();
      } else if (args.length == 1) {
        archivo = args[0];
        tipo = detectarTipoPorExtension(archivo);
      } else {
        System.out.print("Archivo a leer [Enter para Datos.txt]: ");
        String entradaArchivo = scanner.nextLine().trim();
        archivo = entradaArchivo.isEmpty() ? "Datos.txt" : entradaArchivo;

        System.out.print("Tipo de dato (txt / json) [Enter para txt]: ");
        String entradaTipo = scanner.nextLine().trim().toLowerCase();
        tipo = entradaTipo.isEmpty() ? "txt" : entradaTipo;
      }

      ValidadorMedicina validador = new ValidadorMedicina();
      LectorArchivo lector = crearLector(tipo, validador);
      List<Medicina> medicinas = lector.leer(archivo);

      SelectorSalida selector = new SelectorSalida();
      CanalSalida salida = selector.preguntar(scanner);
      salida.emitir(medicinas);

      System.out.println("Proceso completado. Total de medicinas: " + medicinas.size());
    } catch (IllegalArgumentException e) {
      System.out.println("Error de validacion o formato: " + e.getMessage());
    } catch (IOException e) {
      System.out.println("Error de archivo: " + e.getMessage());
    } catch (Exception e) {
      System.out.println("Error inesperado: " + e.getMessage());
    } finally {
      scanner.close();
    }
  }

  private static String detectarTipoPorExtension(String archivo) {
    if (archivo.toLowerCase().endsWith(".json")) {
      return "json";
    }
    return "txt";
  }

  private static LectorArchivo crearLector(String tipo, ValidadorMedicina validador) {
    return switch (tipo) {
      case "txt" -> new LectorTxt(validador);
      case "json" -> new LectorJson(validador);
      default -> throw new IllegalArgumentException("Tipo no soportado: " + tipo);
    };
  }

  // --- Validación y excepciones ---
  static class ValidadorMedicina {
    void validar(Medicina m) {
      if (m == null) {
        throw new IllegalArgumentException("El registro de medicina es nulo.");
      }
      if (m.getCodigo() == null || m.getCodigo().isBlank()) {
        throw new IllegalArgumentException("El codigo no puede estar vacio.");
      }
      if (m.getNombre() == null || m.getNombre().isBlank()) {
        throw new IllegalArgumentException("El nombre es obligatorio en codigo " + m.getCodigo());
      }
      if (m.getLaboratorio() == null || m.getLaboratorio().isBlank()) {
        throw new IllegalArgumentException("El laboratorio es obligatorio en " + m.getNombre());
      }
      if (m.getCantidad() <= 0) {
        throw new IllegalArgumentException("La cantidad debe ser mayor que 0 en " + m.getNombre());
      }
      if (m.getPrecio() < 0) {
        throw new IllegalArgumentException("El precio no puede ser negativo en " + m.getNombre());
      }
    }
  }

  // --- Lectura ---
  interface LectorArchivo {
    List<Medicina> leer(String rutaArchivo) throws IOException;
  }

  static class LectorTxt implements LectorArchivo {
    private final ValidadorMedicina validador;

    LectorTxt(ValidadorMedicina validador) {
      this.validador = validador;
    }

    @Override
    public List<Medicina> leer(String rutaArchivo) throws IOException {
      List<String> lineas = Files.readAllLines(Path.of(rutaArchivo), StandardCharsets.UTF_8);
      List<Medicina> lista = new ArrayList<>();

      for (int i = 0; i < lineas.size(); i++) {
        String linea = lineas.get(i).trim();
        if (linea.isEmpty()) continue;

        String[] partes = linea.split(",");
        if (partes.length != 5) {
          throw new IllegalArgumentException(
              "Linea " + (i + 1) + " invalida: se esperan 5 valores separados por coma.");
        }

        try {
          String codigo = limpiarTexto(partes[0]);
          String nombre = limpiarTexto(partes[1]);
          String laboratorio = limpiarTexto(partes[2]);
          int cantidad = Integer.parseInt(partes[3].trim());
          double precio = Double.parseDouble(partes[4].trim());

          Medicina m = new Medicina(codigo, nombre, laboratorio, cantidad, precio);
          validador.validar(m);
          lista.add(m);
        } catch (NumberFormatException e) {
          throw new IllegalArgumentException("Cantidad o precio invalido en linea " + (i + 1), e);
        }
      }
      return lista;
    }

    private String limpiarTexto(String valor) {
      String limpio = valor.trim();
      if (limpio.startsWith("\"") && limpio.endsWith("\"") && limpio.length() >= 2) {
        limpio = limpio.substring(1, limpio.length() - 1);
      }
      return limpio.trim();
    }
  }

  static class LectorJson implements LectorArchivo {
    private final ValidadorMedicina validador;
    private final Gson gson = new Gson();

    LectorJson(ValidadorMedicina validador) {
      this.validador = validador;
    }

    @Override
    public List<Medicina> leer(String rutaArchivo) throws IOException {
      String contenido = Files.readString(Path.of(rutaArchivo), StandardCharsets.UTF_8);
      Type tipoLista = new TypeToken<List<Medicina>>() {}.getType();

      try {
        List<Medicina> lista = gson.fromJson(contenido, tipoLista);
        if (lista == null) {
          return Collections.emptyList();
        }
        for (Medicina m : lista) {
          validador.validar(m);
        }
        return lista;
      } catch (JsonSyntaxException e) {
        throw new IllegalArgumentException("JSON mal formado en " + rutaArchivo, e);
      }
    }
  }

  // --- Selección y canales de salida ---
  static class SelectorSalida {
    CanalSalida preguntar(Scanner scanner) {
      System.out.print("Medio de salida (consola / log / html): ");
      String opcion = scanner.nextLine().trim().toLowerCase();

      return switch (opcion) {
        case "consola" -> new SalidaConsola();
        case "log" -> new SalidaLog("medicinas.log");
        case "html" -> new SalidaHtml("medicinas.html");
        default -> throw new IllegalArgumentException("Medio de salida no valido: " + opcion);
      };
    }
  }

  interface CanalSalida {
    void emitir(List<Medicina> medicinas) throws IOException;
  }

  static class SalidaConsola implements CanalSalida {
    @Override
    public void emitir(List<Medicina> medicinas) {
      for (Medicina m : medicinas) {
        System.out.println(
            m.getCodigo() + " | " + m.getNombre() + " | " + m.getLaboratorio() +
            " | Cant: " + m.getCantidad() + " | $" + m.getPrecio());
      }
    }
  }

  static class SalidaLog implements CanalSalida {
    private final String archivo;

    SalidaLog(String archivo) {
      this.archivo = archivo;
    }

    @Override
    public void emitir(List<Medicina> medicinas) throws IOException {
      List<String> lineas = new ArrayList<>();
      for (Medicina m : medicinas) {
        lineas.add(
            m.getCodigo() + " - " + m.getNombre() + " - " + m.getLaboratorio() +
            " - cant=" + m.getCantidad() + " - precio=" + m.getPrecio());
      }
      Files.write(Path.of(archivo), lineas, StandardCharsets.UTF_8);
    }
  }

  static class SalidaHtml implements CanalSalida {
    private final String archivo;

    SalidaHtml(String archivo) {
      this.archivo = archivo;
    }

    @Override
    public void emitir(List<Medicina> medicinas) throws IOException {
      StringBuilder sb = new StringBuilder();
      sb.append("<!DOCTYPE html><html><head><meta charset=\"UTF-8\"><title>Medicinas</title></head><body>");
      sb.append("<table border=\"1\"><tr><th>Codigo</th><th>Nombre</th><th>Laboratorio</th><th>Cantidad</th><th>Precio</th></tr>");

      for (Medicina m : medicinas) {
        sb.append("<tr>")
            .append("<td>").append(escapar(m.getCodigo())).append("</td>")
            .append("<td>").append(escapar(m.getNombre())).append("</td>")
            .append("<td>").append(escapar(m.getLaboratorio())).append("</td>")
            .append("<td>").append(m.getCantidad()).append("</td>")
            .append("<td>$").append(m.getPrecio()).append("</td>")
            .append("</tr>");
      }

      sb.append("</table></body></html>");
      Files.writeString(Path.of(archivo), sb.toString(), StandardCharsets.UTF_8);
    }

    private String escapar(String texto) {
      if (texto == null) return "";
      return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
  }
}