package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes6.dex */
public class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final f[] f58549d = new f[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f[] f58550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f58552c;

    public g() {
        this(10);
    }

    static f[] b(f[] fVarArr) {
        return fVarArr.length < 1 ? f58549d : (f[]) fVarArr.clone();
    }

    private void e(int i11) {
        f[] fVarArr = new f[Math.max(this.f58550a.length, i11 + (i11 >> 1))];
        System.arraycopy(this.f58550a, 0, fVarArr, 0, this.f58551b);
        this.f58550a = fVarArr;
        this.f58552c = false;
    }

    public void a(f fVar) {
        if (fVar == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        int length = this.f58550a.length;
        int i11 = this.f58551b + 1;
        if (this.f58552c | (i11 > length)) {
            e(i11);
        }
        this.f58550a[this.f58551b] = fVar;
        this.f58551b = i11;
    }

    f[] c() {
        int i11 = this.f58551b;
        if (i11 == 0) {
            return f58549d;
        }
        f[] fVarArr = new f[i11];
        System.arraycopy(this.f58550a, 0, fVarArr, 0, i11);
        return fVarArr;
    }

    public f d(int i11) {
        if (i11 < this.f58551b) {
            return this.f58550a[i11];
        }
        throw new ArrayIndexOutOfBoundsException(i11 + " >= " + this.f58551b);
    }

    public int f() {
        return this.f58551b;
    }

    f[] g() {
        int i11 = this.f58551b;
        if (i11 == 0) {
            return f58549d;
        }
        f[] fVarArr = this.f58550a;
        if (fVarArr.length == i11) {
            this.f58552c = true;
            return fVarArr;
        }
        f[] fVarArr2 = new f[i11];
        System.arraycopy(fVarArr, 0, fVarArr2, 0, i11);
        return fVarArr2;
    }

    public g(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("'initialCapacity' must not be negative");
        }
        this.f58550a = i11 == 0 ? f58549d : new f[i11];
        this.f58551b = 0;
        this.f58552c = false;
    }
}
