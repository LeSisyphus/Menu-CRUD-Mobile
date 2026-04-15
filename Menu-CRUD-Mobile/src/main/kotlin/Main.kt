import java.lang.IllegalArgumentException

class Mahasiswa(
    val nim: String,
    val tahunMasuk: Int,
    nama: String,
    prodi: String,
    ipk: Double
){
    init{
        require(!nama.any{it.isDigit()}) {"Nama tidak boleh ada angka"}
        require(!prodi.any{it.isDigit()}) {"Prodi tidak boleh ada angka"}
        require(!(ipk < 0 || ipk > 4.00)) {"IPK hanya boleh di skala 0.00 - 4.00"}
        require(nim.all{it.isDigit()}) {"NIM hanya boleh berisi angka"}
    }
   var nama: String = nama
       set(value){
           if (value.any{it.isDigit()}){
               println("Nama hanya boleh diisi huruf")
           } else{
               field = value
           }
       }

    var prodi: String = prodi
        set(value){
            if(value.any{it.isDigit()}){
                println("Program Studi hanya boleh diisi huruf")
            } else{
                field = value
            }
        }

    var ipk: Double = ipk
        set(value){
            if(value < 0.0 || value > 4.00){
                println("IPK tidak valid")
            } else{
                field = value
            }
        }

    fun toSnapshot(): MahasiswaSnapshot{
        return MahasiswaSnapshot(
            nama = this.nama,
            nim = this.nim,
            prodi = this.prodi,
            ipk = this.ipk,
            tahunMasuk = this.tahunMasuk
        )
    }
}

data class MahasiswaSnapshot(
    val nama: String,
    val nim: String,
    val prodi: String,
    val ipk: Double,
    val tahunMasuk: Int
)

val daftarMahasiswa = ArrayList<Mahasiswa>()

fun tambahMahasiswa() : Unit{
    print("Masukkan Nama            : ")
    val nama = readLine() ?: ""
    print("Masukkan NIM             : ")
    val nim = readLine() ?: ""
    print("Masukkan Program Studi   : ")
    val prodi = readLine() ?: ""
    print("Masukkan IPK             : ")
    val ipk = readLine()?.toDoubleOrNull() ?: 0.0
    print("Masukkan Tahun Masuk     : ")
    val tahunMasuk = readLine()?.toIntOrNull() ?: 0

    try {
        val mhs = Mahasiswa(
            nama = nama,
            ipk = ipk,
            tahunMasuk = tahunMasuk,
            prodi = prodi,
            nim = nim
        )
        daftarMahasiswa.add(mhs)
        println("Data berhasil ditambahkan")
    } catch(e : IllegalArgumentException){
        println("Data gagal ditambahkan: " + e.message)
    }
}

fun tampilkanMahasiswa(): Unit{
     if(daftarMahasiswa.isEmpty()){
         println("Data masih Kosong")
     } else {
         for (mhs in daftarMahasiswa){
             println("Nama: ${mhs.nama} | NIM: ${mhs.nim} | Prodi: ${mhs.prodi} | Tahun Masuk: ${mhs.tahunMasuk} | IPK: ${mhs.ipk}")
         }
     }
}

fun editMahasiswa(): Unit{
    if(daftarMahasiswa.isNotEmpty()){
        print("Masukkan NIM dari data yang mau anda ubah: ")
        val nimCari = readLine() ?: ""

        val mhs = daftarMahasiswa.find{it.nim == nimCari}

        if(mhs == null){
            println("Data tidak ditemukkan")
            return
        }

        print("Masukkan Nama Terbaru            : ")
        val namaBaru = readLine() ?: ""
        print("Masukkan IPK Terbaru             : ")
        val ipkBaru = readLine()?.toDoubleOrNull() ?: 0.0
        print("Masukkan Program Studi Terbaru   :")
        val prodiBaru = readLine() ?: ""

        mhs.nama = namaBaru
        mhs.ipk = ipkBaru
        mhs.prodi = prodiBaru
        println("Data berhasil diubah")
    } else{
        println("Data masih kosong")
        return
    }
}

fun hapusMahasiswa(): Unit{
    if(daftarMahasiswa.isNotEmpty()){
        print("Masukkan NIM dari data yang ingin dihapus: ")
        val nimHapus = readLine() ?: ""

        val mhs = daftarMahasiswa.find{it.nim == nimHapus}

        if(mhs == null){
            println("Data tidak ditemukan")
            return
        }

        daftarMahasiswa.remove(mhs)
        println("Data berhasil dihapus")
    } else{
        println("Data masih kosong")
        return
    }
}

fun tampilkanSatuMahasiswa(): Unit{
   if (daftarMahasiswa.isNotEmpty()){
       print("Masukkan NIM dari data yang ingin ditampilkan: ")
       val nimCari = readLine() ?: ""

       val mhs = daftarMahasiswa.find{it.nim == nimCari}

       if(mhs == null){
           println("Data tidak ditemukan")
           return
       }

       val snap = mhs.toSnapshot()
       println("Nama            : ${snap.nama}")
       println("NIM             : ${snap.nim}")
       println("IPK             : ${snap.ipk}")
       println("Tahun Masuk     : ${snap.tahunMasuk}")
       println("Program Studi   : ${snap.prodi}")

   }else{
       println("Data masih kosong")
       return
   }
}

fun tampilkanMenu(): Unit{
    println("== Menu CRUD Data Mahasiswa ==")
    println("1. Tambah Data")
    println("2. Edit Data")
    println("3. Hapus Data")
    println("4. Tampilkan Data")
    println("5. Tampilkan Semua Data")
    println("6. Keluar Menu")
    println("===============================")
}

fun main(){
    while (true){
        tampilkanMenu()
        print("Masukkan Pilihan: ")
        var pilihan = readLine()?.toIntOrNull()

        if (pilihan == null){
            println("Masukkan input yang valid")
            continue
        }

        when(pilihan){
            1 -> tambahMahasiswa()
            2 -> editMahasiswa()
            3 -> hapusMahasiswa()
            4 -> tampilkanSatuMahasiswa()
            5 -> tampilkanMahasiswa()
            6 -> return
            else -> println("Pilihan tidak valid")
        }
    }
}