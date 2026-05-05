package f70;

import com.adyen.threeds2.R;
import f70.b2;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0016\u001a\u00020\u000f*\u00020\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0018\u001a\u00020\u000f*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001a\u001a\u00020\u000f*\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010\u001f\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 \"\u0015\u0010#\u001a\u00020\u0001*\u00020\u00128F¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u0015\u0010&\u001a\u00020\u0000*\u00020\u00128F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lf70/b2;", "", "invokeImmediately", "Lf70/f2;", "handler", "Lf70/g1;", "l", "(Lf70/b2;ZLf70/f2;)Lf70/g1;", "parent", "Lf70/a0;", "a", "(Lf70/b2;)Lf70/a0;", "handle", "h", "(Lf70/b2;Lf70/g1;)Lf70/g1;", "Ll30/j0;", "g", "(Lf70/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp30/h;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "d", "(Lp30/h;Ljava/util/concurrent/CancellationException;)V", "i", "(Lf70/b2;)V", "j", "(Lp30/h;)V", "", "message", "", "c", "(Lf70/b2;Ljava/lang/String;Ljava/lang/Throwable;)V", "n", "(Lp30/h;)Z", "isActive", "k", "(Lp30/h;)Lf70/b2;", "job", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/JobKt")
public final /* synthetic */ class e2 {

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.l<Throwable, l30.j0> {
        a(Object obj) {
            super(1, obj, f2.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Throwable th2) {
            m(th2);
            return l30.j0.f45804a;
        }

        public final void m(Throwable th2) {
            ((f2) this.receiver).x(th2);
        }
    }

    public static final a0 a(b2 b2Var) {
        return new c2(b2Var);
    }

    public static /* synthetic */ a0 b(b2 b2Var, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            b2Var = null;
        }
        return d2.a(b2Var);
    }

    public static final void c(b2 b2Var, String str, Throwable th2) {
        b2Var.k(p1.a(str, th2));
    }

    public static final void d(p30.h hVar, CancellationException cancellationException) {
        b2 b2Var = (b2) hVar.get(b2.INSTANCE);
        if (b2Var != null) {
            b2Var.k(cancellationException);
        }
    }

    public static /* synthetic */ void e(b2 b2Var, String str, Throwable th2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            th2 = null;
        }
        d2.c(b2Var, str, th2);
    }

    public static /* synthetic */ void f(p30.h hVar, CancellationException cancellationException, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cancellationException = null;
        }
        d2.d(hVar, cancellationException);
    }

    public static final Object g(b2 b2Var, Continuation<? super l30.j0> continuation) {
        b2.a.a(b2Var, null, 1, null);
        Object objX0 = b2Var.X0(continuation);
        return objX0 == q30.b.f() ? objX0 : l30.j0.f45804a;
    }

    public static final g1 h(b2 b2Var, g1 g1Var) {
        return m(b2Var, false, new i1(g1Var), 1, null);
    }

    public static final void i(b2 b2Var) {
        if (!b2Var.e()) {
            throw b2Var.S();
        }
    }

    public static final void j(p30.h hVar) {
        b2 b2Var = (b2) hVar.get(b2.INSTANCE);
        if (b2Var != null) {
            d2.i(b2Var);
        }
    }

    public static final b2 k(p30.h hVar) {
        b2 b2Var = (b2) hVar.get(b2.INSTANCE);
        if (b2Var != null) {
            return b2Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + hVar).toString());
    }

    public static final g1 l(b2 b2Var, boolean z11, f2 f2Var) {
        return b2Var instanceof g2 ? ((g2) b2Var).l0(z11, f2Var) : b2Var.h0(f2Var.w(), z11, new a(f2Var));
    }

    public static /* synthetic */ g1 m(b2 b2Var, boolean z11, f2 f2Var, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return d2.l(b2Var, z11, f2Var);
    }

    public static final boolean n(p30.h hVar) {
        b2 b2Var = (b2) hVar.get(b2.INSTANCE);
        if (b2Var != null) {
            return b2Var.e();
        }
        return true;
    }
}
