package qs;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: RoundedCornerTreatment.java */
/* JADX INFO: loaded from: classes4.dex */
public class k extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f63657a = -1.0f;

    @Override // qs.e
    public void a(@NonNull n nVar, float f11, float f12, float f13) {
        float f14 = f13 * f12;
        nVar.o(0.0f, f14, 180.0f, 180.0f - f11);
        float f15 = f14 * 2.0f;
        nVar.a(0.0f, 0.0f, f15, f15, 180.0f, f11);
    }
}
