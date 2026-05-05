package qs;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: compiled from: AdjustedCornerSize.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f63605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f63606b;

    public b(float f11, @NonNull d dVar) {
        while (dVar instanceof b) {
            dVar = ((b) dVar).f63605a;
            f11 += ((b) dVar).f63606b;
        }
        this.f63605a = dVar;
        this.f63606b = f11;
    }

    @Override // qs.d
    public float a(@NonNull RectF rectF) {
        return Math.max(0.0f, this.f63605a.a(rectF) + this.f63606b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f63605a.equals(bVar.f63605a) && this.f63606b == bVar.f63606b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f63605a, Float.valueOf(this.f63606b)});
    }
}
