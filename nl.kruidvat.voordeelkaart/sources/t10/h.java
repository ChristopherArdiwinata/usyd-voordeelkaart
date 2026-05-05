package t10;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import t10.k;

/* JADX INFO: compiled from: CFFFont.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h implements r10.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f70374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Map<String, Object> f70375b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected b f70376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected byte[][] f70377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected byte[][] f70378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k.b f70379f;

    public void a(String str, Object obj) {
        if (obj != null) {
            this.f70375b.put(str, obj);
        }
    }

    public b c() {
        return this.f70376c;
    }

    void d(b bVar) {
        this.f70376c = bVar;
    }

    @Override // r10.b
    public z10.a f() {
        return new z10.a((List) this.f70375b.get("FontBBox"));
    }

    @Override // r10.b
    public String getName() {
        return this.f70374a;
    }

    final void h(k.b bVar) {
        this.f70379f = bVar;
    }

    void i(byte[][] bArr) {
        this.f70378e = bArr;
    }

    void j(String str) {
        this.f70374a = str;
    }

    public String toString() {
        return getClass().getSimpleName() + "[name=" + this.f70374a + ", topDict=" + this.f70375b + ", charset=" + this.f70376c + ", charStrings=" + Arrays.deepToString(this.f70377d) + "]";
    }
}
