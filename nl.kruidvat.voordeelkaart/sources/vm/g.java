package vm;

/* JADX INFO: compiled from: LottieTrace.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f81284a = new String[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f81285b = new long[5];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f81286c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f81287d = 0;

    public void a(String str) {
        int i11 = this.f81286c;
        if (i11 == 5) {
            this.f81287d++;
            return;
        }
        this.f81284a[i11] = str;
        this.f81285b[i11] = System.nanoTime();
        j7.j.a(str);
        this.f81286c++;
    }

    public float b(String str) {
        int i11 = this.f81287d;
        if (i11 > 0) {
            this.f81287d = i11 - 1;
            return 0.0f;
        }
        int i12 = this.f81286c - 1;
        this.f81286c = i12;
        if (i12 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(this.f81284a[i12])) {
            j7.j.b();
            return (System.nanoTime() - this.f81285b[this.f81286c]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + this.f81284a[this.f81286c] + ".");
    }
}
