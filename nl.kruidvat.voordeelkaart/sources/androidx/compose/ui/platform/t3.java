package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import androidx.view.C1400h1;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import f70.b2;
import i70.l0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.AbstractC3818e0;
import kotlin.C3967z2;
import kotlin.C3968z3;
import kotlin.InterfaceC3959y1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: WindowRecomposer.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0011\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010\"&\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\",\u0010\u0019\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0003\"\u0004\b\u0017\u0010\u0018\"\u0018\u0010\u001c\u001a\u00020\u0000*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u001e\u0010!\u001a\u00020\u000e*\u00020\u00008@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Landroid/view/View;", "Lz3/e0;", "d", "(Landroid/view/View;)Lz3/e0;", "Landroid/content/Context;", "applicationContext", "Li70/p0;", "", "e", "(Landroid/content/Context;)Li70/p0;", "Lp30/h;", "coroutineContext", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lz3/z3;", "b", "(Landroid/view/View;Lp30/h;Landroidx/lifecycle/Lifecycle;)Lz3/z3;", "", "a", "Ljava/util/Map;", "animationScale", "value", "f", "i", "(Landroid/view/View;Lz3/e0;)V", "compositionContext", "g", "(Landroid/view/View;)Landroid/view/View;", "contentChild", "h", "(Landroid/view/View;)Lz3/z3;", "getWindowRecomposer$annotations", "(Landroid/view/View;)V", "windowRecomposer", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Context, i70.p0<Float>> f4859a = new LinkedHashMap();

    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/platform/t3$b", "Landroidx/lifecycle/v;", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$a;", "event", "Ll30/j0;", "g", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$a;)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC1415v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f70.o0 f4862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3967z2 f4863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C3968z3 f4864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.n0<i2> f4865d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ View f4866e;

        /* JADX INFO: compiled from: WindowRecomposer.android.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f4867a;

            static {
                int[] iArr = new int[Lifecycle.a.values().length];
                try {
                    iArr[Lifecycle.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Lifecycle.a.ON_START.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Lifecycle.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Lifecycle.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Lifecycle.a.ON_PAUSE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Lifecycle.a.ON_RESUME.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Lifecycle.a.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f4867a = iArr;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.t3$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WindowRecomposer.android.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", f = "WindowRecomposer.android.kt", l = {389}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0043b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f4868a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f4869b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.n0<i2> f4870c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ C3968z3 f4871d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ LifecycleOwner f4872e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ b f4873f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ View f4874g;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.t3$b$b$a */
            /* JADX INFO: compiled from: WindowRecomposer.android.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1", f = "WindowRecomposer.android.kt", l = {384}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f4875a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ i70.p0<Float> f4876b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ i2 f4877c;

                /* JADX INFO: renamed from: androidx.compose.ui.platform.t3$b$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: WindowRecomposer.android.kt */
                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "scaleFactor", "Ll30/j0;", "c", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {2, 0, 0})
                static final class C0044a<T> implements i70.h {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ i2 f4878a;

                    C0044a(i2 i2Var) {
                        this.f4878a = i2Var;
                    }

                    public final Object c(float f11, Continuation<? super l30.j0> continuation) {
                        this.f4878a.a(f11);
                        return l30.j0.f45804a;
                    }

                    @Override // i70.h
                    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                        return c(((Number) obj).floatValue(), continuation);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(i70.p0<Float> p0Var, i2 i2Var, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f4876b = p0Var;
                    this.f4877c = i2Var;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                    return new a(this.f4876b, this.f4877c, continuation);
                }

                @Override // z30.p
                public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                    return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f4875a;
                    if (i11 == 0) {
                        l30.v.b(obj);
                        i70.p0<Float> p0Var = this.f4876b;
                        C0044a c0044a = new C0044a(this.f4877c);
                        this.f4875a = 1;
                        if (p0Var.collect(c0044a, this) == objF) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0043b(kotlin.jvm.internal.n0<i2> n0Var, C3968z3 c3968z3, LifecycleOwner lifecycleOwner, b bVar, View view, Continuation<? super C0043b> continuation) {
                super(2, continuation);
                this.f4870c = n0Var;
                this.f4871d = c3968z3;
                this.f4872e = lifecycleOwner;
                this.f4873f = bVar;
                this.f4874g = view;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                C0043b c0043b = new C0043b(this.f4870c, this.f4871d, this.f4872e, this.f4873f, this.f4874g, continuation);
                c0043b.f4869b = obj;
                return c0043b;
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((C0043b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v12, types: [f70.b2] */
            /* JADX WARN: Type inference failed for: r1v15 */
            /* JADX WARN: Type inference failed for: r1v16 */
            /* JADX WARN: Type inference failed for: r1v17 */
            /* JADX WARN: Type inference failed for: r1v2, types: [f70.b2] */
            /* JADX WARN: Type inference failed for: r1v4 */
            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th2;
                ?? r12;
                f70.b2 b2VarD;
                Object objF = q30.b.f();
                ?? r13 = this.f4868a;
                try {
                    if (r13 == 0) {
                        l30.v.b(obj);
                        f70.o0 o0Var = (f70.o0) this.f4869b;
                        try {
                            i2 i2Var = this.f4870c.f45123a;
                            if (i2Var != null) {
                                i70.p0 p0VarE = t3.e(this.f4874g.getContext().getApplicationContext());
                                i2Var.a(((Number) p0VarE.getValue()).floatValue());
                                b2VarD = f70.k.d(o0Var, null, null, new a(p0VarE, i2Var, null), 3, null);
                            } else {
                                b2VarD = null;
                            }
                            C3968z3 c3968z3 = this.f4871d;
                            this.f4869b = b2VarD;
                            this.f4868a = 1;
                            r13 = b2VarD;
                            if (c3968z3.X0(this) == objF) {
                                return objF;
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            r12 = 0;
                            if (r12 != 0) {
                                b2.a.a(r12, null, 1, null);
                            }
                            this.f4872e.getLifecycle().d(this.f4873f);
                            throw th2;
                        }
                    } else {
                        if (r13 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        f70.b2 b2Var = (f70.b2) this.f4869b;
                        l30.v.b(obj);
                        r13 = b2Var;
                    }
                    if (r13 != 0) {
                        b2.a.a(r13, null, 1, null);
                    }
                    this.f4872e.getLifecycle().d(this.f4873f);
                    return l30.j0.f45804a;
                } catch (Throwable th4) {
                    th2 = th4;
                    r12 = r13;
                }
            }
        }

        b(f70.o0 o0Var, C3967z2 c3967z2, C3968z3 c3968z3, kotlin.jvm.internal.n0<i2> n0Var, View view) {
            this.f4862a = o0Var;
            this.f4863b = c3967z2;
            this.f4864c = c3968z3;
            this.f4865d = n0Var;
            this.f4866e = view;
        }

        @Override // androidx.view.InterfaceC1415v
        public void g(LifecycleOwner source, Lifecycle.a event) {
            switch (a.f4867a[event.ordinal()]) {
                case 1:
                    f70.k.d(this.f4862a, null, f70.q0.UNDISPATCHED, new C0043b(this.f4865d, this.f4864c, source, this, this.f4866e, null), 1, null);
                    return;
                case 2:
                    C3967z2 c3967z2 = this.f4863b;
                    if (c3967z2 != null) {
                        c3967z2.b();
                    }
                    this.f4864c.W0();
                    return;
                case 3:
                    this.f4864c.G0();
                    return;
                case 4:
                    this.f4864c.m0();
                    return;
                case 5:
                case 6:
                case 7:
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1", f = "WindowRecomposer.android.kt", l = {R.styleable.AppCompatTheme_tooltipFrameBackground, R.styleable.AppCompatTheme_windowFixedWidthMajor}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li70/h;", "", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super Float>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f4879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f4881c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ContentResolver f4882d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Uri f4883e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ d f4884f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ h70.g<l30.j0> f4885g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Context f4886h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ContentResolver contentResolver, Uri uri, d dVar, h70.g<l30.j0> gVar, Context context, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f4882d = contentResolver;
            this.f4883e = uri;
            this.f4884f = dVar;
            this.f4885g = gVar;
            this.f4886h = context;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f4882d, this.f4883e, this.f4884f, this.f4885g, this.f4886h, continuation);
            cVar.f4881c = obj;
            return cVar;
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super Float> hVar, Continuation<? super l30.j0> continuation) {
            return ((c) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
        
            if (r4.emit(r9, r8) == r0) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x0048, B:22:0x0058, B:24:0x0060, B:14:0x002d, B:17:0x0042), top: B:31:0x0008 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007f -> B:8:0x0019). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r8.f4880b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L31
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r8.f4879a
                h70.i r1 = (h70.i) r1
                java.lang.Object r4 = r8.f4881c
                i70.h r4 = (i70.h) r4
                l30.v.b(r9)     // Catch: java.lang.Throwable -> L1b
            L19:
                r9 = r4
                goto L48
            L1b:
                r9 = move-exception
                goto L8c
            L1d:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L25:
                java.lang.Object r1 = r8.f4879a
                h70.i r1 = (h70.i) r1
                java.lang.Object r4 = r8.f4881c
                i70.h r4 = (i70.h) r4
                l30.v.b(r9)     // Catch: java.lang.Throwable -> L1b
                goto L58
            L31:
                l30.v.b(r9)
                java.lang.Object r9 = r8.f4881c
                i70.h r9 = (i70.h) r9
                android.content.ContentResolver r1 = r8.f4882d
                android.net.Uri r4 = r8.f4883e
                r5 = 0
                androidx.compose.ui.platform.t3$d r6 = r8.f4884f
                r1.registerContentObserver(r4, r5, r6)
                h70.g<l30.j0> r1 = r8.f4885g     // Catch: java.lang.Throwable -> L1b
                h70.i r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1b
            L48:
                r8.f4881c = r9     // Catch: java.lang.Throwable -> L1b
                r8.f4879a = r1     // Catch: java.lang.Throwable -> L1b
                r8.f4880b = r3     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r4 = r1.a(r8)     // Catch: java.lang.Throwable -> L1b
                if (r4 != r0) goto L55
                goto L81
            L55:
                r7 = r4
                r4 = r9
                r9 = r7
            L58:
                java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L1b
                boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L1b
                if (r9 == 0) goto L82
                r1.next()     // Catch: java.lang.Throwable -> L1b
                android.content.Context r9 = r8.f4886h     // Catch: java.lang.Throwable -> L1b
                android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L1b
                java.lang.String r5 = "animator_duration_scale"
                r6 = 1065353216(0x3f800000, float:1.0)
                float r9 = android.provider.Settings.Global.getFloat(r9, r5, r6)     // Catch: java.lang.Throwable -> L1b
                java.lang.Float r9 = kotlin.coroutines.jvm.internal.b.c(r9)     // Catch: java.lang.Throwable -> L1b
                r8.f4881c = r4     // Catch: java.lang.Throwable -> L1b
                r8.f4879a = r1     // Catch: java.lang.Throwable -> L1b
                r8.f4880b = r2     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r9 = r4.emit(r9, r8)     // Catch: java.lang.Throwable -> L1b
                if (r9 != r0) goto L19
            L81:
                return r0
            L82:
                android.content.ContentResolver r9 = r8.f4882d
                androidx.compose.ui.platform.t3$d r0 = r8.f4884f
                r9.unregisterContentObserver(r0)
                l30.j0 r9 = l30.j0.f45804a
                return r9
            L8c:
                android.content.ContentResolver r0 = r8.f4882d
                androidx.compose.ui.platform.t3$d r1 = r8.f4884f
                r0.unregisterContentObserver(r1)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.t3.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/platform/t3$d", "Landroid/database/ContentObserver;", "", "selfChange", "Landroid/net/Uri;", "uri", "Ll30/j0;", "onChange", "(ZLandroid/net/Uri;)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h70.g<l30.j0> f4887a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(h70.g<l30.j0> gVar, Handler handler) {
            super(handler);
            this.f4887a = gVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange, Uri uri) {
            this.f4887a.a(l30.j0.f45804a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [p30.h] */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, androidx.compose.ui.platform.i2] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r10v3, types: [p30.h] */
    public static final C3968z3 b(View view, p30.h hVar, Lifecycle lifecycle) {
        C3967z2 c3967z2;
        if (hVar.get(p30.e.INSTANCE) == null || hVar.get(InterfaceC3959y1.INSTANCE) == null) {
            hVar = h0.INSTANCE.a().plus(hVar);
        }
        InterfaceC3959y1 interfaceC3959y1 = (InterfaceC3959y1) hVar.get(InterfaceC3959y1.INSTANCE);
        if (interfaceC3959y1 != null) {
            C3967z2 c3967z22 = new C3967z2(interfaceC3959y1);
            c3967z22.a();
            c3967z2 = c3967z22;
        } else {
            c3967z2 = null;
        }
        kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        o4.n nVar = (o4.n) hVar.get(o4.n.INSTANCE);
        ?? r02 = nVar;
        if (nVar == null) {
            ?? i2Var = new i2();
            n0Var.f45123a = i2Var;
            r02 = i2Var;
        }
        p30.h hVarPlus = hVar.plus(c3967z2 != null ? c3967z2 : p30.i.f60821a).plus(r02);
        C3968z3 c3968z3 = new C3968z3(hVarPlus);
        c3968z3.G0();
        f70.o0 o0VarA = f70.p0.a(hVarPlus);
        if (lifecycle == null) {
            LifecycleOwner lifecycleOwnerA = C1400h1.a(view);
            lifecycle = lifecycleOwnerA != null ? lifecycleOwnerA.getLifecycle() : null;
        }
        if (lifecycle != null) {
            view.addOnAttachStateChangeListener(new a(view, c3968z3));
            lifecycle.a(new b(o0VarA, c3967z2, c3968z3, n0Var, view));
            return c3968z3;
        }
        k5.a.d("ViewTreeLifecycleOwner not found from " + view);
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ C3968z3 c(View view, p30.h hVar, Lifecycle lifecycle, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hVar = p30.i.f60821a;
        }
        if ((i11 & 2) != 0) {
            lifecycle = null;
        }
        return b(view, hVar, lifecycle);
    }

    public static final AbstractC3818e0 d(View view) {
        AbstractC3818e0 abstractC3818e0F = f(view);
        if (abstractC3818e0F != null) {
            return abstractC3818e0F;
        }
        Object parent = view.getParent();
        while (abstractC3818e0F == null && (parent instanceof View)) {
            View view2 = (View) parent;
            abstractC3818e0F = f(view2);
            parent = r7.b.a(view2);
        }
        return abstractC3818e0F;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i70.p0<Float> e(Context context) {
        i70.p0<Float> p0Var;
        Map<Context, i70.p0<Float>> map = f4859a;
        synchronized (map) {
            try {
                i70.p0<Float> p0VarV = map.get(context);
                if (p0VarV == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    h70.g gVarB = h70.j.b(-1, null, null, 6, null);
                    p0VarV = i70.i.V(i70.i.F(new c(contentResolver, uriFor, new d(gVarB, j7.h.a(Looper.getMainLooper())), gVarB, context, null)), f70.p0.b(), l0.Companion.b(i70.l0.INSTANCE, 0L, 0L, 3, null), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    map.put(context, p0VarV);
                }
                p0Var = p0VarV;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return p0Var;
    }

    public static final AbstractC3818e0 f(View view) {
        Object tag = view.getTag(o4.o.G);
        if (tag instanceof AbstractC3818e0) {
            return (AbstractC3818e0) tag;
        }
        return null;
    }

    private static final View g(View view) {
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            if (view2.getId() == 16908290) {
                break;
            }
            parent = view2.getParent();
            view = view2;
        }
        return view;
    }

    public static final C3968z3 h(View view) {
        if (!view.isAttachedToWindow()) {
            k5.a.c("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        View viewG = g(view);
        AbstractC3818e0 abstractC3818e0F = f(viewG);
        if (abstractC3818e0F == null) {
            return s3.f4840a.a(viewG);
        }
        if (abstractC3818e0F instanceof C3968z3) {
            return (C3968z3) abstractC3818e0F;
        }
        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
    }

    public static final void i(View view, AbstractC3818e0 abstractC3818e0) {
        view.setTag(o4.o.G, abstractC3818e0);
    }

    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/ui/platform/t3$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "Ll30/j0;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f4860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3968z3 f4861b;

        a(View view, C3968z3 c3968z3) {
            this.f4860a = view;
            this.f4861b = c3968z3;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v11) {
            this.f4860a.removeOnAttachStateChangeListener(this);
            this.f4861b.m0();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v11) {
        }
    }
}
