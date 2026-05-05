package s20;

import g20.i;

/* JADX INFO: compiled from: PDDeviceRGB.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f67038b = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f67039a = new a(new float[]{0.0f, 0.0f, 0.0f}, this);

    private e() {
    }

    @Override // s20.b
    public String a() {
        return i.f30905c4.A0();
    }

    @Override // s20.b
    public int b() {
        return 3;
    }

    public float[] c(float[] fArr) {
        return fArr.length == 3 ? fArr : this.f67039a.a();
    }
}
