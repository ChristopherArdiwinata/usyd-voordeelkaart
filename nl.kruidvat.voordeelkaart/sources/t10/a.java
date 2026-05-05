package t10;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: CFFCIDFont.java */
/* JADX INFO: loaded from: classes5.dex */
public class a extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f70353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f70354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f70355i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private s f70358l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<Map<String, Object>> f70356j = new LinkedList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<Map<String, Object>> f70357k = new LinkedList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<Integer, o> f70359m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final b f70360n = new b();

    /* JADX INFO: compiled from: CFFCIDFont.java */
    private class b implements y10.b {
        private b() {
        }

        @Override // y10.b
        public t a(String str) throws IOException {
            return a.this.s(0);
        }
    }

    private int l(int i11) {
        int iA = this.f70358l.a(i11);
        if (iA == -1) {
            return 1000;
        }
        Map<String, Object> map = this.f70357k.get(iA);
        if (map.containsKey("defaultWidthX")) {
            return ((Number) map.get("defaultWidthX")).intValue();
        }
        return 1000;
    }

    private byte[][] n(int i11) {
        int iA = this.f70358l.a(i11);
        if (iA == -1) {
            return null;
        }
        return (byte[][]) this.f70357k.get(iA).get("Subrs");
    }

    private int o(int i11) {
        int iA = this.f70358l.a(i11);
        if (iA == -1) {
            return 0;
        }
        Map<String, Object> map = this.f70357k.get(iA);
        if (map.containsKey("nominalWidthX")) {
            return ((Number) map.get("nominalWidthX")).intValue();
        }
        return 0;
    }

    private int t(String str) {
        if (str.startsWith("\\")) {
            return Integer.parseInt(str.substring(1));
        }
        throw new IllegalArgumentException("Invalid selector");
    }

    @Override // r10.b
    public List<Number> e() {
        return (List) this.f70375b.get("FontMatrix");
    }

    @Override // r10.b
    public boolean g(String str) throws IOException {
        return t(str) != 0;
    }

    @Override // r10.b
    public float k(String str) throws IOException {
        return s(t(str)).e();
    }

    public List<Map<String, Object>> m() {
        return this.f70356j;
    }

    public String p() {
        return this.f70354h;
    }

    public String q() {
        return this.f70353g;
    }

    public int r() {
        return this.f70355i;
    }

    public o s(int i11) throws IOException {
        o oVar = this.f70359m.get(Integer.valueOf(i11));
        if (oVar != null) {
            return oVar;
        }
        int iC = this.f70376c.c(i11);
        byte[][] bArr = this.f70377d;
        byte[] bArr2 = bArr[iC];
        if (bArr2 == null) {
            bArr2 = bArr[0];
        }
        o oVar2 = new o(this.f70360n, this.f70374a, i11, iC, new w(this.f70374a, i11).b(bArr2, this.f70378e, n(iC)), l(iC), o(iC));
        this.f70359m.put(Integer.valueOf(i11), oVar2);
        return oVar2;
    }

    void u(s sVar) {
        this.f70358l = sVar;
    }

    void v(List<Map<String, Object>> list) {
        this.f70356j = list;
    }

    void w(String str) {
        this.f70354h = str;
    }

    void x(List<Map<String, Object>> list) {
        this.f70357k = list;
    }

    void y(String str) {
        this.f70353g = str;
    }

    void z(int i11) {
        this.f70355i = i11;
    }
}
