package s6;

/* JADX INFO: compiled from: CLNumber.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends androidx.constraintlayout.core.parser.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f67336f;

    public b(float f11) {
        super(null);
        this.f67336f = f11;
    }

    @Override // androidx.constraintlayout.core.parser.b
    public float c() {
        if (Float.isNaN(this.f67336f) && l()) {
            this.f67336f = Float.parseFloat(b());
        }
        return this.f67336f;
    }

    @Override // androidx.constraintlayout.core.parser.b
    public int d() {
        if (Float.isNaN(this.f67336f) && l()) {
            this.f67336f = Integer.parseInt(b());
        }
        return (int) this.f67336f;
    }

    @Override // androidx.constraintlayout.core.parser.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            float fC = c();
            float fC2 = ((b) obj).c();
            if ((Float.isNaN(fC) && Float.isNaN(fC2)) || fC == fC2) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.parser.b
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        float f11 = this.f67336f;
        return iHashCode + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
    }
}
