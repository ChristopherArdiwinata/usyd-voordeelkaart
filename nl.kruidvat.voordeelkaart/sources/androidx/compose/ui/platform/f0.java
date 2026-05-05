package androidx.compose.ui.platform;

import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.adyen.threeds2.R;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import o4.r;

/* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0011\u0010\"\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/ui/platform/f0;", "Landroidx/compose/ui/platform/s2;", "Lf70/o0;", "Landroid/view/View;", "view", "Lc6/v0;", "textInputService", "coroutineScope", "<init>", "(Landroid/view/View;Lc6/v0;Lf70/o0;)V", "Landroidx/compose/ui/platform/o2;", "request", "", "a", "(Landroidx/compose/ui/platform/o2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "d", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "b", "Lc6/v0;", "c", "Lf70/o0;", "Lo4/r;", "Landroidx/compose/ui/platform/x1;", "Ljava/util/concurrent/atomic/AtomicReference;", "methodSessionMutex", "", "e", "()Z", "isReadyForConnection", "Lp30/h;", "getCoroutineContext", "()Lp30/h;", "coroutineContext", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 implements s2, f70.o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c6.v0 textInputService;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f70.o0 coroutineScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<r.a<x1>> methodSessionMutex = o4.r.a();

    /* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession", f = "AndroidPlatformTextInputSession.android.kt", l = {R.styleable.AppCompatTheme_homeAsUpIndicator}, m = "startInputMethod", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f4545a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f4547c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f4545a = obj;
            this.f4547c |= Integer.MIN_VALUE;
            return f0.this.a(null, this);
        }
    }

    /* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "it", "Landroidx/compose/ui/platform/x1;", "a", "(Lf70/o0;)Landroidx/compose/ui/platform/x1;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<f70.o0, x1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o2 f4548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f0 f4549c;

        /* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f0 f4550b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f0 f0Var) {
                super(0);
                this.f4550b = f0Var;
            }

            public final void a() {
                f70.p0.e(this.f4550b.coroutineScope, null, 1, null);
            }

            @Override // z30.a
            public /* bridge */ /* synthetic */ l30.j0 invoke() {
                a();
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o2 o2Var, f0 f0Var) {
            super(1);
            this.f4548b = o2Var;
            this.f4549c = f0Var;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final x1 invoke(f70.o0 o0Var) {
            return new x1(this.f4548b, new a(this.f4549c));
        }
    }

    /* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3", f = "AndroidPlatformTextInputSession.android.kt", l = {184}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/platform/x1;", "methodSession", "", "<anonymous>", "(Landroidx/compose/ui/platform/x1;)Ljava/lang/Void;"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<x1, Continuation<?>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f4551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f4553c;

        /* JADX INFO: compiled from: AndroidPlatformTextInputSession.android.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<Throwable, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x1 f4555b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ f0 f4556c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(x1 x1Var, f0 f0Var) {
                super(1);
                this.f4555b = x1Var;
                this.f4556c = f0Var;
            }

            public final void a(Throwable th2) {
                this.f4555b.d();
                this.f4556c.textInputService.f();
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(Throwable th2) {
                a(th2);
                return l30.j0.f45804a;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(x1 x1Var, Continuation<?> continuation) {
            return ((c) create(x1Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            c cVar = f0.this.new c(continuation);
            cVar.f4553c = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f4552b;
            if (i11 == 0) {
                l30.v.b(obj);
                x1 x1Var = (x1) this.f4553c;
                f0 f0Var = f0.this;
                this.f4553c = x1Var;
                this.f4551a = f0Var;
                this.f4552b = 1;
                f70.p pVar = new f70.p(q30.b.c(this), 1);
                pVar.B();
                f0Var.textInputService.e();
                pVar.v(new a(x1Var, f0Var));
                Object objU = pVar.u();
                if (objU == q30.b.f()) {
                    kotlin.coroutines.jvm.internal.h.c(this);
                }
                if (objU == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public f0(View view, c6.v0 v0Var, f70.o0 o0Var) {
        this.view = view;
        this.textInputService = v0Var;
        this.coroutineScope = o0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.platform.r2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(androidx.compose.ui.platform.o2 r6, kotlin.coroutines.Continuation<?> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.compose.ui.platform.f0.a
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.ui.platform.f0$a r0 = (androidx.compose.ui.platform.f0.a) r0
            int r1 = r0.f4547c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4547c = r1
            goto L18
        L13:
            androidx.compose.ui.platform.f0$a r0 = new androidx.compose.ui.platform.f0$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f4545a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f4547c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2d:
            l30.v.b(r7)
            goto L4a
        L31:
            l30.v.b(r7)
            java.util.concurrent.atomic.AtomicReference<o4.r$a<androidx.compose.ui.platform.x1>> r7 = r5.methodSessionMutex
            androidx.compose.ui.platform.f0$b r2 = new androidx.compose.ui.platform.f0$b
            r2.<init>(r6, r5)
            androidx.compose.ui.platform.f0$c r6 = new androidx.compose.ui.platform.f0$c
            r4 = 0
            r6.<init>(r4)
            r0.f4547c = r3
            java.lang.Object r6 = o4.r.d(r7, r2, r6, r0)
            if (r6 != r1) goto L4a
            return r1
        L4a:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.f0.a(androidx.compose.ui.platform.o2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final InputConnection d(EditorInfo outAttrs) {
        x1 x1Var = (x1) o4.r.c(this.methodSessionMutex);
        if (x1Var != null) {
            return x1Var.c(outAttrs);
        }
        return null;
    }

    public final boolean e() {
        x1 x1Var = (x1) o4.r.c(this.methodSessionMutex);
        return x1Var != null && x1Var.e();
    }

    @Override // f70.o0
    public p30.h getCoroutineContext() {
        return this.coroutineScope.getCoroutineContext();
    }

    @Override // androidx.compose.ui.platform.r2
    public View getView() {
        return this.view;
    }
}
