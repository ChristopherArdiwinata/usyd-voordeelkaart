package k70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\u000b\u001a\u00028\u0000\"\u000e\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\t*\u00028\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a0\u0010\u0013\u001a\u00020\u0011*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\u0010H\u0082\b¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lk70/b0;", m20.a.f49005b, "", "id", "Lkotlin/Function2;", "createNewSegment", "Lk70/c0;", "c", "(Lk70/b0;JLz30/p;)Ljava/lang/Object;", "Lk70/c;", "N", "b", "(Lk70/c;)Lk70/c;", "Lkotlinx/atomicfu/AtomicInt;", "", "delta", "Lkotlin/Function1;", "", "condition", "addConditionally", "(Lkotlinx/atomicfu/AtomicInt;ILz30/l;)Z", "Lk70/e0;", "a", "Lk70/e0;", "CLOSED", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e0 f43369a = new e0("CLOSED");

    public static final <N extends c<N>> N b(N n11) {
        while (true) {
            Object objG = n11.g();
            if (objG == f43369a) {
                return n11;
            }
            c cVar = (c) objG;
            if (cVar != null) {
                n11 = (N) cVar;
            } else if (n11.m()) {
                return n11;
            }
        }
    }

    public static final <S extends b0<S>> Object c(S s11, long j11, z30.p<? super Long, ? super S, ? extends S> pVar) {
        while (true) {
            if (s11.id >= j11 && !s11.k()) {
                return c0.a(s11);
            }
            Object objG = s11.g();
            if (objG == f43369a) {
                return c0.a(f43369a);
            }
            S sInvoke = (S) ((c) objG);
            if (sInvoke == null) {
                sInvoke = pVar.invoke(Long.valueOf(s11.id + 1), s11);
                if (s11.o(sInvoke)) {
                    if (s11.k()) {
                        s11.n();
                    }
                }
            }
            s11 = (Object) sInvoke;
        }
    }
}
