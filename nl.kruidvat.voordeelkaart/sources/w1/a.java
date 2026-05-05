package w1;

/* JADX INFO: compiled from: AutoValue_Version.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f82173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f82174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f82175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f82176k;

    a(int i11, int i12, int i13, String str) {
        this.f82173h = i11;
        this.f82174i = i12;
        this.f82175j = i13;
        if (str == null) {
            throw new NullPointerException("Null description");
        }
        this.f82176k = str;
    }

    @Override // w1.h
    String h() {
        return this.f82176k;
    }

    @Override // w1.h
    public int i() {
        return this.f82173h;
    }

    @Override // w1.h
    int j() {
        return this.f82174i;
    }

    @Override // w1.h
    int k() {
        return this.f82175j;
    }
}
