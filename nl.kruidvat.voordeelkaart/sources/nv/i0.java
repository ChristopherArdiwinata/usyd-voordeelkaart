package nv;

/* JADX INFO: compiled from: TargetIdGenerator.java */
/* JADX INFO: loaded from: classes4.dex */
public class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55313b;

    i0(int i11, int i12) {
        vv.b.c((i11 & 1) == i11, "Generator ID %d contains more than %d reserved bits", Integer.valueOf(i11), 1);
        this.f55313b = i11;
        d(i12);
    }

    public static i0 a() {
        return new i0(1, 1);
    }

    public static i0 b(int i11) {
        i0 i0Var = new i0(0, i11);
        i0Var.c();
        return i0Var;
    }

    private void d(int i11) {
        vv.b.c((i11 & 1) == this.f55313b, "Cannot supply target ID from different generator ID", new Object[0]);
        this.f55312a = i11;
    }

    public int c() {
        int i11 = this.f55312a;
        this.f55312a = i11 + 2;
        return i11;
    }
}
