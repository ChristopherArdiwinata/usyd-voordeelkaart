package vm;

/* JADX INFO: compiled from: MeanCalculator.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f81299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f81300b;

    public void a(float f11) {
        float f12 = this.f81299a + f11;
        this.f81299a = f12;
        int i11 = this.f81300b + 1;
        this.f81300b = i11;
        if (i11 == Integer.MAX_VALUE) {
            this.f81299a = f12 / 2.0f;
            this.f81300b = i11 / 2;
        }
    }
}
