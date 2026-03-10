//NAMA : DATU REKSA HAMZA PUTRA
//NIM : F1D02310045


data class Mahasiswa( //class data kosong yang dapat diisi dengan variable
    val nama: String,
    val nim: String,
    val mataKuliah: String,
    val nilai: Int
)

fun main() { // fungsi utama
    println("+===============DATA MAHASISWA===============+")

    val data_mahasiswa = listOf( //list isi dari class data yang tadi kosong
        Mahasiswa("Datu","F1D001","Mobile", 90),
        Mahasiswa("Reksa","F1D002","Mobile", 88),
        Mahasiswa("Hamza","F1D003","Mobile", 97),
        Mahasiswa("Putra","F1D004","Mobile", 68),
        Mahasiswa("Sigon","F1D005","Mobile", 75),
        Mahasiswa("BangRek","F1D006","Mobile", 90),
        Mahasiswa("Gondrong","F1D007","Mobile", 60),
        Mahasiswa("Planatic","F1D008","Mobile", 85),
        Mahasiswa("RekRek","F1D009","Mobile", 78),
        Mahasiswa("Sa","F1D010","Mobile", 57),
        Mahasiswa("Eren","F1D011","Mobile", 91),
        Mahasiswa("BangCO","F1D012","Mobile", 66)
    )
    data_mahasiswa.forEach{
        println("%-10s %-15s %-10s %d".format(it.nama, it.nim, it.mataKuliah, it.nilai)) //.forEach digunakan agar memanggil data secara berurutan dari data yg diinput
    }

    val total_mahasiswa = data_mahasiswa.size   // .size dogunakan untuk menghitung jumlah data yg ada
    val ratarata_nilai = data_mahasiswa.map {it.nilai}.average() //.map digunakan untuk membuat pengelompokan tertentu baru kemudian {it.nilai} yaitu mengambil sebuah nilai dari data mahasiswa kemudian .average untuk menghitung rata rata
    val nilai_tertinggi = data_mahasiswa.maxByOrNull {it.nilai} //.maxByOrNull digunakan untuk menampilkan nilai tertinggi 
    val nilai_terendah = data_mahasiswa.minByOrNull {it.nilai} // .minByorNull digunakan untuk menampilkan nilai terendah
    println("+===============STATISTIK===============+")
    println("Total Mahasiswa : $total_mahasiswa")
    println("Rata-Rata Nilai : $ratarata_nilai")
    println("Nilai Tertinggi : ${nilai_tertinggi?.nilai} (${nilai_tertinggi?.nama})")
    println("Nilai terendah  : ${nilai_terendah?.nilai} (${nilai_terendah?.nama})")

    println("+===============URUTAN PESERTA===============+")
    val urutan_asc = data_mahasiswa.sortedBy {it.nilai}
    val urutan_dec = data_mahasiswa.sortedByDescending {it.nilai}
    
        println("Urutan Ascending : ")
    urutan_asc.forEach{ // menampilkan urutan ascending dengan .forEach agar otomatis print data sampai akhir
        println("%-10s %-15s %d".format(it.nim, it.nama, it.nilai)) //it. untuk mengambil data dari variabell uruutan_asc
    }
    println("Urutan descending : ")
    urutan_dec.forEach{
        println("%-10s %-15s %d".format(it.nim, it.nama, it.nilai))//it. untuk mengambil data dari variabell urutan_dec
    }

    println("+===============BERDASARKAN GRADE===============+")
    fun grade (nilai: Int): String{ //sebuah fugsi untuk membuat sebuah nilai memiliki grade berdasarkan range tertentu
        return when (nilai){
        in 85..100 -> "A"
        in 75..84 -> "B"
        in 65..74 -> "C"
        in 59..64 -> "D"
        else -> "E"
        }
    }

    var grupPerGrade = data_mahasiswa.groupBy {grade(it.nilai)}.toSortedMap()//.toSortredMap digunakan untuk mengelompokkan mahasiswa berdasarkan grade
    //dan .groupBy digunakan untuk membaca nilai mahasiswa kemudian mengambil nilainya lalu mengubah nilai menjadi grade dengan function grade()
    println("Urutan grup berdasarkan grade : ")

    grupPerGrade.forEach { (grade, daftarMahasiswa) -> //untuk looping setiap kelompok grade
    println("Grade $grade")

    daftarMahasiswa.forEach {
        println("%-10s %-15s %d".format(it.nim, it.nama, it.nilai)) //memberikan outpun sesuai format setelah pengelompokan grade
    }
    }
    println("+=======JUMLAH MAHASISWA PER GRADE=======+")
    grupPerGrade.forEach { (grade, daftar) -> //looping setiap grup dari grade 
    println("Grade $grade : ${daftar.size} mahasiswa") //dan mengambil jumlahnya dengan .size 
    }
    println("+===============MAHASISWA LULUS===============+")
    val mhs_lulus = data_mahasiswa.filter {it.nilai >= 70}//variabel untuk menentukan mahasiswa lulus atau gagal dengan .filter
    val mhs_gagal = data_mahasiswa.filter {it.nilai < 70}// 

    mhs_lulus.forEach{// untuk print mahasiswa lulus
        val g = grade(it.nilai) // dibuatkan variabel baru agar bisa dimasukkan kedalam format output
        println("%-10s %-15s %-10d %s".format(it.nim, it.nama, it.nilai, g))
    }
    println("+===============MAHASISWA GAGAL===============+")
    mhs_gagal.forEach{// sama kaya mahasiswa lulus
        val g = grade(it.nilai)
        println("%-10s %-15s %-10d %s".format(it.nim, it.nama, it.nilai, g))
    }
    
    println("+=====PENCARIAN MAHASISWA=====+")

    print("Masukkan nama yang dicari: ")
    val cari = readLine()!!.lowercase() //untuk menerima input dari user, !! berfungsi untuk memastikan bahwa data ada
                                        //.lovercase berguna untuk mengubah input pengguna menjadi lower case 
    val hasil = data_mahasiswa.filter {// tujuan diubah ke lower case agar hasil pencarian tidak perlu case sensitive
    it.nama.lowercase().contains(cari)
    }

    if (hasil.isEmpty()) {// memberikan output hasil pencarian 
    println("Mahasiswa tidak ditemukan") //jika pencarian tidak ditemukan 
    } else { // dan jika pencarian ada maka akan memberikan output sesuai format
    println("%-10s %-15s %-10s %-5s".format("NIM","Nama","Nilai","Grade"))

    hasil.forEach {//memberikan beberapa hasil pencarian (jika ada kemiripan nama cth. rekrek dan reksa)
        println("%-10s %-15s %-10d %-5s".format(it.nim, it.nama, it.nilai, grade(it.nilai)))
    }
}
}

