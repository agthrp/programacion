/*Proyecto 20-clinicas
Define la siguiente jerarquía de clases para modelar diferentes tipos de clínicas médicas:
● La clase Medico tiene los atributos private nombre (String), especialidad
(String) y numeroColegiado (String). Incluye un constructor con todos los
atributos, sus getters y sobrescribe toString() usando String.format
devolviendo "Dr/Dra. [nombre] - [especialidad] - Colegiado:
[numeroColegiado]".
● La clase Prueba tiene los atributos private nombre (String), coste (double) y
duracionMinutos (int). Incluye un constructor con todos los atributos, sus getters
y sobrescribe toString() usando String.format devolviendo "[nombre] -
[coste]€ - [duracionMinutos] min".
● La clase abstracta Clinica tiene los atributos protected nombre (String),
direccion (String) y telefono (String), el atributo private presupuestoAnual
(double) y el atributo private medicos (List<Medico>). Incluye dos
constructores:
○ Un constructor completo con nombre, direccion, telefono y
presupuestoAnual, que inicialice la lista de médicos vacía.
○ Un constructor reducido con nombre, direccion y telefono, que inicialice
presupuestoAnual a 0.0 y la lista de médicos vacía.
Incluye getters para todos los atributos excepto la lista, el método
contratarMedico(Medico m), el método mostrarMedicos() que devuelve un
String con el nombre de la clínica y la información de cada médico, el método
buscarMedicoPorEspecialidad(String especialidad) que devuelve el primer
Medico con esa especialidad o null, sobrescribe toString() devolviendo "[nombre]
- [direccion] - [telefono]" y declara el método abstracto
calcularCosteOperativo().
Nota: los atributos nombre, direccion y telefono son protected porque las subclases
los usan directamente en sus métodos sobrescritos.
● La clase ClinicaGeneral hereda de Clinica y añade los atributos private
numeroConsultas (int) y atiende24Horas (boolean). Incluye dos constructores
equivalentes a los de Clinica añadiendo numeroConsultas y
atiende24Horas. Incluye sus getters, implementa calcularCosteOperativo()
devolviendo el presupuesto más 5000€ por consulta más 20000€ si atiende 24
horas, sobrescribe toString() usando super.toString() más " -
[numeroConsultas] consultas - 24h: [sí/no]" y añade el método
describirServicio() que devuelve un String usando el atributo protected
nombre directamente.
● La clase ClinicaEspecializada hereda de Clinica y añade los atributos
private especialidad (String) y pruebas (List<Prueba>), que es la
composición propia de esta subclase. Incluye dos constructores equivalentes a los
de Clinica añadiendo especialidad, que inicialicen la lista de pruebas vacía.
Incluye getter solo para especialidad, implementa
calcularCosteOperativo() devolviendo el presupuesto más 10000€ por prueba
disponible, sobrescribe toString() usando super.toString() más " -
Especialidad: [especialidad]", añade el método agregarPrueba(Prueba
p), el método mostrarPruebas() que devuelve un String con el nombre de la
clínica y la información de cada prueba usando el atributo protected nombre
directamente, el método buscarPruebaPorNombre(String nombre) que
devuelve la Prueba cuyo nombre coincida o null, y el método
calcularCosteTotalPruebas() que devuelve un double con el coste total de
todas las pruebas.
● La clase ClinicaDental hereda de Clinica y añade los atributos private
numeroSillones (int) y tieneOrtodoncia (boolean). Incluye dos constructores
equivalentes a los de Clinica añadiendo numeroSillones y
tieneOrtodoncia. Incluye sus getters, implementa
calcularCosteOperativo() devolviendo el presupuesto más 8000€ por sillón
más 15000€ si tiene ortodoncia, no sobrescribe toString() y añade el método
calcularCapacidadDiaria(int pacientesPorSillon) que devuelve un
String con la capacidad diaria usando el atributo protected nombre
directamente.
● La clase GrupoClinicas tiene los atributos private nombre (String) y clinicas
(List<Clinica>). Incluye un constructor con nombre que inicialice la lista vacía.
Incluye getter solo para nombre, el método agregarClinica(Clinica c), el
método mostrarClinicas(), el método calcularCosteOperativoTotal(), el
método buscarClinicaPorNombre(String nombre) que devuelve la Clinica
cuyo nombre coincida o null, el método
obtenerClinicasConPresupuestoSuperiorA(double cantidad) que
devuelve una List<Clinica>, y el método
mostrarResumenEspecializadas() que recorre la lista usando instanceof
para identificar las clínicas especializadas e imprime su especialidad y el coste total
de sus pruebas.
En la clase App:
● Crea un objeto GrupoClinicas con al menos dos clínicas de cada subclase.
● Muestra todas las clínicas con mostrarClinicas().
● Muestra el coste operativo total con calcularCosteOperativoTotal().
● Busca una clínica por nombre e imprime su información.
● Obtén las clínicas con presupuesto superior a una cantidad e imprime sus nombres.
● Llama a mostrarResumenEspecializadas() para ver el uso de instanceof
en acción.
● Usa casting explícito para acceder a métodos propios de las subclases desde una
variable de tipo Clinica.
● Crea objetos individuales de cada subclase y llama a sus métodos propios  */

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
    }
}
