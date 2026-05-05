package qs;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CutCornerTreatment.java */
/* JADX INFO: loaded from: classes4.dex */
public class f extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f63608a = -1.0f;

    @Override // qs.e
    public void a(@NonNull n nVar, float f11, float f12, float f13) {
        float f14 = f13 * f12;
        nVar.o(0.0f, f14, 180.0f, 180.0f - f11);
        double d11 = f14;
        nVar.m((float) (Math.sin(Math.toRadians(f11)) * d11), (float) (Math.sin(Math.toRadians(90.0f - f11)) * d11));
    }
}
