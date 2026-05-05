package yr;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MotionTiming.java */
/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f91167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f91168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeInterpolator f91169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f91170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f91171e;

    public j(long j11, long j12) {
        this.f91169c = null;
        this.f91170d = 0;
        this.f91171e = 1;
        this.f91167a = j11;
        this.f91168b = j12;
    }

    @NonNull
    static j b(@NonNull ValueAnimator valueAnimator) {
        j jVar = new j(valueAnimator.getStartDelay(), valueAnimator.getDuration(), valueAnimator.getInterpolator());
        jVar.f91170d = valueAnimator.getRepeatCount();
        jVar.f91171e = valueAnimator.getRepeatMode();
        return jVar;
    }

    public void a(@NonNull Animator animator) {
        animator.setStartDelay(c());
        animator.setDuration(d());
        animator.setInterpolator(e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(f());
            valueAnimator.setRepeatMode(g());
        }
    }

    public long c() {
        return this.f91167a;
    }

    public long d() {
        return this.f91168b;
    }

    public TimeInterpolator e() {
        TimeInterpolator timeInterpolator = this.f91169c;
        return timeInterpolator != null ? timeInterpolator : b.f91154b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (c() == jVar.c() && d() == jVar.d() && f() == jVar.f() && g() == jVar.g()) {
            return e().getClass().equals(jVar.e().getClass());
        }
        return false;
    }

    public int f() {
        return this.f91170d;
    }

    public int g() {
        return this.f91171e;
    }

    public int hashCode() {
        return (((((((((int) (c() ^ (c() >>> 32))) * 31) + ((int) (d() ^ (d() >>> 32)))) * 31) + e().getClass().hashCode()) * 31) + f()) * 31) + g();
    }

    @NonNull
    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + c() + " duration: " + d() + " interpolator: " + e().getClass() + " repeatCount: " + f() + " repeatMode: " + g() + "}\n";
    }

    public j(long j11, long j12, @NonNull TimeInterpolator timeInterpolator) {
        this.f91170d = 0;
        this.f91171e = 1;
        this.f91167a = j11;
        this.f91168b = j12;
        this.f91169c = timeInterpolator;
    }
}
