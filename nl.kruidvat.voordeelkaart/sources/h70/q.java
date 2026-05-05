package h70;

import com.adyen.threeds2.R;
import h70.k;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o0;
import kotlinx.coroutines.internal.UndeliveredElementException;
import l30.j0;

/* JADX INFO: compiled from: ConflatedBufferedChannel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u000e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lh70/q;", "E", "Lh70/e;", "", "capacity", "Lh70/a;", "onBufferOverflow", "Lkotlin/Function1;", "Ll30/j0;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILh70/a;Lz30/l;)V", "element", "", "isSendOp", "Lh70/k;", "x1", "(Ljava/lang/Object;Z)Ljava/lang/Object;", "w1", "j", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "m", "I", "n", "Lh70/a;", "A0", "()Z", "isConflatedDropOldest", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class q<E> extends e<E> {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final int capacity;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final a onBufferOverflow;

    public q(int i11, a aVar, z30.l<? super E, j0> lVar) {
        super(i11, lVar);
        this.capacity = i11;
        this.onBufferOverflow = aVar;
        if (aVar == a.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + o0.c(e.class).u() + " instead").toString());
        }
        if (i11 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i11 + " was specified").toString());
    }

    static /* synthetic */ <E> Object v1(q<E> qVar, E e11, Continuation<? super j0> continuation) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionC;
        Object objX1 = qVar.x1(e11, true);
        if (!(objX1 instanceof k.Closed)) {
            return j0.f45804a;
        }
        k.e(objX1);
        z30.l<E, j0> lVar = qVar.onUndeliveredElement;
        if (lVar == null || (undeliveredElementExceptionC = k70.x.c(lVar, e11, null, 2, null)) == null) {
            throw qVar.m0();
        }
        l30.g.a(undeliveredElementExceptionC, qVar.m0());
        throw undeliveredElementExceptionC;
    }

    private final Object w1(E element, boolean isSendOp) {
        z30.l<E, j0> lVar;
        UndeliveredElementException undeliveredElementExceptionC;
        Object objA = super.a(element);
        if (k.i(objA) || k.h(objA)) {
            return objA;
        }
        if (!isSendOp || (lVar = this.onUndeliveredElement) == null || (undeliveredElementExceptionC = k70.x.c(lVar, element, null, 2, null)) == null) {
            return k.INSTANCE.c(j0.f45804a);
        }
        throw undeliveredElementExceptionC;
    }

    private final Object x1(E element, boolean isSendOp) {
        return this.onBufferOverflow == a.DROP_LATEST ? w1(element, isSendOp) : l1(element);
    }

    @Override // h70.e
    protected boolean A0() {
        return this.onBufferOverflow == a.DROP_OLDEST;
    }

    @Override // h70.e, h70.x
    public Object a(E element) {
        return x1(element, false);
    }

    @Override // h70.e, h70.x
    public Object j(E e11, Continuation<? super j0> continuation) {
        return v1(this, e11, continuation);
    }
}
