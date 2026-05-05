package org.jsoup.parser;

import java.util.Objects;

/* JADX INFO: compiled from: Tag.java */
/* JADX INFO: loaded from: classes6.dex */
public class s implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f58943e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f58944f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f58945g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f58946h = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f58947i = 16;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f58948j = 32;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f58949k = 64;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f58950l = 128;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f58951m = 256;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f58952n = 512;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f58953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f58954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f58955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f58956d;

    public s(String str, String str2) {
        this(str, q.a(str), str2);
    }

    public static s r(String str, String str2, q qVar) {
        return h0.o().u(str, null, str2, qVar.f());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public s clone() {
        try {
            return (s) super.clone();
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    public String b() {
        return this.f58954b;
    }

    public boolean c(int i11) {
        return (i11 & this.f58956d) != 0;
    }

    public boolean d() {
        return (this.f58956d & f58945g) != 0;
    }

    public boolean e() {
        return (this.f58956d & f58944f) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Objects.equals(this.f58954b, sVar.f58954b) && Objects.equals(this.f58953a, sVar.f58953a) && Objects.equals(this.f58955c, sVar.f58955c) && this.f58956d == sVar.f58956d;
    }

    public int hashCode() {
        return Objects.hash(this.f58954b, this.f58953a);
    }

    public boolean i() {
        return (this.f58956d & f58945g) == 0;
    }

    public boolean j() {
        return (this.f58956d & f58943e) != 0;
    }

    public boolean k() {
        int i11 = this.f58956d;
        return ((f58947i & i11) == 0 && (i11 & f58944f) == 0) ? false : true;
    }

    public String l() {
        return this.f58953a;
    }

    public String m() {
        return this.f58955c;
    }

    public boolean n() {
        return (this.f58956d & f58949k) != 0;
    }

    public s o(int i11) {
        this.f58956d = i11 | this.f58956d | f58943e;
        return this;
    }

    void p() {
        this.f58956d |= f58948j;
    }

    n0 q() {
        if (c(f58950l)) {
            return n0.Rcdata;
        }
        if (c(f58951m)) {
            return n0.Rawtext;
        }
        return null;
    }

    public String toString() {
        return this.f58954b;
    }

    s(String str, String str2, String str3) {
        this.f58956d = 0;
        this.f58954b = str;
        this.f58955c = str2;
        this.f58953a = str3;
    }
}
