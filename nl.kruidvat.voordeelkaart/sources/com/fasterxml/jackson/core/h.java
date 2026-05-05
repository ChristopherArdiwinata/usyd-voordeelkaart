package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: JsonStreamContext.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f14826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f14827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f14828c;

    protected h() {
    }

    public final int a() {
        int i11 = this.f14827b;
        if (i11 < 0) {
            return 0;
        }
        return i11;
    }

    public abstract String b();

    public abstract Object c();

    public final int d() {
        return this.f14827b + 1;
    }

    public final int e() {
        return this.f14828c;
    }

    public abstract h f();

    public final boolean g() {
        return this.f14826a == 1;
    }

    public final boolean h() {
        return this.f14826a == 2;
    }

    public final boolean i() {
        return this.f14826a == 0;
    }

    public abstract void j(Object obj);

    public String k() {
        int i11 = this.f14826a;
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? "?" : "Object" : "Array" : "root";
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        int i11 = this.f14826a;
        if (i11 == 0) {
            sb2.append("/");
        } else if (i11 != 1) {
            sb2.append('{');
            String strB = b();
            if (strB != null) {
                sb2.append('\"');
                ko.c.a(sb2, strB);
                sb2.append('\"');
            } else {
                sb2.append('?');
            }
            sb2.append('}');
        } else {
            sb2.append('[');
            sb2.append(a());
            sb2.append(']');
        }
        return sb2.toString();
    }

    protected h(h hVar) {
        this.f14826a = hVar.f14826a;
        this.f14827b = hVar.f14827b;
    }

    protected h(int i11, int i12) {
        this.f14826a = i11;
        this.f14827b = i12;
    }
}
