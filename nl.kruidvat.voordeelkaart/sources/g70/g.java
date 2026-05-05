package g70;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.adyen.threeds2.R;
import f70.e1;
import f70.n;
import f70.p;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.internal.s;
import l30.u;
import l30.v;

/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0010\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\f\u0010\r\u001a\u0010\u0010\u000e\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000e\u0010\r\u001a\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\"\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001a\u0010\u001b\"\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroid/os/Handler;", "", "name", "Lg70/e;", "g", "(Landroid/os/Handler;Ljava/lang/String;)Lg70/e;", "Landroid/os/Looper;", "", "async", "d", "(Landroid/os/Looper;Z)Landroid/os/Handler;", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "Lf70/n;", "cont", "Ll30/j0;", "j", "(Lf70/n;)V", "Landroid/view/Choreographer;", "choreographer", "h", "(Landroid/view/Choreographer;Lf70/n;)V", "a", "Lg70/e;", "getMain$annotations", "()V", "Main", "Landroid/view/Choreographer;", "kotlinx-coroutines-android"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f31477a;
    private static volatile Choreographer choreographer;

    /* JADX INFO: compiled from: HandlerDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n<Long> f31478a;

        /* JADX WARN: Multi-variable type inference failed */
        a(n<? super Long> nVar) {
            this.f31478a = nVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g.j(this.f31478a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object objB;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        try {
            u.Companion companion = u.INSTANCE;
            objB = u.b(new d(d(Looper.getMainLooper(), true), objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0));
        } catch (Throwable th2) {
            u.Companion companion2 = u.INSTANCE;
            objB = u.b(v.a(th2));
        }
        f31477a = (e) (u.g(objB) ? null : objB);
    }

    public static final Handler d(Looper looper, boolean z11) throws IllegalAccessException, InvocationTargetException {
        if (!z11) {
            return new Handler(looper);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            s.g(objInvoke, "null cannot be cast to non-null type android.os.Handler");
            return (Handler) objInvoke;
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }

    public static final Object e(Continuation<? super Long> continuation) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            return f(continuation);
        }
        p pVar = new p(q30.b.c(continuation), 1);
        pVar.B();
        h(choreographer2, pVar);
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            h.c(continuation);
        }
        return objU;
    }

    private static final Object f(Continuation<? super Long> continuation) {
        p pVar = new p(q30.b.c(continuation), 1);
        pVar.B();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            j(pVar);
        } else {
            e1.c().R1(pVar.getContext(), new a(pVar));
        }
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            h.c(continuation);
        }
        return objU;
    }

    public static final e g(Handler handler, String str) {
        return new d(handler, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Choreographer choreographer2, final n<? super Long> nVar) {
        choreographer2.postFrameCallback(new Choreographer.FrameCallback() { // from class: g70.f
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j11) {
                g.i(nVar, j11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(n nVar, long j11) {
        nVar.F(e1.c(), Long.valueOf(j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(n<? super Long> nVar) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            choreographer2 = Choreographer.getInstance();
            s.f(choreographer2);
            choreographer = choreographer2;
        }
        h(choreographer2, nVar);
    }
}
