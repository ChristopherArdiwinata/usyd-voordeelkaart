package om;

import android.graphics.PointF;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CubicCurveData.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f58253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f58254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PointF f58255c;

    public a() {
        this.f58253a = new PointF();
        this.f58254b = new PointF();
        this.f58255c = new PointF();
    }

    public PointF a() {
        return this.f58253a;
    }

    public PointF b() {
        return this.f58254b;
    }

    public PointF c() {
        return this.f58255c;
    }

    public void d(float f11, float f12) {
        this.f58253a.set(f11, f12);
    }

    public void e(float f11, float f12) {
        this.f58254b.set(f11, f12);
    }

    public void f(float f11, float f12) {
        this.f58255c.set(f11, f12);
    }

    @NonNull
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f58255c.x), Float.valueOf(this.f58255c.y), Float.valueOf(this.f58253a.x), Float.valueOf(this.f58253a.y), Float.valueOf(this.f58254b.x), Float.valueOf(this.f58254b.y));
    }

    public a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f58253a = pointF;
        this.f58254b = pointF2;
        this.f58255c = pointF3;
    }
}
