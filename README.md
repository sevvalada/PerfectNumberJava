# 🌟 Mükemmel Sayı Kontrol Programı (Java)

Bu Java programı, kullanıcıdan alınan bir sayının **mükemmel sayı** olup olmadığını kontrol eder.  

---

## 🧠 Mükemmel Sayı Nedir?

Bir sayı, **kendisinden küçük pozitif bölenlerinin toplamı kendisine eşitse** mükemmel sayıdır.  

**Örnekler:**
- 6 → 1 + 2 + 3 = 6 ✅ Mükemmel sayıdır  
- 28 → 1 + 2 + 4 + 7 + 14 = 28 ✅ Mükemmel sayıdır  
- 12 → 1 + 2 + 3 + 4 + 6 = 16 ❌ Mükemmel sayı değildir  

---

## ⚙️ Programın Çalışma Mantığı

1. Kullanıcıdan bir sayı (`number`) alınır.  
2. 1’den (`number`-1) kadar olan tüm sayılar kontrol edilir.  
3. Eğer bir sayı `number`’ı tam bölüyorsa toplam (`total`) değişkenine eklenir.  
4. Toplam, sayıya eşitse **mükemmel sayı**, değilse **mükemmel sayı değil** mesajı yazdırılır.  

---

