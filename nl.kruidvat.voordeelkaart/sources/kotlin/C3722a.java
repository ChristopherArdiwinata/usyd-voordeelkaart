package kotlin;

import com.adyen.threeds2.R;
import f40.k;
import g5.a;
import g5.g;
import java.util.concurrent.CancellationException;
import kotlin.EnumC2622y1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l6.z;
import u4.e;

/* JADX INFO: renamed from: y2.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Pager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r*\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Ly2/a;", "Lg5/a;", "Ly2/h1;", "state", "Lp2/y1;", "orientation", "<init>", "(Ly2/h1;Lp2/y1;)V", "Lu4/e;", "", "c", "(J)F", "b", "Ll6/z;", "a", "(JLp2/y1;)J", "available", "Lg5/g;", "source", "M1", "(JI)J", "consumed", "W0", "(JJI)J", "W", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ly2/h1;", "getState", "()Ly2/h1;", "Lp2/y1;", "getOrientation", "()Lp2/y1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3722a implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3745h1 state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final EnumC2622y1 orientation;

    public C3722a(AbstractC3745h1 abstractC3745h1, EnumC2622y1 enumC2622y1) {
        this.state = abstractC3745h1;
        this.orientation = enumC2622y1;
    }

    private final float b(long j11) {
        return Float.intBitsToFloat((int) (this.orientation == EnumC2622y1.Horizontal ? j11 >> 32 : j11 & 4294967295L));
    }

    private final float c(long j11) {
        return Float.intBitsToFloat((int) (this.orientation == EnumC2622y1.Horizontal ? j11 >> 32 : j11 & 4294967295L));
    }

    @Override // g5.a
    public long M1(long available, int source) {
        if (!g.d(source, g.INSTANCE.b()) || Math.abs(this.state.B()) <= 1.0E-6d || Math.abs(c(available)) <= 0.0f) {
            return e.INSTANCE.c();
        }
        float fB = this.state.B() * this.state.O();
        float pageSize = ((this.state.I().getPageSize() + this.state.I().getPageSpacing()) * (-Math.signum(this.state.B()))) + fB;
        if (this.state.B() > 0.0f) {
            pageSize = fB;
            fB = pageSize;
        }
        float fIntBitsToFloat = -this.state.f(-k.m(c(available), fB, pageSize));
        float fIntBitsToFloat2 = this.orientation == EnumC2622y1.Horizontal ? fIntBitsToFloat : Float.intBitsToFloat((int) (available >> 32));
        if (this.orientation != EnumC2622y1.Vertical) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & available));
        }
        return e.f(available, fIntBitsToFloat2, fIntBitsToFloat);
    }

    @Override // g5.a
    public Object W(long j11, long j12, Continuation<? super z> continuation) {
        return z.b(a(j12, this.orientation));
    }

    @Override // g5.a
    public long W0(long consumed, long available, int source) {
        if (!g.d(source, g.INSTANCE.a()) || b(available) == 0.0f) {
            return e.INSTANCE.c();
        }
        throw new CancellationException("Scroll cancelled");
    }

    public final long a(long j11, EnumC2622y1 enumC2622y1) {
        return enumC2622y1 == EnumC2622y1.Vertical ? z.e(j11, 0.0f, 0.0f, 2, null) : z.e(j11, 0.0f, 0.0f, 1, null);
    }
}
