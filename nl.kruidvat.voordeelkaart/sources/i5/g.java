package i5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l6.a0;

/* JADX INFO: compiled from: VelocityTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0003R\u001a\u0010\u0016\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Li5/g;", "", "<init>", "()V", "", "timeMillis", "Lu4/e;", "position", "Ll30/j0;", "a", "(JJ)V", "Ll6/z;", "b", "()J", "maximumVelocity", "c", "(J)J", "e", "Li5/c;", "Li5/c;", "d", "()Li5/c;", "platformVelocityTracker", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c platformVelocityTracker = d.a();

    public final void a(long timeMillis, long position) {
        this.platformVelocityTracker.c(timeMillis, position);
    }

    public final long b() {
        return c(a0.a(Float.MAX_VALUE, Float.MAX_VALUE));
    }

    public final long c(long maximumVelocity) {
        return this.platformVelocityTracker.a(maximumVelocity);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final c getPlatformVelocityTracker() {
        return this.platformVelocityTracker;
    }

    public final void e() {
        this.platformVelocityTracker.d();
    }
}
