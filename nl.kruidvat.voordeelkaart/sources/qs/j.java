package qs;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: compiled from: RelativeCornerSize.java */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f63656a;

    public j(float f11) {
        this.f63656a = f11;
    }

    private static float b(@NonNull RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // qs.d
    public float a(@NonNull RectF rectF) {
        return this.f63656a * b(rectF);
    }

    public float c() {
        return this.f63656a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f63656a == ((j) obj).f63656a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f63656a)});
    }

    public String toString() {
        return ((int) (c() * 100.0f)) + "%";
    }
}
