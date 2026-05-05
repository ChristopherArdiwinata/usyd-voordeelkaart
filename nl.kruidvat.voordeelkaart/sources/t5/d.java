package t5;

import android.os.CancellationSignal;
import com.adyen.threeds2.R;
import f70.b2;
import f70.k;
import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.u;
import l30.j0;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: ComposeScrollCaptureCallback.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lf70/o0;", "Landroid/os/CancellationSignal;", "signal", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "Lf70/b2;", "c", "(Lf70/o0;Landroid/os/CancellationSignal;Lz30/p;)Lf70/b2;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "cause", "Ll30/j0;", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements l<Throwable, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CancellationSignal f71065b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(CancellationSignal cancellationSignal) {
            super(1);
            this.f71065b = cancellationSignal;
        }

        public final void a(Throwable th2) {
            if (th2 != null) {
                this.f71065b.cancel();
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
            a(th2);
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b2 c(o0 o0Var, CancellationSignal cancellationSignal, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar) {
        final b2 b2VarD = k.d(o0Var, null, null, pVar, 3, null);
        b2VarD.W0(new a(cancellationSignal));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: t5.c
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                d.d(b2VarD);
            }
        });
        return b2VarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(b2 b2Var) {
        b2.a.a(b2Var, null, 1, null);
    }
}
