package jy;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: EncoderContext.java */
/* JADX INFO: loaded from: classes4.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f42860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.zxing.b f42861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.zxing.b f42862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final StringBuilder f42863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f42864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f42865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k f42866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f42867i;

    h(String str) {
        byte[] bytes = str.getBytes(Charset.forName("ISO-8859-1"));
        StringBuilder sb2 = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i11 = 0; i11 < length; i11++) {
            char c11 = (char) (bytes[i11] & 255);
            if (c11 == '?' && str.charAt(i11) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb2.append(c11);
        }
        this.f42859a = sb2.toString();
        this.f42860b = l.FORCE_NONE;
        this.f42863e = new StringBuilder(str.length());
        this.f42865g = -1;
    }

    private int h() {
        return this.f42859a.length() - this.f42867i;
    }

    public int a() {
        return this.f42863e.length();
    }

    public StringBuilder b() {
        return this.f42863e;
    }

    public char c() {
        return this.f42859a.charAt(this.f42864f);
    }

    public String d() {
        return this.f42859a;
    }

    public int e() {
        return this.f42865g;
    }

    public int f() {
        return h() - this.f42864f;
    }

    public k g() {
        return this.f42866h;
    }

    public boolean i() {
        return this.f42864f < h();
    }

    public void j() {
        this.f42865g = -1;
    }

    public void k() {
        this.f42866h = null;
    }

    public void l(com.google.zxing.b bVar, com.google.zxing.b bVar2) {
        this.f42861c = bVar;
        this.f42862d = bVar2;
    }

    public void m(int i11) {
        this.f42867i = i11;
    }

    public void n(l lVar) {
        this.f42860b = lVar;
    }

    public void o(int i11) {
        this.f42865g = i11;
    }

    public void p() {
        q(a());
    }

    public void q(int i11) {
        k kVar = this.f42866h;
        if (kVar == null || i11 > kVar.a()) {
            this.f42866h = k.l(i11, this.f42860b, this.f42861c, this.f42862d, true);
        }
    }

    public void r(char c11) {
        this.f42863e.append(c11);
    }

    public void s(String str) {
        this.f42863e.append(str);
    }
}
