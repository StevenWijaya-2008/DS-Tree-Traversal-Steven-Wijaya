## Jawaban

### 4.3h
**Pertanyaan:** Under what conditions would a pre-order and a breadth-first traversal be the same?  
**Jawaban:** Pre-order traversal dan breadth-first traversal akan menghasilkan urutan yang sama jika setiap node hanya memiliki satu anak (tree berbentuk rantai). Dalam kondisi ini, tidak ada percabangan sehingga urutan kunjungan node dari atas ke bawah identik.



### 4.3i
**Pertanyaan:** Suppose a directory structure has N files stored in n directories.  

a. **Run time traversal yang mencetak nama direktori:**  
   - Setiap direktori dikunjungi sekali → kompleksitas O(n).

b. **Run time traversal yang mencetak nama file:**  
   - Setiap file dikunjungi sekali → kompleksitas O(N).

c. **Jika diketahui bahwa N = Ω(n):**  
   - Artinya jumlah file tumbuh setidaknya sebanding dengan jumlah direktori.  
   - Maka kompleksitas traversal file tetap O(N), karena faktor dominan adalah jumlah file.  
   - Kompleksitas tidak berubah, hanya traversal file lebih signifikan dibanding traversal direktori.
