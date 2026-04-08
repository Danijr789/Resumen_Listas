import java.text.Collator;
import java.util.*;

public class Resumen {


    public class Persona implements Comparable<Persona> {


        // Atributos de la clase
        // protected significa que pueden usarse en la propia clase,
        // en clases del mismo paquete y en clases hijas (herencia).
        protected String nombre;
        protected int edad;


        @Override
        public boolean equals(Object obj) {
            // equals sirve para decidir si dos objetos son "iguales" a nivel lógico.

            // Primero comprobamos que el objeto recibido sea de tipo Persona.
            // Si lo es, lo guardamos en la variable p.
            if (obj instanceof Persona p) {

                // Aquí decimos que dos personas son iguales
                // si tienen el mismo nombre.
                // OJO: aquí estamos comparando la edad también.
                return this.nombre.equals(p.nombre) && this.edad==p.edad;
            }

            // Si el objeto no es una Persona, devolvemos false.
            return false;
        }

        @Override
        public int hashCode() {
            // hashCode devuelve un número asociado al objeto.
            // Es muy importante para HashSet, HashMap, etc.

            // Como en equals estamos comparando por nombre y edad,
            // aquí también usamos nombre y edad, nombre con equals ya que es un String y edad con == ya que es un int.
            // Esto está bien, porque:
            // si dos objetos son iguales según equals,
            // deben tener el mismo hashCode.
            return (this.nombre + this.edad).hashCode();
        }

        @Override
        public int compareTo(Persona o) {

            //Esto se utiliza porque implementamos la clase Comparable
            // compareTo define el orden natural de los objetos Persona.
            // Aquí se ordenan por edad.

            // Si this.edad < o.edad -> devuelve negativo
            // Si this.edad == o.edad -> devuelve 0
            // Si this.edad > o.edad -> devuelve positivo

            // OJO:
            // this.edad - o.edad funciona, pero a veces se prefiere:
            // Integer.compare(this.edad, o.edad)
            // porque es más seguro y más claro.
            return Integer.compare(this.edad,o.edad);
        }

        Comparator<Persona> comp = new Comparator<Persona>() {
            public int compare(Persona a, Persona b) {
                // Este Comparator sirve para ordenar personas por nombre,
                // en vez de por edad como hace compareTo.

                // O sea:
                // - compareTo -> orden natural por edad
                // - comp.compare(...) -> orden alternativo por nombre
                return a.nombre.compareTo(b.nombre);
            }
        };

        public int compare(String o1, String o2) {
            // Este méetodo compara dos Strings usando Collator,
            // que sirve para comparar textos teniendo en cuenta idioma,
            // tildes, mayúsculas, etc.

            // Aquí se crea un comparador para español de España.
            Collator col = Collator.getInstance(new Locale("es", "ES"));

            // PRIMARY hace que la comparación sea más flexible.
            // Por ejemplo, suele ignorar diferencias de tildes y mayúsculas
            // en ciertos casos.
            col.setStrength(Collator.PRIMARY);

            // Compara o1 y o2 con reglas del idioma.
            return col.compare(o1, o2);
        }
    }
    public static void main(String[] args) {
        HashSet<String> persona=new HashSet<>();

        persona.add("Ramon");
        persona.add("Pedro");
        persona.add("Ramoncin");

        persona.remove("Ramoncin");


        Iterator<String> it = persona.iterator();
        while (it.hasNext()){
            String a = it.next();
            if ( a.equals("Ramoncin")){
                it.remove();
            }
        }

        /// =========================
        /// 1) LISTAS
        /// =========================

        // ArrayList:
        // - Permite duplicados
        // - Mantiene el orden de inserción
        // - Implementa List
        // - Muy útil cuando necesitas acceder rápido por índice: get(i)
        // - Es la clase fundamental para representar colecciones de datos
        // - Tiene los métodos de Collection y List
        ArrayList<String> list = new ArrayList<>();

        // LinkedList:
        // - Permite duplicados
        // - Mantiene el orden de inserción
        // - Implementa List, Queue y Deque
        // - Muy útil para trabajar como cola o pila
        // - Ideal cuando se accede mucho al principio y al final
        LinkedList<String> list1 = new LinkedList<>();


        /// =========================
        /// 2) CONJUNTOS (SET)
        /// =========================

        // HashSet:
        // - NO permite duplicados
        // - NO garantiza orden
        // - Implementa Set
        // - Muy útil cuando quieres elementos únicos y búsquedas rápidas
        // - Detecta duplicados usando equals() y hashCode()
        HashSet<String> set = new HashSet<>();

        // LinkedHashSet:
        // - NO permite duplicados
        // - Mantiene el orden de inserción
        // - Implementa Set
        // - Útil cuando quieres elementos únicos PERO conservando el orden en que se añadieron
        // - También usa equals() y hashCode() para detectar duplicados
        LinkedHashSet<String> set1 = new LinkedHashSet<>();

        // TreeSet:
        // - NO permite duplicados
        // - Mantiene los elementos ordenados
        // - Implementa SortedSet y NavigableSet
        // - Útil cuando quieres elementos únicos y además ordenados
        // - Usa el orden natural (Comparable) o un Comparator
        TreeSet<String> treeSet = new TreeSet<>();

        /// =========================
        /// 3) MÉTODOS COMUNES DE COLLECTION
        /// =========================

        list.add("A");          // Añade un elemento
        list.addAll(set);
        list.remove("B");       // Elimina por valor (si existe)
        list.size();             // Devuelve el tamaño actual
        set1.clear();           // Borra todos los elementos
        treeSet.iterator();     // Devuelve un Iterator para recorrer la colección
        list.contains("A");     // Devuelve true si contiene ese elemento
        list.isEmpty();         // Devuelve true si está vacía


        /// =========================
        /// 4) MÉTODOS PROPIOS DE LIST
        /// =========================

        list.get(0);            // Devuelve el elemento de esa posición
        list1.set(0, "A");      // Sustituye el elemento de esa posición
        list.indexOf("A");      // Devuelve la posición de la primera aparición
        list.add(1, "B");       // Inserta en una posición concreta
        list.remove(0);         // Elimina por índice
        list.lastIndexOf("A");  // Última posición donde aparece


        /// =========================
        /// 5) MÉTODOS TÍPICOS DE LINKEDLIST
        /// =========================

        list1.addFirst("A");    // Añade al principio
        list1.addLast("C");     // Añade al final

        list1.getFirst();       // Devuelve el primero
        list1.getLast();        // Devuelve el último

        list1.poll();           // Devuelve y elimina el primero
        list1.pollFirst();      // Igual que poll()
        list1.pollLast();       // Devuelve y elimina el último

        list1.push("S");        // Mete al principio (uso como pila)
        list1.pop();            // Saca y elimina el primero (uso como pila)


        /// =========================
        /// 6) MÉTODOS DE TREESET / SORTEDSET
        /// =========================

        treeSet.first();              // Elemento más pequeño
        treeSet.last();               // Elemento más grande

        treeSet.subSet("A", "D");     // Elementos desde "A" hasta antes de "D"
        treeSet.headSet("M");         // Elementos menores que "M"
        treeSet.tailSet("M");         // Elementos mayores o iguales que "M"

        treeSet.higher("B");          // Siguiente elemento mayor que "B"
        treeSet.lower("B");           // Elemento inmediatamente menor que "B"
        treeSet.ceiling("B");         // Mayor o igual que "B"
        treeSet.floor("B");           // Menor o igual que "B"

        treeSet.pollFirst();          // Devuelve y elimina el primero
        treeSet.pollLast();           // Devuelve y elimina el último
    }
}