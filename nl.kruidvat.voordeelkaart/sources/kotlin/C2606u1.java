package kotlin;

import com.adyen.threeds2.R;
import i5.f;
import kotlin.Metadata;
import l6.a0;

/* JADX INFO: renamed from: p2.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MouseWheelScrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0012"}, d2 = {"Lp2/u1;", "", "<init>", "()V", "", "timeMillis", "Lu4/e;", "delta", "Ll30/j0;", "a", "(JJ)V", "Ll6/z;", "b", "()J", "Li5/f;", "Li5/f;", "xVelocityTracker", "yVelocityTracker", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2606u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f xVelocityTracker = new f(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f yVelocityTracker = new f(true);

    public final void a(long timeMillis, long delta) {
        this.xVelocityTracker.a(timeMillis, Float.intBitsToFloat((int) (delta >> 32)));
        this.yVelocityTracker.a(timeMillis, Float.intBitsToFloat((int) (delta & 4294967295L)));
    }

    public final long b() {
        return a0.a(this.xVelocityTracker.d(Float.MAX_VALUE), this.yVelocityTracker.d(Float.MAX_VALUE));
    }
}
