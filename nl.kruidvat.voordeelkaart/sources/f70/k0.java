package f70;

import com.adyen.threeds2.R;
import f70.k0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p30.e;
import p30.h;

/* JADX INFO: compiled from: CoroutineDispatcher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013H&¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013H\u0017¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00152\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010!¨\u0006#"}, d2 = {"Lf70/k0;", "Lp30/a;", "Lp30/e;", "<init>", "()V", "Lp30/h;", "context", "", "T1", "(Lp30/h;)Z", "", "parallelism", "", "name", "V1", "(ILjava/lang/String;)Lf70/k0;", "U1", "(I)Lf70/k0;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Ll30/j0;", "R1", "(Lp30/h;Ljava/lang/Runnable;)V", "S1", "T", "Lkotlin/coroutines/Continuation;", "continuation", "I", "(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "A", "(Lkotlin/coroutines/Continuation;)V", "toString", "()Ljava/lang/String;", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class k0 extends p30.a implements p30.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f70.k0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CoroutineDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lf70/k0$a;", "Lp30/b;", "Lp30/e;", "Lf70/k0;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion extends p30.b<p30.e, k0> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final k0 d(h.b bVar) {
            if (bVar instanceof k0) {
                return (k0) bVar;
            }
            return null;
        }

        private Companion() {
            super(p30.e.INSTANCE, new z30.l() { // from class: f70.j0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return k0.Companion.d((h.b) obj);
                }
            });
        }
    }

    public k0() {
        super(p30.e.INSTANCE);
    }

    public static /* synthetic */ k0 W1(k0 k0Var, int i11, String str, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i12 & 2) != 0) {
            str = null;
        }
        return k0Var.V1(i11, str);
    }

    @Override // p30.e
    public final void A(Continuation<?> continuation) {
        kotlin.jvm.internal.s.g(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((k70.h) continuation).p();
    }

    @Override // p30.e
    public final <T> Continuation<T> I(Continuation<? super T> continuation) {
        return new k70.h(this, continuation);
    }

    public abstract void R1(p30.h context, Runnable block);

    public void S1(p30.h context, Runnable block) {
        k70.i.c(this, context, block);
    }

    public boolean T1(p30.h context) {
        return true;
    }

    @l30.e
    public /* synthetic */ k0 U1(int parallelism) {
        return V1(parallelism, null);
    }

    public k0 V1(int parallelism, String name) {
        k70.l.a(parallelism);
        return new k70.k(this, parallelism, name);
    }

    @Override // p30.a, p30.h.b, p30.h
    public <E extends h.b> E get(h.c<E> cVar) {
        return (E) e.a.a(this, cVar);
    }

    @Override // p30.a, p30.h
    public p30.h minusKey(h.c<?> cVar) {
        return e.a.b(this, cVar);
    }

    public String toString() {
        return s0.a(this) + '@' + s0.b(this);
    }
}
