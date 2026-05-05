package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import u4.e;

/* JADX INFO: renamed from: p2.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DragGestureDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u00020\b*\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u00020\b*\u00020\u0004¢\u0006\u0004\b\u000e\u0010\rJ%\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001c¨\u0006\u001e"}, d2 = {"Lp2/f3;", "", "Lp2/y1;", "orientation", "Lu4/e;", "initialPositionChange", "<init>", "(Lp2/y1;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "touchSlop", "b", "(F)J", "d", "(J)F", "c", "currentPosition", "previousPosition", "a", "(JJF)J", "initialPositionAccumulator", "Ll30/j0;", "e", "(J)V", "Lp2/y1;", "getOrientation", "()Lp2/y1;", "g", "(Lp2/y1;)V", "J", "totalPositionChange", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2542f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private EnumC2622y1 orientation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long totalPositionChange;

    public /* synthetic */ C2542f3(EnumC2622y1 enumC2622y1, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC2622y1, j11);
    }

    private final long b(float touchSlop) {
        if (this.orientation == null) {
            long j11 = this.totalPositionChange;
            return e.p(this.totalPositionChange, e.r(e.h(j11, e.k(j11)), touchSlop));
        }
        float fD = d(this.totalPositionChange) - (Math.signum(d(this.totalPositionChange)) * touchSlop);
        float fC = c(this.totalPositionChange);
        if (this.orientation == EnumC2622y1.Horizontal) {
            return e.e((((long) Float.floatToRawIntBits(fD)) << 32) | (((long) Float.floatToRawIntBits(fC)) & 4294967295L));
        }
        return e.e((((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fD)) & 4294967295L));
    }

    public static /* synthetic */ void f(C2542f3 c2542f3, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = e.INSTANCE.c();
        }
        c2542f3.e(j11);
    }

    public final long a(long currentPosition, long previousPosition, float touchSlop) {
        long jQ = e.q(this.totalPositionChange, e.p(currentPosition, previousPosition));
        this.totalPositionChange = jQ;
        return (this.orientation == null ? e.k(jQ) : Math.abs(d(jQ))) >= touchSlop ? b(touchSlop) : e.INSTANCE.b();
    }

    public final float c(long j11) {
        return Float.intBitsToFloat((int) (this.orientation == EnumC2622y1.Horizontal ? j11 & 4294967295L : j11 >> 32));
    }

    public final float d(long j11) {
        return Float.intBitsToFloat((int) (this.orientation == EnumC2622y1.Horizontal ? j11 >> 32 : j11 & 4294967295L));
    }

    public final void e(long initialPositionAccumulator) {
        this.totalPositionChange = initialPositionAccumulator;
    }

    public final void g(EnumC2622y1 enumC2622y1) {
        this.orientation = enumC2622y1;
    }

    private C2542f3(EnumC2622y1 enumC2622y1, long j11) {
        this.orientation = enumC2622y1;
        this.totalPositionChange = j11;
    }

    public /* synthetic */ C2542f3(EnumC2622y1 enumC2622y1, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : enumC2622y1, (i11 & 2) != 0 ? e.INSTANCE.c() : j11, null);
    }
}
