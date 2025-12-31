package com.beyzaatilgan.calisanlarprojesi

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        /*
        1) Çalışanlar sınıfı oluşturulacak.
        2) çalışanların isim,maaş,departman,yaş bilgilerini tutacağız.
        3) örnek 10 tane çalışan oluşturup,bir listede bu çalışanlar toplanacak.
        4) isim bilgileri sadece okunabilir olacak,calisan.isim = "kjhf" değişiklik yapılamayacak.
        5) maaş bilgileri okunabilir de olmayacak, yazılabilir de olmayacak, sadece maasGoster denilen bir fonksiyonla okunabilecek.
        bu fonksiyon içerisine aldığı objenin maaşını gösterecek.
        6) mainactivity içerisinde yaşı otuzdan büyük olan ve departmanı yazılım olan kişilerin maaşlarını tutan bir liste yapınız.
        7) mainactivity içerisinde yaşı 25den küçük olan kişilerin sadeceisimlerini tutan bir liste yapmanız yeterli olur.

         */

        val calisan1 = Calisanlar("Atıl",300,"yazılım",35)
        val calisan2 = Calisanlar("Beyza",200,"yazılım",23)
        val calisan3 = Calisanlar("Melike",200,"hukuk",24)
        val calisan4 = Calisanlar("Bahadır",100,"pazarlama",40)
        val calisan5 = Calisanlar("Yusuf",150,"pazarlama",25)
        val calisan6 = Calisanlar("İlker",150,"teknik",36)
        val calisan7 = Calisanlar("Fahri",400,"yönetim",38)
        val calisan8 = Calisanlar("Büşra",500,"eğlence",20)
        val calisan9 = Calisanlar("Ali",300,"tarih",30)
        val calisan10 = Calisanlar("Narin",1000,"ev",39)

        val calisanlarListesi = arrayListOf<Calisanlar>(calisan1,calisan2,calisan3,calisan4,calisan5,calisan6,calisan7,calisan8,calisan9,calisan10)

        /*val liste1 = mutableListOf<Int>()
        for (it in calisanlarListesi){
            if(it.yas > 30 && it.departman == "yazılım"){
                liste1.add(it.maas)
            }
        }*/

        val liste1 = arrayListOf(calisanlarListesi.filter { it.yas > 30 && it.departman == "yazılım" }.map { it.maasGoster() })
        println(liste1)

        val liste2 = arrayListOf(calisanlarListesi.filter { it.yas < 25 }.map { it.isim })
        println(liste2)

        //calisan9.isim = "hakan" var ile tanımladığım için değiştiremem.
        println(calisan1.isim)//okunabiliyor.




    }

}