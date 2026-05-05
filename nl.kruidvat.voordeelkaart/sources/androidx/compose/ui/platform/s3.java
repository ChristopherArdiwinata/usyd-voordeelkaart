package androidx.compose.ui.platform;

import android.view.View;
import com.adyen.threeds2.R;
import f70.b2;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C3968z3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: WindowRecomposer.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/platform/s3;", "", "<init>", "()V", "Landroid/view/View;", "rootView", "Lz3/z3;", "a", "(Landroid/view/View;)Lz3/z3;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/platform/r3;", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "factory", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s3 f4840a = new s3();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final AtomicReference<r3> factory = new AtomicReference<>(r3.INSTANCE.c());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4842c = 8;

    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1", f = "WindowRecomposer.android.kt", l = {228}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3968z3 f4845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4846c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C3968z3 c3968z3, View view, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f4845b = c3968z3;
            this.f4846c = view;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f4845b, this.f4846c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            View view;
            Object objF = q30.b.f();
            int i11 = this.f4844a;
            try {
                if (i11 == 0) {
                    l30.v.b(obj);
                    C3968z3 c3968z3 = this.f4845b;
                    this.f4844a = 1;
                    if (c3968z3.B0(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                if (t3.f(view) == this.f4845b) {
                    t3.i(this.f4846c, null);
                }
                return l30.j0.f45804a;
            } finally {
                if (t3.f(this.f4846c) == this.f4845b) {
                    t3.i(this.f4846c, null);
                }
            }
        }
    }

    private s3() {
    }

    public final C3968z3 a(View rootView) {
        C3968z3 c3968z3A = factory.get().a(rootView);
        t3.i(rootView, c3968z3A);
        rootView.addOnAttachStateChangeListener(new a(f70.k.d(f70.u1.f27567a, g70.g.g(rootView.getHandler(), "windowRecomposer cleanup").Z1(), null, new b(c3968z3A, rootView, null), 2, null)));
        return c3968z3A;
    }

    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/ui/platform/s3$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "Ll30/j0;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f70.b2 f4843a;

        a(f70.b2 b2Var) {
            this.f4843a = b2Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v11) {
            v11.removeOnAttachStateChangeListener(this);
            b2.a.a(this.f4843a, null, 1, null);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v11) {
        }
    }
}
