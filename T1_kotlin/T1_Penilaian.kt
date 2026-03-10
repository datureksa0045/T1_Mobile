//NAMA : DATU REKSA HAMZA PUTRA
//NIM : F1D02310045

fun main(){ //fungsi utama 
    println("+===SISTEM PENILAIAN===+")
    print("Masukkan Nama: ")
    val nama = readLine() //readline untuk membaca =input dari keyboard pengguna

    print("Masukkan Nilai UTS : ")
    val nilai_uts = readLine()!!.toDouble() // dijadikan ke typedata double dengan .toDouble karna readline membaca String

    print("Masukkan Nilai UAS : ")
    val nilai_uas = readLine()!!.toDouble()

    print("Masukkan Nilai Tugas : ")
    val nilai_tugas = readLine()!!.toDouble()

    println("+=====HASIL AKHIR=====+")
    val nilai_akhir = ((nilai_uts * 0.3) + (nilai_uas * 0.4) + (nilai_tugas * 0.3)) //rumus untuk memasukkan nilai akhir
    println("Nama       : $nama")
    println("Nilai UTS  : $nilai_uts (Bobot 30%)")
    println("Nilai UAS  : $nilai_uas (Bobot 40%)")
    println("Nilai Tugas: $nilai_tugas (Bobot 30%)")

    println("------------------------------------")
    println("Nilai Akhir: $nilai_akhir")
    val grade = when (nilai_akhir.toInt()){ //digunakan when dan didalamnya terdapat range agar saat nilai berada di antara 85-100 maka akan mendapat grade A
        in 85..100 -> "A"
        in 75..84 -> "B"
        in 65..74 -> "C"
        else -> "D"
    }

    val keterangan = when (grade){ //sama seperti when sebelumnya
        "A" -> "Sangat Baik"
        "B" -> "Baik"
        "C" -> "Cukup"
        "D" -> "Belajar lagi dek dek"
        else -> "gak tau lagi"
    }

    val status = when (nilai_akhir.toInt()){ //.toInt digunakan karna nilai akhir sebelumnya merupakan variable double dan sekarang diubahh menjadi integer
        in 61..100 -> "LULUS" // jika nilai akhir diantara 61 sampai 100 berarti dinyatakan lulus
        else -> "TIDAK LULUS" // jika tidak dalam range itu maka dinyatakan gagal
    }

    
    println("Grade      : $grade")
    println("Keterangan : $keterangan")
    println("Status     : $status")

    if(status > "60"){ //utnuk print ucapan selamat aja sih 
        println("SELAMAT!! ANDA DINYATAKAN LULUS")
    }else{
        println("ANDA DINYATAKAN TIDAK LULUS, JANGAN BERKECIL HATI")
    }
    
}