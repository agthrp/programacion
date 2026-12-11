public class Perro extends Animal {
        private String raza;

        public Perro (String nombre, String especie, int edad, String raza) {
            super(nombre, especie, edad);
            this.raza = raza;
        }

        public String getRaza() {
            return this.raza;
        }

        public String buscarPelota() {
            return String.format("%s está buscando la pelora...", getNombre());
        }
}
