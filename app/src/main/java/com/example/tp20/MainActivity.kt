// DocumentationTP.kt

// -----------------------------------------------------------------------------
// Exercice 1: Fonction additionner
// -----------------------------------------------------------------------------
/**
 * Calcule la somme de deux entiers.
 *
 * Cette fonction prend deux nombres entiers et retourne leur somme arithmétique.
 *
 * @param a Le premier entier à additionner.
 * @param b Le deuxième entier à additionner.
 * @return La somme des deux entiers (a + b).
 */
fun additionner(a: Int, b: Int): Int {
    return a + b
}

// -----------------------------------------------------------------------------
// Exercice 2: Classe Personne
// -----------------------------------------------------------------------------
/**
 * Représente une personne avec un nom et un âge.
 *
 * Cette classe est utilisée pour modéliser une entité humaine
 * dans le système.
 *
 * @property nom Le nom complet de la personne (type String).
 * @property age L'âge de la personne en années (type Int).
 * @constructor Crée une instance de Personne.
 */
class Personne(val nom: String, val age: Int) {
    // ...
}

// -----------------------------------------------------------------------------
// Exercice 3: Fonction saluer
// -----------------------------------------------------------------------------
/**
 * Génère un message de salutation personnalisé.
 *
 * Si aucun nom n'est fourni, la salutation est adressée à un "Inconnu".
 *
 * @param nom Le nom de la personne à saluer. Sa valeur par défaut est "Inconnu".
 * @return Un message de salutation (e.g., "Bonjour, [nom]!").
 */
fun saluer(nom: String = "Inconnu"): String {
    return "Bonjour, $nom!"
}

// -----------------------------------------------------------------------------
// Fonction main pour les tests
// -----------------------------------------------------------------------------
fun main() {
    // Test Exercice 1
    val resultatAdd = additionner(10, 5)
    println("Test Add: $resultatAdd")

    // Test Exercice 2
    val p = Personne("Nizar", 25)
    println("Test Personne: ${p.nom}, ${p.age}")

    // Test Exercice 3
    println("Test Saluer 1: ${saluer()}")
    println("Test Saluer 2: ${saluer("Dev Mobile")}")
}