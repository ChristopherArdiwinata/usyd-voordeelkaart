package y10;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import t10.t;
import t10.u;

/* JADX INFO: compiled from: Type1Font.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements b, r10.a, r10.b {
    float C;
    int D;
    int E;
    boolean N;
    int Q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f88576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f88577d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final byte[] f88578d1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f88581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f88582h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f88589o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f88590p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float f88591q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    float f88592r;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private final byte[] f88593s1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f88574a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    v10.b f88575b = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    List<Number> f88579e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    List<Number> f88580f = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String f88583i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f88584j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f88585k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    String f88586l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    String f88587m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    String f88588n = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    List<Number> f88594x = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    List<Number> f88595y = new ArrayList();
    List<Number> A = new ArrayList();
    List<Number> B = new ArrayList();
    List<Number> F = new ArrayList();
    List<Number> H = new ArrayList();
    List<Number> L = new ArrayList();
    List<Number> M = new ArrayList();
    final List<byte[]> X = new ArrayList();
    final Map<String, byte[]> Y = new LinkedHashMap();
    private final Map<String, t> Z = new ConcurrentHashMap();

    c(byte[] bArr, byte[] bArr2) {
        this.f88578d1 = bArr;
        this.f88593s1 = bArr2;
    }

    public static c c(InputStream inputStream) throws IOException {
        w10.a aVar = new w10.a(inputStream);
        return new e().e(aVar.a(), aVar.b());
    }

    public static c d(byte[] bArr) throws IOException {
        w10.a aVar = new w10.a(bArr);
        return new e().e(aVar.a(), aVar.b());
    }

    public static c h(byte[] bArr, byte[] bArr2) throws IOException {
        return new e().e(bArr, bArr2);
    }

    @Override // y10.b
    public t a(String str) throws IOException {
        t tVar = this.Z.get(str);
        if (tVar != null) {
            return tVar;
        }
        byte[] bArr = this.Y.get(str);
        if (bArr == null) {
            bArr = this.Y.get(".notdef");
        }
        t tVar2 = new t(this, this.f88574a, str, new u(this.f88574a, str).a(bArr, this.X));
        this.Z.put(str, tVar2);
        return tVar2;
    }

    @Override // r10.a
    public v10.b b() {
        return this.f88575b;
    }

    @Override // r10.b
    public List<Number> e() {
        return Collections.unmodifiableList(this.f88579e);
    }

    @Override // r10.b
    public z10.a f() {
        return new z10.a(this.f88580f);
    }

    @Override // r10.b
    public boolean g(String str) {
        return this.Y.get(str) != null;
    }

    @Override // r10.b
    public String getName() {
        return this.f88574a;
    }

    public String i() {
        return this.f88587m;
    }

    public String j() {
        return this.f88588n;
    }

    @Override // r10.b
    public float k(String str) throws IOException {
        return a(str).e();
    }

    public String toString() {
        return c.class.getName() + "[fontName=" + this.f88574a + ", fullName=" + this.f88586l + ", encoding=" + this.f88575b + ", charStringsDict=" + this.Y + "]";
    }
}
