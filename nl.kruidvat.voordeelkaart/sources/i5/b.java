package i5;

import com.adyen.threeds2.R;
import h5.HistoricalChange;
import h5.PointerInputChange;
import h5.o;
import i5.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.a0;
import l6.z;

/* JADX INFO: compiled from: PlatformVelocityTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\"\u0010#\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010&\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"¨\u0006'"}, d2 = {"Li5/b;", "Li5/c;", "<init>", "()V", "Lh5/z;", "event", "Lu4/e;", "offset", "Ll30/j0;", "e", "(Lh5/z;J)V", "f", "", "timeMillis", "position", "c", "(JJ)V", "Ll6/z;", "maximumVelocity", "a", "(J)J", "b", "d", "Li5/f$a;", "Li5/f$a;", "strategy", "Li5/f;", "Li5/f;", "xVelocityTracker", "yVelocityTracker", "J", "getCurrentPointerPositionAccumulator-F1C5BW0$ui", "()J", "setCurrentPointerPositionAccumulator-k-4lQ0M$ui", "(J)V", "currentPointerPositionAccumulator", "getLastMoveEventTimeStamp$ui", "setLastMoveEventTimeStamp$ui", "lastMoveEventTimeStamp", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f.a strategy;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f xVelocityTracker;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f yVelocityTracker;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long currentPointerPositionAccumulator;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long lastMoveEventTimeStamp;

    public b() {
        f.a aVar = f.a.Lsq2;
        this.strategy = aVar;
        boolean z11 = false;
        int i11 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.xVelocityTracker = new f(z11, aVar, i11, defaultConstructorMarker);
        this.yVelocityTracker = new f(z11, aVar, i11, defaultConstructorMarker);
        this.currentPointerPositionAccumulator = u4.e.INSTANCE.c();
    }

    private final void e(PointerInputChange event, long offset) {
        if (o.b(event)) {
            this.currentPointerPositionAccumulator = event.getPosition();
            d();
        }
        long previousPosition = event.getPreviousPosition();
        List<HistoricalChange> listE = event.e();
        int size = listE.size();
        int i11 = 0;
        while (i11 < size) {
            HistoricalChange historicalChange = listE.get(i11);
            long jP = u4.e.p(historicalChange.getPosition(), previousPosition);
            long position = historicalChange.getPosition();
            this.currentPointerPositionAccumulator = u4.e.q(this.currentPointerPositionAccumulator, jP);
            c(historicalChange.getUptimeMillis(), u4.e.q(this.currentPointerPositionAccumulator, offset));
            i11++;
            previousPosition = position;
        }
        this.currentPointerPositionAccumulator = u4.e.q(this.currentPointerPositionAccumulator, u4.e.p(event.getPosition(), previousPosition));
        c(event.getUptimeMillis(), u4.e.q(this.currentPointerPositionAccumulator, offset));
    }

    private final void f(PointerInputChange event, long offset) {
        if (o.b(event)) {
            d();
        }
        if (!o.d(event)) {
            List<HistoricalChange> listE = event.e();
            int size = listE.size();
            for (int i11 = 0; i11 < size; i11++) {
                HistoricalChange historicalChange = listE.get(i11);
                c(historicalChange.getUptimeMillis(), u4.e.q(historicalChange.getOriginalEventPosition(), offset));
            }
            c(event.getUptimeMillis(), u4.e.q(event.getOriginalEventPosition(), offset));
        }
        if (o.d(event) && event.getUptimeMillis() - this.lastMoveEventTimeStamp > 40) {
            d();
        }
        this.lastMoveEventTimeStamp = event.getUptimeMillis();
    }

    @Override // i5.c
    public long a(long maximumVelocity) {
        if (!(z.h(maximumVelocity) > 0.0f && z.i(maximumVelocity) > 0.0f)) {
            k5.a.c("maximumVelocity should be a positive value. You specified=" + ((Object) z.n(maximumVelocity)));
        }
        return a0.a(this.xVelocityTracker.d(z.h(maximumVelocity)), this.yVelocityTracker.d(z.i(maximumVelocity)));
    }

    @Override // i5.c
    public void b(PointerInputChange event, long offset) {
        if (h.g()) {
            f(event, offset);
        } else {
            e(event, offset);
        }
    }

    @Override // i5.c
    public void c(long timeMillis, long position) {
        this.xVelocityTracker.a(timeMillis, Float.intBitsToFloat((int) (position >> 32)));
        this.yVelocityTracker.a(timeMillis, Float.intBitsToFloat((int) (position & 4294967295L)));
    }

    @Override // i5.c
    public void d() {
        this.xVelocityTracker.e();
        this.yVelocityTracker.e();
        this.lastMoveEventTimeStamp = 0L;
    }
}
