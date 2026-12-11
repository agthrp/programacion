import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class Hospital {
    // Atributos
    private List<Paciente> pacientes;
    private List<Medico> medicos;
    private List<Urgencia> admisiones;
    private List<Urgencia> triajes;
    private List<Urgencia> esperas;
    private List<Urgencia> consultas;
    private List<Urgencia> altas;

    // constructor
    public Hospital() {
        this.pacientes = new ArrayList<>();
        this.medicos = new ArrayList<>();
        this.admisiones = new ArrayList<>();
        this.triajes = new ArrayList<>();
        this.esperas = new ArrayList<>();
        this.consultas = new ArrayList<>();
        this.altas = new ArrayList<>();
    }

    // inicializacion
    public void inicializar(List<Medico> listaMedicos) {
        this.pacientes.clear();
        this.medicos.clear();
        this.admisiones.clear();
        this.triajes.clear();
        this.esperas .clear();
        this.consultas.clear();
        this.altas.clear();
    }

    public void añadirMedico(Medico medico) {
        this.medicos.add(medico);
    }

    // buscamos paciente por nif (dni)
    public Paciente buscarPacientePorNif(String nif) {
        Paciente paciente = null;
        List<Paciente> encontrados = this.pacientes.stream().filter(p -> p.getNIF().equals(nif)).toList();
        if (encontrados.size() > 0) {
            paciente = encontrados.getFirst();
        }
        return paciente;
    }

    // buscamos medico por codigo
    public Medico buscarMedicoPorCodigo(String codigo) {
        Medico medico = null;
        List<Medico> encontrados = this.medicos.stream().filter(m -> m.getCodigo().equals(codigo)).toList();
        if (encontrados.size() > 0) {
            medico = encontrados.getFirst();
        }
        return medico;
    }

    // vemos si hay medicos disponibles
    public boolean existeMedicoDisponible(String codigo) {
        Medico medico = buscarMedicoPorCodigo(codigo);
        if(medico == null) {
            return false;
        }
        int enTriaje = this.triajes.stream().filter(u -> u.getMedicoTriaje().getCodigo().equals(codigo)).toList().size();
        int enConsulta = this.consultas.stream().filter(u -> u.getMedicoConsulta().getCodigo().equals(codigo)).toList().size();

        return enTriaje == 0 && enConsulta == 0;
    }

    // vemos si el paciente existe
    public boolean existePaciente(String nif) {
        return buscarPacientePorNif(nif) != null;
    }

    public void altaPaciente(String nif, String nombreCompleto, int añoNacimiento) {
        this.pacientes.add(new Paciente(nif, nombreCompleto, añoNacimiento));
    }

    public void pasoAdmision(String nif) {
        Paciente paciente = buscarPacientePorNif(nif);
        if (paciente != null) {
            this.admisiones.add(new Urgencia(paciente));
        }
    }

    // realizamos las cosas de paso triaje
    public boolean pasoTriajePosible() {
        return this.triajes.size() < 2 && this.admisiones.size() > 0;
    }

    public boolean pasoTriaje(String codigoMedico) {
        Medico medico = buscarMedicoPorCodigo(codigoMedico);
        if (medico != null && pasoTriajePosible() && existeMedicoDisponible(codigoMedico)) {
            Urgencia urgencia = this.admisiones.remove(0);
            urgencia.setMedicoTriaje(medico);
            this.triajes.add(urgencia);
            return true;
        }
        return false;
    }

    public boolean pasoEspera(int codigoUrgencia, String dolencia) {
        List<Urgencia> lista = this.triajes.stream().filter(u -> u.getCodigo() == (codigoUrgencia)).toList();
        Urgencia urgencia = lista.getFirst();
        urgencia.setDolencia(dolencia);
        this.triajes.remove(urgencia);
        this.esperas.add(urgencia);
        return true;
    }

    public boolean hayUrgenciasEnEspera() {
        return this.esperas.size() > 0;
    }

    // pasamos a consulta a la gente de urgencias
    public boolean pasoConsulta(String codigoMedico){
        Medico medico = buscarMedicoPorCodigo(codigoMedico);
        if(medico != null && hayUrgenciasEnEspera() && existeMedicoDisponible(codigoMedico)) {
            Urgencia urgenciaSeleccionada = null;

            // prioridad menores de 12
            int añoActual = Year.now().getValue();
            List<Urgencia> menores = this.esperas.stream().filter(u ->(añoActual - u.getPaciente().getEdad()) < 12).toList();

            if(menores.size() > 0) {
                urgenciaSeleccionada = menores.getFirst();
            } else {
                urgenciaSeleccionada = this.esperas.getFirst();
            }

            urgenciaSeleccionada.setMedicoConsulta(medico);
            this.esperas.remove(urgenciaSeleccionada);
            this.consultas.add(urgenciaSeleccionada);
            return true;
        }
        return false;
    }

    // damos el alta a los pacientes de urgencia
    public boolean pasoAlta(int codigoUrgencia, String diagnostico) {
        List<Urgencia> lista = this.consultas.stream().filter(u -> u.getCodigo() == (codigoUrgencia)).toList();
        if(lista.size() > 0) {
            Urgencia urgencia = lista.getFirst();
            urgencia.setDiagnostico(diagnostico);
            this.consultas.remove(urgencia);
            this.altas.add(urgencia);
            return true;
        }
        return false;
    }

    // hacemos el catalogo de los medicos
    public String catalogoMedicos() {
        String s = "\n---CATÁLOGO DE MÉDICOS---\n";
        for (Medico m : this.medicos) {
            s += m.info()+"\n";
        }
        return s;
    }

    // realizamos la informacion al completo
    public String info() {
        return String.format("Pacientes: %s - Medicos: %s - Admisiones: %s - Triajes: %s - Esperas: %s - Consultas: %s - Altas: %s", 
        this.pacientes, this.medicos, this.admisiones, this.triajes, this.esperas, this.consultas, this.altas);
    }
}
