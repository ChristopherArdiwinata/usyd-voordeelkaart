package t10;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: CFFType1Font.java */
/* JADX INFO: loaded from: classes5.dex */
public class n extends h implements r10.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f70427h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<String, Object> f70426g = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<Integer, v> f70428i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f70429j = new b();

    /* JADX INFO: compiled from: CFFType1Font.java */
    private class b implements y10.b {
        private b() {
        }

        @Override // y10.b
        public t a(String str) throws IOException {
            return n.this.r(str);
        }
    }

    private int m() {
        Number number = (Number) q("defaultWidthX");
        if (number == null) {
            return 1000;
        }
        return number.intValue();
    }

    private byte[][] o() {
        return (byte[][]) this.f70426g.get("Subrs");
    }

    private int p() {
        Number number = (Number) q("nominalWidthX");
        if (number == null) {
            return 0;
        }
        return number.intValue();
    }

    private Object q(String str) {
        Object obj = this.f70375b.get(str);
        return obj != null ? obj : this.f70426g.get(str);
    }

    private v t(int i11, String str) throws IOException {
        v vVar = this.f70428i.get(Integer.valueOf(i11));
        if (vVar != null) {
            return vVar;
        }
        byte[][] bArr = this.f70377d;
        byte[] bArr2 = i11 < bArr.length ? bArr[i11] : null;
        if (bArr2 == null) {
            bArr2 = bArr[0];
        }
        v vVar2 = new v(this.f70429j, this.f70374a, str, i11, new w(this.f70374a, str).b(bArr2, this.f70378e, o()), m(), p());
        this.f70428i.put(Integer.valueOf(i11), vVar2);
        return vVar2;
    }

    @Override // r10.b
    public List<Number> e() {
        return (List) this.f70375b.get("FontMatrix");
    }

    @Override // r10.b
    public boolean g(String str) {
        return this.f70376c.d(this.f70376c.e(str)) != 0;
    }

    @Override // r10.b
    public float k(String str) throws IOException {
        return r(str).e();
    }

    void l(String str, Object obj) {
        if (obj != null) {
            this.f70426g.put(str, obj);
        }
    }

    @Override // r10.a
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public d b() {
        return this.f70427h;
    }

    public t r(String str) throws IOException {
        return t(u(str), str);
    }

    public v s(int i11) throws IOException {
        return t(i11, "GID+" + i11);
    }

    public int u(String str) {
        return this.f70376c.d(this.f70376c.e(str));
    }

    void v(d dVar) {
        this.f70427h = dVar;
    }
}
