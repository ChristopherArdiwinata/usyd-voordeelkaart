package f70;

import com.adyen.threeds2.R;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p30.h;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 \u00042\u00020\u0001:\u0001(J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\t\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nH¦@¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0019\u001a\u00020\u00182\u0018\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0016H&¢\u0006\u0004\b\u0019\u0010\u001aJ=\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00062\u0018\u0010\u0017\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0016H'¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\bR\u0014\u0010\"\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\bR\u0014\u0010#\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\bR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00000$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lf70/b2;", "Lp30/h$b;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", m20.a.f49005b, "()Ljava/util/concurrent/CancellationException;", "", "start", "()Z", "cause", "Ll30/j0;", "k", "(Ljava/util/concurrent/CancellationException;)V", "Lf70/w;", "child", "Lf70/u;", "T0", "(Lf70/w;)Lf70/u;", "X0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lf70/g1;", "W0", "(Lz30/l;)Lf70/g1;", "onCancelling", "invokeImmediately", "h0", "(ZZLz30/l;)Lf70/g1;", "e", "isActive", "s", "isCompleted", "isCancelled", "Lw60/h;", "f", "()Lw60/h;", "children", "b", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b2 extends h.b {

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f27462a;

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static /* synthetic */ void a(b2 b2Var, CancellationException cancellationException, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i11 & 1) != 0) {
                cancellationException = null;
            }
            b2Var.k(cancellationException);
        }

        public static <R> R b(b2 b2Var, R r11, z30.p<? super R, ? super h.b, ? extends R> pVar) {
            return (R) h.b.a.a(b2Var, r11, pVar);
        }

        public static <E extends h.b> E c(b2 b2Var, h.c<E> cVar) {
            return (E) h.b.a.b(b2Var, cVar);
        }

        public static p30.h d(b2 b2Var, h.c<?> cVar) {
            return h.b.a.c(b2Var, cVar);
        }

        public static p30.h e(b2 b2Var, p30.h hVar) {
            return h.b.a.d(b2Var, hVar);
        }
    }

    /* JADX INFO: renamed from: f70.b2$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lf70/b2$b;", "Lp30/h$c;", "Lf70/b2;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion implements h.c<b2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f27462a = new Companion();

        private Companion() {
        }
    }

    CancellationException S();

    u T0(w child);

    g1 W0(z30.l<? super Throwable, l30.j0> handler);

    Object X0(Continuation<? super l30.j0> continuation);

    boolean e();

    w60.h<b2> f();

    g1 h0(boolean onCancelling, boolean invokeImmediately, z30.l<? super Throwable, l30.j0> handler);

    boolean isCancelled();

    void k(CancellationException cause);

    boolean s();

    boolean start();
}
