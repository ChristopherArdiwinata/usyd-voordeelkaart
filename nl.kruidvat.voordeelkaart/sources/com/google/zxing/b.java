package com.google.zxing;

/* JADX INFO: compiled from: Dimension.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20584b;

    public int a() {
        return this.f20584b;
    }

    public int b() {
        return this.f20583a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f20583a == bVar.f20583a && this.f20584b == bVar.f20584b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f20583a * 32713) + this.f20584b;
    }

    public String toString() {
        return this.f20583a + "x" + this.f20584b;
    }
}
