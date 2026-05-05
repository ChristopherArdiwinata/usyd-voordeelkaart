package u10;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CMap.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f74979i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f74971a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f74972b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f74973c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f74974d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f74975e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f74976f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f74977g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f74978h = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<d> f74980j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map<Integer, String> f74981k = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map<String, byte[]> f74982l = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<Integer, Integer> f74983m = new HashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List<a> f74984n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f74985o = -1;

    b() {
    }

    private int e(byte[] bArr, int i11, int i12) {
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            i13 = (i13 << 8) | ((bArr[i11 + i14] + 256) % 256);
        }
        return i13;
    }

    static int v(byte[] bArr, int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 = (i12 << 8) | (bArr[i13] & 255);
        }
        return i12;
    }

    void a(int i11, int i12) {
        this.f74983m.put(Integer.valueOf(i12), Integer.valueOf(i11));
    }

    void b(char c11, char c12, int i11) {
        a aVar;
        if (this.f74984n.isEmpty()) {
            aVar = null;
        } else {
            aVar = this.f74984n.get(r0.size() - 1);
        }
        if (aVar == null || !aVar.a(c11, c12, i11)) {
            this.f74984n.add(new a(c11, c12, i11));
        }
    }

    void c(byte[] bArr, String str) {
        this.f74982l.put(str, (byte[]) bArr.clone());
        int iE = e(bArr, 0, bArr.length);
        this.f74981k.put(Integer.valueOf(iE), str);
        if (" ".equals(str)) {
            this.f74985o = iE;
        }
    }

    void d(d dVar) {
        this.f74980j.add(dVar);
        this.f74979i = Math.max(this.f74979i, dVar.a());
        this.f74978h = Math.min(this.f74978h, dVar.a());
    }

    public String f() {
        return this.f74972b;
    }

    public String g() {
        return this.f74976f;
    }

    public String h() {
        return this.f74975e;
    }

    public int i() {
        return this.f74985o;
    }

    public int j() {
        return this.f74971a;
    }

    public boolean k() {
        return (this.f74983m.isEmpty() && this.f74984n.isEmpty()) ? false : true;
    }

    public boolean l() {
        return !this.f74981k.isEmpty();
    }

    public int m(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[this.f74979i];
        inputStream.read(bArr, 0, this.f74978h);
        inputStream.mark(this.f74979i);
        int i11 = this.f74978h - 1;
        while (i11 < this.f74979i) {
            i11++;
            Iterator<d> it = this.f74980j.iterator();
            while (it.hasNext()) {
                if (it.next().b(bArr, i11)) {
                    return v(bArr, i11);
                }
            }
            if (i11 < this.f74979i) {
                bArr[i11] = (byte) inputStream.read();
            }
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < this.f74979i; i12++) {
            sb2.append(String.format("0x%02X (%04o) ", Byte.valueOf(bArr[i12]), Byte.valueOf(bArr[i12])));
        }
        Log.w("PdfBox-Android", "Invalid character code sequence " + ((Object) sb2) + "in CMap " + this.f74972b);
        if (inputStream.markSupported()) {
            inputStream.reset();
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("mark() and reset() not supported, ");
            sb3.append(this.f74979i - 1);
            sb3.append(" bytes have been skipped");
            Log.w("PdfBox-Android", sb3.toString());
        }
        return v(bArr, this.f74978h);
    }

    public void n(String str) {
        this.f74972b = str;
    }

    public void o(String str) {
        this.f74976f = str;
    }

    public void p(String str) {
        this.f74975e = str;
    }

    public void q(int i11) {
        this.f74977g = i11;
    }

    public void r(int i11) {
        this.f74974d = i11;
    }

    public void s(String str) {
        this.f74973c = str;
    }

    public void t(int i11) {
        this.f74971a = i11;
    }

    public String toString() {
        return this.f74972b;
    }

    public int u(int i11) {
        Integer num = this.f74983m.get(Integer.valueOf(i11));
        if (num != null) {
            return num.intValue();
        }
        Iterator<a> it = this.f74984n.iterator();
        while (it.hasNext()) {
            int iB = it.next().b((char) i11);
            if (iB != -1) {
                return iB;
            }
        }
        return 0;
    }

    public String w(int i11) {
        return this.f74981k.get(Integer.valueOf(i11));
    }

    void x(b bVar) {
        Iterator<d> it = bVar.f74980j.iterator();
        while (it.hasNext()) {
            d(it.next());
        }
        this.f74981k.putAll(bVar.f74981k);
        this.f74983m.putAll(bVar.f74983m);
        this.f74984n.addAll(bVar.f74984n);
    }
}
