package org.jsoup.parser;

/* JADX INFO: compiled from: ParseError.java */
/* JADX INFO: loaded from: classes6.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f58915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f58916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f58917c;

    o(l lVar, String str) {
        this.f58915a = lVar.k2();
        this.f58916b = lVar.l2();
        this.f58917c = str;
    }

    public String toString() {
        return "<" + this.f58916b + ">: " + this.f58917c;
    }

    o(l lVar, String str, Object... objArr) {
        this.f58915a = lVar.k2();
        this.f58916b = lVar.l2();
        this.f58917c = String.format(str, objArr);
    }
}
