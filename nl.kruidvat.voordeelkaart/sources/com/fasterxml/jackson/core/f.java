package com.fasterxml.jackson.core;

import java.io.Serializable;

/* JADX INFO: compiled from: JsonLocation.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f14817g = new f(ko.e.q(), -1, -1, -1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final long f14818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final long f14819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f14820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f14821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ko.e f14822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient String f14823f;

    public f(ko.e eVar, long j11, int i11, int i12) {
        this(eVar, -1L, j11, i11, i12);
    }

    public StringBuilder a(StringBuilder sb2) {
        if (this.f14822e.m()) {
            sb2.append("line: ");
            int i11 = this.f14820c;
            if (i11 >= 0) {
                sb2.append(i11);
            } else {
                sb2.append("UNKNOWN");
            }
            sb2.append(", column: ");
            int i12 = this.f14821d;
            if (i12 >= 0) {
                sb2.append(i12);
                return sb2;
            }
            sb2.append("UNKNOWN");
            return sb2;
        }
        if (this.f14820c > 0) {
            sb2.append("line: ");
            sb2.append(this.f14820c);
            if (this.f14821d > 0) {
                sb2.append(", column: ");
                sb2.append(this.f14821d);
            }
            return sb2;
        }
        sb2.append("byte offset: #");
        long j11 = this.f14818a;
        if (j11 >= 0) {
            sb2.append(j11);
            return sb2;
        }
        sb2.append("UNKNOWN");
        return sb2;
    }

    public String b() {
        if (this.f14823f == null) {
            this.f14823f = this.f14822e.h();
        }
        return this.f14823f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        ko.e eVar = this.f14822e;
        if (eVar == null) {
            if (fVar.f14822e != null) {
                return false;
            }
        } else if (!eVar.equals(fVar.f14822e)) {
            return false;
        }
        return this.f14820c == fVar.f14820c && this.f14821d == fVar.f14821d && this.f14819b == fVar.f14819b && this.f14818a == fVar.f14818a;
    }

    public int hashCode() {
        return ((((this.f14822e == null ? 1 : 2) ^ this.f14820c) + this.f14821d) ^ ((int) this.f14819b)) + ((int) this.f14818a);
    }

    public String toString() {
        String strB = b();
        StringBuilder sb2 = new StringBuilder(strB.length() + 40);
        sb2.append("[Source: ");
        sb2.append(strB);
        sb2.append("; ");
        StringBuilder sbA = a(sb2);
        sbA.append(']');
        return sbA.toString();
    }

    public f(ko.e eVar, long j11, long j12, int i11, int i12) {
        this.f14822e = eVar == null ? ko.e.q() : eVar;
        this.f14818a = j11;
        this.f14819b = j12;
        this.f14820c = i11;
        this.f14821d = i12;
    }
}
