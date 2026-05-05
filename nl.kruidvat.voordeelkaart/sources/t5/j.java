package t5;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C2375b0;
import kotlin.InterfaceC2371a0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l6.q;
import n5.f1;
import u5.ScrollAxisRange;
import u5.c0;
import u5.d0;
import u5.r;
import u5.x;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: ScrollCapture.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\n*\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\"6\u0010\u0013\u001a \b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\r*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"\u0018\u0010\u0017\u001a\u00020\u0014*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lu5/x;", "fromNode", "", "depth", "Lkotlin/Function1;", "Lt5/i;", "Ll30/j0;", "onCandidate", "d", "(Lu5/x;ILz30/l;)V", "", "b", "(Lu5/x;)Ljava/util/List;", "Lkotlin/Function2;", "Lu4/e;", "Lkotlin/coroutines/Continuation;", "", "c", "(Lu5/x;)Lz30/p;", "scrollCaptureScrollByAction", "", "a", "(Lu5/x;)Z", "canScrollVertically", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    private static final boolean a(x xVar) {
        p<u4.e, Continuation<? super u4.e>, Object> pVarC = c(xVar);
        ScrollAxisRange scrollAxisRange = (ScrollAxisRange) r.a(xVar.getUnmergedConfig(), d0.f75112a.P());
        return (pVarC == null || scrollAxisRange == null || scrollAxisRange.a().invoke().floatValue() <= 0.0f) ? false : true;
    }

    private static final List<x> b(x xVar) {
        return xVar.n(false, false, false);
    }

    public static final p<u4.e, Continuation<? super u4.e>, Object> c(x xVar) {
        return (p) r.a(xVar.getUnmergedConfig(), u5.p.f75213a.w());
    }

    private static final void d(x xVar, int i11, l<? super ScrollCaptureCandidate, j0> lVar) {
        x xVar2;
        b4.c cVar = new b4.c(new x[16], 0);
        List<x> listB = b(xVar);
        while (true) {
            cVar.e(cVar.getSize(), listB);
            while (cVar.getSize() != 0) {
                xVar2 = (x) cVar.r(cVar.getSize() - 1);
                if (!c0.c(xVar2) && !xVar2.getUnmergedConfig().d(d0.f75112a.f())) {
                    f1 f1VarF = xVar2.f();
                    if (f1VarF == null) {
                        k5.a.d("Expected semantics node to have a coordinator.");
                        throw new KotlinNothingValueException();
                    }
                    InterfaceC2371a0 interfaceC2371a0D = f1VarF.D();
                    q qVarB = l6.r.b(C2375b0.e(interfaceC2371a0D, false, 1, null));
                    if (qVarB.m()) {
                        continue;
                    } else {
                        if (!a(xVar2)) {
                            break;
                        }
                        int i12 = 1 + i11;
                        lVar.invoke(new ScrollCaptureCandidate(xVar2, i12, qVarB, interfaceC2371a0D));
                        d(xVar2, i12, lVar);
                    }
                }
            }
            return;
            listB = b(xVar2);
        }
    }

    static /* synthetic */ void e(x xVar, int i11, l lVar, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        d(xVar, i11, lVar);
    }
}
