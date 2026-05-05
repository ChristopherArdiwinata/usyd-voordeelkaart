package org.jsoup.parser;

/* JADX INFO: compiled from: TokenData.java */
/* JADX INFO: loaded from: classes6.dex */
class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f58833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f58834b;

    j0() {
    }

    private void d() {
        StringBuilder sbE = aj0.t.e();
        this.f58834b = sbE;
        sbE.append(this.f58833a);
        this.f58833a = null;
    }

    void a(char c11) {
        StringBuilder sb2 = this.f58834b;
        if (sb2 != null) {
            sb2.append(c11);
        } else if (this.f58833a == null) {
            this.f58833a = String.valueOf(c11);
        } else {
            d();
            this.f58834b.append(c11);
        }
    }

    void b(String str) {
        StringBuilder sb2 = this.f58834b;
        if (sb2 != null) {
            sb2.append(str);
        } else if (this.f58833a == null) {
            this.f58833a = str;
        } else {
            d();
            this.f58834b.append(str);
        }
    }

    void c(int i11) {
        StringBuilder sb2 = this.f58834b;
        if (sb2 != null) {
            sb2.appendCodePoint(i11);
        } else if (this.f58833a == null) {
            this.f58833a = String.valueOf(Character.toChars(i11));
        } else {
            d();
            this.f58834b.appendCodePoint(i11);
        }
    }

    boolean e() {
        return (this.f58834b == null && this.f58833a == null) ? false : true;
    }

    void f() {
        StringBuilder sb2 = this.f58834b;
        if (sb2 != null) {
            aj0.t.w(sb2);
            this.f58834b = null;
        }
        this.f58833a = null;
    }

    void g(String str) {
        f();
        this.f58833a = str;
    }

    String h() {
        StringBuilder sb2 = this.f58834b;
        if (sb2 == null) {
            String str = this.f58833a;
            return str != null ? str : "";
        }
        this.f58833a = sb2.toString();
        aj0.t.v(this.f58834b);
        this.f58834b = null;
        return this.f58833a;
    }

    public String toString() {
        StringBuilder sb2 = this.f58834b;
        if (sb2 != null) {
            return sb2.toString();
        }
        String str = this.f58833a;
        return str != null ? str : "";
    }
}
