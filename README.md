## Jawaban

### 4.3h
**Pertanyaan:** Under what conditions would a pre-order and a breadth-first traversal be the same?  
**Jawaban:** Pre-order traversal dan breadth-first traversal akan menghasilkan urutan yang sama jika:
- setiap node hanya memiliki satu anak (tree berbentuk rantai). Dalam kondisi ini, tidak ada percabangan sehingga urutan kunjungan node dari atas ke bawah identik.
- Rootnya hanya memiliki leaves. Dalam kondisi ini, urutan kunjungan dari leaves kiri ke kanan



### 4.3i
**Pertanyaan:** Suppose a directory structure has N files stored in n directories.  

a. **Run time traversal yang mencetak nama direktori:**  
   - Setiap direktori dikunjungi sekali → kompleksitas O(n).

b. **Run time traversal yang mencetak nama file:**  
   - Untuk mencetak file, traversal tetap harus melewati direktori.  
   - Jadi total operasi = jumlah direktori + jumlah file = O(n + N).

c. **Jika diketahui bahwa N = Ω(n):**  
   - Informasi ini menegaskan bahwa jumlah file minimal sama besar dengan jumlah direktori.  
   - Kompleksitas traversal file tetap O(n + N), karena traversal harus melewati semua direktori dan semua file.  
   - Bedanya, kita tahu bahwa bagian N akan lebih dominan, tapi bentuk formalnya tetap O(n + N).
