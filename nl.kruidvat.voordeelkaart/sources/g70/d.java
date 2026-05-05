package g70;

import android.os.Handler;
import android.os.Looper;
import com.adyen.threeds2.R;
import f40.k;
import f70.d2;
import f70.e1;
import f70.g1;
import f70.n;
import f70.n2;
import f70.x0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import p30.h;
import z30.l;

/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u000bJ#\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J%\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00103\u001a\u00020\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lg70/d;", "Lg70/e;", "Lf70/x0;", "Landroid/os/Handler;", "handler", "", "name", "", "invokeImmediately", "<init>", "(Landroid/os/Handler;Ljava/lang/String;Z)V", "(Landroid/os/Handler;Ljava/lang/String;)V", "Lp30/h;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Ll30/j0;", "d2", "(Lp30/h;Ljava/lang/Runnable;)V", "T1", "(Lp30/h;)Z", "R1", "", "timeMillis", "Lf70/n;", "continuation", "D0", "(JLf70/n;)V", "Lf70/g1;", "b1", "(JLjava/lang/Runnable;Lp30/h;)Lf70/g1;", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "Landroid/os/Handler;", "c", "Ljava/lang/String;", "d", "Z", "e", "Lg70/d;", "e2", "()Lg70/d;", "immediate", "kotlinx-coroutines-android"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d extends e implements x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Handler handler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean invokeImmediately;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final d immediate;

    private d(Handler handler, String str, boolean z11) {
        super(null);
        this.handler = handler;
        this.name = str;
        this.invokeImmediately = z11;
        this.immediate = z11 ? this : new d(handler, str, true);
    }

    private final void d2(h context, Runnable block) {
        d2.d(context, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        e1.b().R1(context, block);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f2(d dVar, Runnable runnable) {
        dVar.handler.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g2(n nVar, d dVar) {
        nVar.F(dVar, j0.f45804a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h2(d dVar, Runnable runnable, Throwable th2) {
        dVar.handler.removeCallbacks(runnable);
        return j0.f45804a;
    }

    @Override // f70.x0
    public void D0(long timeMillis, final n<? super j0> continuation) {
        final Runnable runnable = new Runnable() { // from class: g70.a
            @Override // java.lang.Runnable
            public final void run() {
                d.g2(continuation, this);
            }
        };
        if (this.handler.postDelayed(runnable, k.k(timeMillis, 4611686018427387903L))) {
            continuation.v(new l() { // from class: g70.b
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return d.h2(this.f31468a, runnable, (Throwable) obj);
                }
            });
        } else {
            d2(continuation.getContext(), runnable);
        }
    }

    @Override // f70.k0
    public void R1(h context, Runnable block) {
        if (this.handler.post(block)) {
            return;
        }
        d2(context, block);
    }

    @Override // f70.k0
    public boolean T1(h context) {
        return (this.invokeImmediately && s.e(Looper.myLooper(), this.handler.getLooper())) ? false : true;
    }

    @Override // g70.e, f70.x0
    public g1 b1(long timeMillis, final Runnable block, h context) {
        if (this.handler.postDelayed(block, k.k(timeMillis, 4611686018427387903L))) {
            return new g1() { // from class: g70.c
                @Override // f70.g1
                public final void d() {
                    d.f2(this.f31470a, block);
                }
            };
        }
        d2(context, block);
        return n2.f27544a;
    }

    @Override // g70.e
    /* JADX INFO: renamed from: e2, reason: from getter and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public d Z1() {
        return this.immediate;
    }

    public boolean equals(Object other) {
        if (!(other instanceof d)) {
            return false;
        }
        d dVar = (d) other;
        return dVar.handler == this.handler && dVar.invokeImmediately == this.invokeImmediately;
    }

    public int hashCode() {
        return System.identityHashCode(this.handler) ^ (this.invokeImmediately ? 1231 : 1237);
    }

    @Override // f70.k2, f70.k0
    /* JADX INFO: renamed from: toString */
    public String getName() {
        String strY1 = Y1();
        if (strY1 != null) {
            return strY1;
        }
        String string = this.name;
        if (string == null) {
            string = this.handler.toString();
        }
        if (!this.invokeImmediately) {
            return string;
        }
        return string + ".immediate";
    }

    public /* synthetic */ d(Handler handler, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i11 & 2) != 0 ? null : str);
    }

    public d(Handler handler, String str) {
        this(handler, str, false);
    }
}
