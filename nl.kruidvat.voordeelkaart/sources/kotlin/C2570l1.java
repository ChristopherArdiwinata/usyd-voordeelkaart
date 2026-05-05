package kotlin;

import com.adyen.threeds2.R;
import e5.IndirectPointerInputChange;
import e5.d;
import i5.g;
import kotlin.Metadata;
import u4.e;

/* JADX INFO: renamed from: p2.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0004\b\b\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\t*\u00020\u0000H\u0003¢\u0006\u0004\b\f\u0010\u000b\u001a1\u0010\u000e\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0010\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0007\u001a'\u0010\u0011\u001a\u00020\u0005*\u00020\u00052\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0013\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0007\u001a?\u0010\u001a\u001a\u00020\u0019*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Le5/f;", "Lp2/y1;", "orientation", "Le5/d;", "primaryDirectionalMotionAxis", "Lu4/e;", "k", "(Le5/f;Lp2/y1;Le5/d;)J", "l", "", "j", "(Le5/f;)Z", "i", "ignoreConsumed", "m", "(Le5/f;Lp2/y1;Le5/d;Z)J", "n", "o", "(JLp2/y1;Le5/d;)J", "p", "Li5/g;", "event", "Lp2/m1;", "smoother", "nodeOffset", "Ll30/j0;", "h", "(Li5/g;Le5/f;Lp2/y1;Le5/d;Lp2/m1;J)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2570l1 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(g gVar, IndirectPointerInputChange indirectPointerInputChange, EnumC2622y1 enumC2622y1, d dVar, C2574m1 c2574m1, long j11) {
        gVar.a(indirectPointerInputChange.getUptimeMillis(), e.q(o(c2574m1.a(indirectPointerInputChange), enumC2622y1, dVar), j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(IndirectPointerInputChange indirectPointerInputChange) {
        return !indirectPointerInputChange.getPreviousPressed() && indirectPointerInputChange.getPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(IndirectPointerInputChange indirectPointerInputChange) {
        return indirectPointerInputChange.getPreviousPressed() && !indirectPointerInputChange.getPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long k(IndirectPointerInputChange indirectPointerInputChange, EnumC2622y1 enumC2622y1, d dVar) {
        return m(indirectPointerInputChange, enumC2622y1, dVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long l(IndirectPointerInputChange indirectPointerInputChange, EnumC2622y1 enumC2622y1, d dVar) {
        return m(indirectPointerInputChange, enumC2622y1, dVar, true);
    }

    private static final long m(IndirectPointerInputChange indirectPointerInputChange, EnumC2622y1 enumC2622y1, d dVar, boolean z11) {
        return (z11 || !indirectPointerInputChange.getIsConsumed()) ? e.p(n(indirectPointerInputChange, enumC2622y1, dVar), p(indirectPointerInputChange, enumC2622y1, dVar)) : e.INSTANCE.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(IndirectPointerInputChange indirectPointerInputChange, EnumC2622y1 enumC2622y1, d dVar) {
        float fIntBitsToFloat;
        if (enumC2622y1 == null) {
            return indirectPointerInputChange.getPosition();
        }
        d.Companion companion = d.INSTANCE;
        if (dVar == null ? false : d.g(dVar.getValue(), companion.b())) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (indirectPointerInputChange.getPosition() >> 32));
        } else {
            if (!(dVar != null ? d.g(dVar.getValue(), companion.c()) : false)) {
                return indirectPointerInputChange.getPosition();
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (indirectPointerInputChange.getPosition() & 4294967295L));
        }
        if (enumC2622y1 == EnumC2622y1.Horizontal) {
            return e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
        }
        return e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L));
    }

    private static final long o(long j11, EnumC2622y1 enumC2622y1, d dVar) {
        float fIntBitsToFloat;
        if (enumC2622y1 == null) {
            return j11;
        }
        d.Companion companion = d.INSTANCE;
        if (dVar == null ? false : d.g(dVar.getValue(), companion.b())) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
        } else {
            if (!(dVar != null ? d.g(dVar.getValue(), companion.c()) : false)) {
                return j11;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (j11 & 4294967295L));
        }
        if (enumC2622y1 == EnumC2622y1.Horizontal) {
            return e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
        }
        return e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(IndirectPointerInputChange indirectPointerInputChange, EnumC2622y1 enumC2622y1, d dVar) {
        float fIntBitsToFloat;
        if (enumC2622y1 == null) {
            return indirectPointerInputChange.getPreviousPosition();
        }
        d.Companion companion = d.INSTANCE;
        if (dVar == null ? false : d.g(dVar.getValue(), companion.b())) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (indirectPointerInputChange.getPreviousPosition() >> 32));
        } else {
            if (!(dVar != null ? d.g(dVar.getValue(), companion.c()) : false)) {
                return indirectPointerInputChange.getPreviousPosition();
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (indirectPointerInputChange.getPreviousPosition() & 4294967295L));
        }
        if (enumC2622y1 == EnumC2622y1.Horizontal) {
            return e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
        }
        return e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L));
    }
}
