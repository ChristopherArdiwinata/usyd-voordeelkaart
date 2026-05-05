package qs;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: compiled from: AbsoluteCornerSize.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f63604a;

    public a(float f11) {
        this.f63604a = f11;
    }

    @Override // qs.d
    public float a(@NonNull RectF rectF) {
        return this.f63604a;
    }

    public float b() {
        return this.f63604a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f63604a == ((a) obj).f63604a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f63604a)});
    }

    public String toString() {
        return b() + "px";
    }
}
