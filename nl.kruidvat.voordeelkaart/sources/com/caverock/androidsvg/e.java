package com.caverock.androidsvg;

/* JADX INFO: compiled from: PreserveAspectRatio.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f14428c = new e(null, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f14429d = new e(a.none, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f14430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f14431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f14432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f14433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f14434i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f14435j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f14436k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f14437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f14438b;

    /* JADX INFO: compiled from: PreserveAspectRatio.java */
    public enum a {
        none,
        xMinYMin,
        xMidYMin,
        xMaxYMin,
        xMinYMid,
        xMidYMid,
        xMaxYMid,
        xMinYMax,
        xMidYMax,
        xMaxYMax
    }

    /* JADX INFO: compiled from: PreserveAspectRatio.java */
    public enum b {
        meet,
        slice
    }

    static {
        a aVar = a.xMidYMid;
        b bVar = b.meet;
        f14430e = new e(aVar, bVar);
        a aVar2 = a.xMinYMin;
        f14431f = new e(aVar2, bVar);
        f14432g = new e(a.xMaxYMax, bVar);
        f14433h = new e(a.xMidYMin, bVar);
        f14434i = new e(a.xMidYMax, bVar);
        b bVar2 = b.slice;
        f14435j = new e(aVar, bVar2);
        f14436k = new e(aVar2, bVar2);
    }

    e(a aVar, b bVar) {
        this.f14437a = aVar;
        this.f14438b = bVar;
    }

    public a a() {
        return this.f14437a;
    }

    public b b() {
        return this.f14438b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f14437a == eVar.f14437a && this.f14438b == eVar.f14438b;
    }

    public String toString() {
        return this.f14437a + " " + this.f14438b;
    }
}
