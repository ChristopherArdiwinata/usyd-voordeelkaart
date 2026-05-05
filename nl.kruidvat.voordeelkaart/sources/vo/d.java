package vo;

import io.b;

/* JADX INFO: compiled from: CreatorCandidate.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ro.b f81406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final yo.p f81407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f81408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final a[] f81409d;

    /* JADX INFO: compiled from: CreatorCandidate.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final yo.o f81410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final yo.u f81411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b.a f81412c;

        public a(yo.o oVar, yo.u uVar, b.a aVar) {
            this.f81410a = oVar;
            this.f81411b = uVar;
            this.f81412c = aVar;
        }
    }

    protected d(ro.b bVar, yo.p pVar, a[] aVarArr, int i11) {
        this.f81406a = bVar;
        this.f81407b = pVar;
        this.f81409d = aVarArr;
        this.f81408c = i11;
    }

    public static d a(ro.b bVar, yo.p pVar, yo.u[] uVarArr) {
        int iV = pVar.v();
        a[] aVarArr = new a[iV];
        for (int i11 = 0; i11 < iV; i11++) {
            yo.o oVarT = pVar.t(i11);
            aVarArr[i11] = new a(oVarT, uVarArr == null ? null : uVarArr[i11], bVar.t(oVarT));
        }
        return new d(bVar, pVar, aVarArr, iV);
    }

    public yo.p b() {
        return this.f81407b;
    }

    public ro.w c(int i11) {
        yo.u uVar = this.f81409d[i11].f81411b;
        if (uVar == null || !uVar.G()) {
            return null;
        }
        return uVar.getFullName();
    }

    public ro.w d(int i11) {
        String strS = this.f81406a.s(this.f81409d[i11].f81410a);
        if (strS == null || strS.isEmpty()) {
            return null;
        }
        return ro.w.a(strS);
    }

    public int e() {
        int i11 = -1;
        for (int i12 = 0; i12 < this.f81408c; i12++) {
            if (this.f81409d[i12].f81412c == null) {
                if (i11 >= 0) {
                    return -1;
                }
                i11 = i12;
            }
        }
        return i11;
    }

    public b.a f(int i11) {
        return this.f81409d[i11].f81412c;
    }

    public int g() {
        return this.f81408c;
    }

    public ro.w h(int i11) {
        yo.u uVar = this.f81409d[i11].f81411b;
        if (uVar != null) {
            return uVar.getFullName();
        }
        return null;
    }

    public yo.o i(int i11) {
        return this.f81409d[i11].f81410a;
    }

    public yo.u j(int i11) {
        return this.f81409d[i11].f81411b;
    }

    public String toString() {
        return this.f81407b.toString();
    }
}
