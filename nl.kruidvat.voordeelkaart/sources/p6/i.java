package p6;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: SolverVariable.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements Comparable<i> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f61060r = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f61061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f61062b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f61066f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f61070j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61063c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f61064d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61065e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f61067g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float[] f61068h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float[] f61069i = new float[9];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b[] f61071k = new b[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f61072l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f61073m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f61074n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f61075o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f61076p = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    HashSet<b> f61077q = null;

    /* JADX INFO: compiled from: SolverVariable.java */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f61070j = aVar;
    }

    static void c() {
        f61060r++;
    }

    public final void a(b bVar) {
        int i11 = 0;
        while (true) {
            int i12 = this.f61072l;
            if (i11 >= i12) {
                b[] bVarArr = this.f61071k;
                if (i12 >= bVarArr.length) {
                    this.f61071k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f61071k;
                int i13 = this.f61072l;
                bVarArr2[i13] = bVar;
                this.f61072l = i13 + 1;
                return;
            }
            if (this.f61071k[i11] == bVar) {
                return;
            } else {
                i11++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        return this.f61063c - iVar.f61063c;
    }

    public final void d(b bVar) {
        int i11 = this.f61072l;
        int i12 = 0;
        while (i12 < i11) {
            if (this.f61071k[i12] == bVar) {
                while (i12 < i11 - 1) {
                    b[] bVarArr = this.f61071k;
                    int i13 = i12 + 1;
                    bVarArr[i12] = bVarArr[i13];
                    i12 = i13;
                }
                this.f61072l--;
                return;
            }
            i12++;
        }
    }

    public void h() {
        this.f61062b = null;
        this.f61070j = a.UNKNOWN;
        this.f61065e = 0;
        this.f61063c = -1;
        this.f61064d = -1;
        this.f61066f = 0.0f;
        this.f61067g = false;
        this.f61074n = false;
        this.f61075o = -1;
        this.f61076p = 0.0f;
        int i11 = this.f61072l;
        for (int i12 = 0; i12 < i11; i12++) {
            this.f61071k[i12] = null;
        }
        this.f61072l = 0;
        this.f61073m = 0;
        this.f61061a = false;
        Arrays.fill(this.f61069i, 0.0f);
    }

    public void i(d dVar, float f11) {
        this.f61066f = f11;
        this.f61067g = true;
        this.f61074n = false;
        this.f61075o = -1;
        this.f61076p = 0.0f;
        int i11 = this.f61072l;
        this.f61064d = -1;
        for (int i12 = 0; i12 < i11; i12++) {
            this.f61071k[i12].A(dVar, this, false);
        }
        this.f61072l = 0;
    }

    public void j(a aVar, String str) {
        this.f61070j = aVar;
    }

    public final void k(d dVar, b bVar) {
        int i11 = this.f61072l;
        for (int i12 = 0; i12 < i11; i12++) {
            this.f61071k[i12].B(dVar, bVar, false);
        }
        this.f61072l = 0;
    }

    public String toString() {
        if (this.f61062b != null) {
            return "" + this.f61062b;
        }
        return "" + this.f61063c;
    }
}
