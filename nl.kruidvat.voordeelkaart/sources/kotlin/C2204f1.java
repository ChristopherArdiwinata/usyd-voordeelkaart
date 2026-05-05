package kotlin;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import u4.e;
import u4.g;
import u4.h;
import u4.k;

/* JADX INFO: renamed from: h2.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a7\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u0018\u0010\u0017\u001a\u00020\u000f*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lh2/q1;", "targetData", "Lu4/k;", "lookaheadSize", "Lu4/e;", "topLeft", "structuralOffset", "", "targetBoundsProviderChanged", "Ll30/j0;", "f", "(Lh2/q1;JJJZ)V", "Lh2/u0;", "Lh2/r;", "lastTargetBoundsProvider", "Lu4/g;", "e", "(Lh2/u0;Lh2/r;)Lu4/g;", "animatedBounds", "c", "(Lh2/q1;Lu4/g;)J", "d", "(Lh2/q1;)Lu4/g;", "targetBounds", "animation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2204f1 {
    public static final long c(C2237q1 c2237q1, g gVar) {
        return e.q(e.p(gVar.l(), c2237q1.b()), c2237q1.a());
    }

    public static final g d(C2237q1 c2237q1) {
        return h.c(e.q(c2237q1.b(), c2237q1.d()), c2237q1.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g e(C2247u0 c2247u0, InterfaceC2238r interfaceC2238r) {
        if (interfaceC2238r == null) {
            return null;
        }
        List<C2249v0> listE = c2247u0.e();
        int size = listE.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (s.e(listE.get(i11).getBoundsProvider(), interfaceC2238r)) {
                return interfaceC2238r.L1();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(C2237q1 c2237q1, long j11, long j12, long j13, boolean z11) {
        if (!e.j(c2237q1.d(), j13) || !k.f(c2237q1.c(), j11) || z11) {
            c2237q1.g(j11);
            c2237q1.h(j13);
            if (z11) {
                c2237q1.f(e.p(e.p(j12, j13), e.p(c2237q1.a(), c2237q1.b())));
            }
        }
        c2237q1.e(e.p(j12, j13));
    }
}
