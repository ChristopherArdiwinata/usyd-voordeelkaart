package br;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class bl extends dl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f10690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f10691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f10692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f10693d;

    bl(float f11, float f12, float f13, float f14, float f15) {
        this.f10690a = f11;
        this.f10691b = f12;
        this.f10692c = f13;
        this.f10693d = f14;
    }

    @Override // br.dl
    final float a() {
        return 0.0f;
    }

    @Override // br.dl
    final float b() {
        return this.f10692c;
    }

    @Override // br.dl
    final float c() {
        return this.f10690a;
    }

    @Override // br.dl
    final float d() {
        return this.f10693d;
    }

    @Override // br.dl
    final float e() {
        return this.f10691b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dl) {
            dl dlVar = (dl) obj;
            if (Float.floatToIntBits(this.f10690a) == Float.floatToIntBits(dlVar.c()) && Float.floatToIntBits(this.f10691b) == Float.floatToIntBits(dlVar.e()) && Float.floatToIntBits(this.f10692c) == Float.floatToIntBits(dlVar.b()) && Float.floatToIntBits(this.f10693d) == Float.floatToIntBits(dlVar.d())) {
                int iFloatToIntBits = Float.floatToIntBits(0.0f);
                dlVar.a();
                if (iFloatToIntBits == Float.floatToIntBits(0.0f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((Float.floatToIntBits(this.f10690a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f10691b)) * 1000003) ^ Float.floatToIntBits(this.f10692c)) * 1000003) ^ Float.floatToIntBits(this.f10693d)) * 1000003) ^ Float.floatToIntBits(0.0f);
    }

    public final String toString() {
        return "PredictedArea{xMin=" + this.f10690a + ", yMin=" + this.f10691b + ", xMax=" + this.f10692c + ", yMax=" + this.f10693d + ", confidenceScore=0.0}";
    }
}
