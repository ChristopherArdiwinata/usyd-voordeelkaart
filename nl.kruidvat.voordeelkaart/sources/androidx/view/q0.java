package androidx.view;

import androidx.view.Lifecycle;
import com.adyen.threeds2.R;
import f70.b2;
import f70.e1;
import f70.i;
import f70.k;
import f70.k2;
import f70.n;
import f70.o0;
import f70.p0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import l30.v;
import q30.b;
import z30.p;

/* JADX INFO: compiled from: RepeatOnLifecycle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a@\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0086@¢\u0006\u0004\b\t\u0010\n\u001a@\u0010\f\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0086@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/lifecycle/Lifecycle;", "Landroidx/lifecycle/Lifecycle$State;", "state", "Lkotlin/Function2;", "Lf70/o0;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "a", "(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/LifecycleOwner;", "b", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lifecycle-runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q0 {

    /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
    @f(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingLeft}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f7719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Lifecycle f7720c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Lifecycle.State f7721d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ p<o0, Continuation<? super j0>, Object> f7722e;

        /* JADX INFO: renamed from: androidx.lifecycle.q0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
        @f(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", l = {161}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0098a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f7723a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f7724b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f7725c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f7726d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f7727e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f7728f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int f7729g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ Lifecycle f7730h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ Lifecycle.State f7731i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ o0 f7732j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ p<o0, Continuation<? super j0>, Object> f7733k;

            /* JADX INFO: renamed from: androidx.lifecycle.q0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0099a implements InterfaceC1415v {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Lifecycle.a f7734a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ n0<b2> f7735b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ o0 f7736c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ Lifecycle.a f7737d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ n<j0> f7738e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ o70.a f7739f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                final /* synthetic */ p<o0, Continuation<? super j0>, Object> f7740g;

                /* JADX INFO: renamed from: androidx.lifecycle.q0$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
                @f(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {166, 110}, m = "invokeSuspend", v = 1)
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
                static final class C0100a extends m implements p<o0, Continuation<? super j0>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    Object f7741a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    Object f7742b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    int f7743c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    final /* synthetic */ o70.a f7744d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    final /* synthetic */ p<o0, Continuation<? super j0>, Object> f7745e;

                    /* JADX INFO: renamed from: androidx.lifecycle.q0$a$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
                    @f(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {110}, m = "invokeSuspend", v = 1)
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
                    static final class C0101a extends m implements p<o0, Continuation<? super j0>, Object> {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        int f7746a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        private /* synthetic */ Object f7747b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        final /* synthetic */ p<o0, Continuation<? super j0>, Object> f7748c;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        C0101a(p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super C0101a> continuation) {
                            super(2, continuation);
                            this.f7748c = pVar;
                        }

                        @Override // kotlin.coroutines.jvm.internal.a
                        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                            C0101a c0101a = new C0101a(this.f7748c, continuation);
                            c0101a.f7747b = obj;
                            return c0101a;
                        }

                        @Override // z30.p
                        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                            return ((C0101a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.a
                        public final Object invokeSuspend(Object obj) {
                            Object objF = b.f();
                            int i11 = this.f7746a;
                            if (i11 == 0) {
                                v.b(obj);
                                o0 o0Var = (o0) this.f7747b;
                                p<o0, Continuation<? super j0>, Object> pVar = this.f7748c;
                                this.f7746a = 1;
                                if (pVar.invoke(o0Var, this) == objF) {
                                    return objF;
                                }
                            } else {
                                if (i11 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                v.b(obj);
                            }
                            return j0.f45804a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0100a(o70.a aVar, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super C0100a> continuation) {
                        super(2, continuation);
                        this.f7744d = aVar;
                        this.f7745e = pVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                        return new C0100a(this.f7744d, this.f7745e, continuation);
                    }

                    @Override // z30.p
                    public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                        return ((C0100a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        o70.a aVar;
                        p<o0, Continuation<? super j0>, Object> pVar;
                        o70.a aVar2;
                        Throwable th2;
                        Object objF = b.f();
                        int i11 = this.f7743c;
                        try {
                            if (i11 == 0) {
                                v.b(obj);
                                aVar = this.f7744d;
                                pVar = this.f7745e;
                                this.f7741a = aVar;
                                this.f7742b = pVar;
                                this.f7743c = 1;
                                if (aVar.g(null, this) != objF) {
                                }
                                return objF;
                            }
                            if (i11 != 1) {
                                if (i11 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                aVar2 = (o70.a) this.f7741a;
                                try {
                                    v.b(obj);
                                    j0 j0Var = j0.f45804a;
                                    aVar2.k(null);
                                    return j0.f45804a;
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    aVar2.k(null);
                                    throw th2;
                                }
                            }
                            pVar = (p) this.f7742b;
                            o70.a aVar3 = (o70.a) this.f7741a;
                            v.b(obj);
                            aVar = aVar3;
                            C0101a c0101a = new C0101a(pVar, null);
                            this.f7741a = aVar;
                            this.f7742b = null;
                            this.f7743c = 2;
                            if (p0.f(c0101a, this) != objF) {
                                aVar2 = aVar;
                                j0 j0Var2 = j0.f45804a;
                                aVar2.k(null);
                                return j0.f45804a;
                            }
                            return objF;
                        } catch (Throwable th4) {
                            aVar2 = aVar;
                            th2 = th4;
                            aVar2.k(null);
                            throw th2;
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                C0099a(Lifecycle.a aVar, n0<b2> n0Var, o0 o0Var, Lifecycle.a aVar2, n<? super j0> nVar, o70.a aVar3, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar) {
                    this.f7734a = aVar;
                    this.f7735b = n0Var;
                    this.f7736c = o0Var;
                    this.f7737d = aVar2;
                    this.f7738e = nVar;
                    this.f7739f = aVar3;
                    this.f7740g = pVar;
                }

                /* JADX WARN: Type inference failed for: r9v5, types: [T, f70.b2] */
                @Override // androidx.view.InterfaceC1415v
                public final void g(LifecycleOwner lifecycleOwner, Lifecycle.a event) {
                    s.i(lifecycleOwner, "<unused var>");
                    s.i(event, "event");
                    if (event == this.f7734a) {
                        this.f7735b.f45123a = k.d(this.f7736c, null, null, new C0100a(this.f7739f, this.f7740g, null), 3, null);
                        return;
                    }
                    if (event == this.f7737d) {
                        b2 b2Var = this.f7735b.f45123a;
                        if (b2Var != null) {
                            b2.a.a(b2Var, null, 1, null);
                        }
                        this.f7735b.f45123a = null;
                    }
                    if (event == Lifecycle.a.ON_DESTROY) {
                        n<j0> nVar = this.f7738e;
                        u.Companion companion = u.INSTANCE;
                        nVar.resumeWith(u.b(j0.f45804a));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0098a(Lifecycle lifecycle, Lifecycle.State state, o0 o0Var, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super C0098a> continuation) {
                super(2, continuation);
                this.f7730h = lifecycle;
                this.f7731i = state;
                this.f7732j = o0Var;
                this.f7733k = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0098a(this.f7730h, this.f7731i, this.f7732j, this.f7733k, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0098a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00b8  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00c6  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00cf  */
            /* JADX WARN: Removed duplicated region for block: B:45:? A[SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r4v3, types: [T, androidx.lifecycle.q0$a$a$a, java.lang.Object] */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 213
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.q0.a.C0098a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Lifecycle lifecycle, Lifecycle.State state, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f7720c = lifecycle;
            this.f7721d = state;
            this.f7722e = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f7720c, this.f7721d, this.f7722e, continuation);
            aVar.f7719b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f7718a;
            if (i11 == 0) {
                v.b(obj);
                o0 o0Var = (o0) this.f7719b;
                k2 k2VarZ1 = e1.c().Z1();
                C0098a c0098a = new C0098a(this.f7720c, this.f7721d, o0Var, this.f7722e, null);
                this.f7718a = 1;
                if (i.g(k2VarZ1, c0098a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public static final Object a(Lifecycle lifecycle, Lifecycle.State state, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation) {
        if (state == Lifecycle.State.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
            return j0.f45804a;
        }
        Object objF = p0.f(new a(lifecycle, state, pVar, null), continuation);
        return objF == b.f() ? objF : j0.f45804a;
    }

    public static final Object b(LifecycleOwner lifecycleOwner, Lifecycle.State state, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation) {
        Object objA = a(lifecycleOwner.getLifecycle(), state, pVar, continuation);
        return objA == b.f() ? objA : j0.f45804a;
    }
}
