import kotlin.random.Random

fun main() {
    println("=== DEMO PROGRAM KOTLIN ===")
    
    // Demo game tebak angka
    demoGameTebakAngka()
    
    println("\n" + "=".repeat(30))
    
    // Tampilkan emoji
    tampilkanEmoji()
}

fun demoGameTebakAngka() {
    println("\n--- Demo Game Tebak Angka ---")
    val angkaRahasia = Random.nextInt(1, 101)
    println("Angka rahasia: $angkaRahasia")
    
    // Simulasi beberapa tebakan
    val tebakanContoh = listOf(50, 30, 40, 45, 43)
    var jumlahTebakan = 0
    
    for (tebakan in tebakanContoh) {
        jumlahTebakan++
        println("\nTebakan #$jumlahTebakan: $tebakan")
        
        when {
            tebakan < angkaRahasia -> println("Hasil: Terlalu kecil!")
            tebakan > angkaRahasia -> println("Hasil: Terlalu besar!")
            else -> {
                println("Hasil: BENAR!")
                println("Ditemukan dalam $jumlahTebakan percobaan")
                return
            }
        }
    }
}

fun tampilkanEmoji() {
    println("--- Emoji Kotlin ---")
    val kotlinEmoji = "🙂"
    println("Emoji Kotlin: $kotlinEmoji")
    println("\n🎉 Selamat! Anda telah menjalankan program Kotlin! 🎉")
}
