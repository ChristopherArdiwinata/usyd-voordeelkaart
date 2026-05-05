package qo;

import java.io.Serializable;

/* JADX INFO: compiled from: Separators.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f63545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f63546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final char f63547c;

    public o() {
        this(':', ',', ',');
    }

    public static o a() {
        return new o();
    }

    public char b() {
        return this.f63547c;
    }

    public char c() {
        return this.f63546b;
    }

    public char d() {
        return this.f63545a;
    }

    public o(char c11, char c12, char c13) {
        this.f63545a = c11;
        this.f63546b = c12;
        this.f63547c = c13;
    }
}
