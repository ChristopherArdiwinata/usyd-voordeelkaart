package v8;

import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.q0;
import com.adyen.threeds2.R;
import f70.o0;
import i70.g;
import i70.p0;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.InterfaceC3856j3;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import p30.h;
import p30.i;
import z30.p;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aK\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\f\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aI\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"T", "Li70/p0;", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroidx/lifecycle/Lifecycle$State;", "minActiveState", "Lp30/h;", "context", "Lz3/t5;", "c", "(Li70/p0;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;Lp30/h;Lz3/q;II)Lz3/t5;", "Li70/g;", "initialValue", "b", "(Li70/g;Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;Lp30/h;Lz3/q;II)Lz3/t5;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "a", "(Li70/g;Ljava/lang/Object;Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Lp30/h;Lz3/q;II)Lz3/t5;", "lifecycle-runtime-compose"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: v8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FlowExt.kt */
    @f(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1", f = "FlowExt.kt", l = {177}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lz3/j3;", "Ll30/j0;", "<anonymous>", "(Lz3/j3;)V"}, k = 3, mv = {2, 0, 0})
    static final class C1181a<T> extends m implements p<InterfaceC3856j3<T>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f80285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f80286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Lifecycle f80287c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Lifecycle.State f80288d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ h f80289e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ g<T> f80290f;

        /* JADX INFO: renamed from: v8.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowExt.kt */
        @f(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1", f = "FlowExt.kt", l = {179, 181}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C1182a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f80291a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f80292b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g<T> f80293c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ InterfaceC3856j3<T> f80294d;

            /* JADX INFO: renamed from: v8.a$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C1183a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ InterfaceC3856j3<T> f80295a;

                C1183a(InterfaceC3856j3<T> interfaceC3856j3) {
                    this.f80295a = interfaceC3856j3;
                }

                @Override // i70.h
                public final Object emit(T t11, Continuation<? super j0> continuation) {
                    this.f80295a.setValue(t11);
                    return j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: v8.a$a$a$b */
            /* JADX INFO: compiled from: FlowExt.kt */
            @f(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2", f = "FlowExt.kt", l = {182}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f80296a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ g<T> f80297b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ InterfaceC3856j3<T> f80298c;

                /* JADX INFO: renamed from: v8.a$a$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FlowExt.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class C1184a<T> implements i70.h {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ InterfaceC3856j3<T> f80299a;

                    C1184a(InterfaceC3856j3<T> interfaceC3856j3) {
                        this.f80299a = interfaceC3856j3;
                    }

                    @Override // i70.h
                    public final Object emit(T t11, Continuation<? super j0> continuation) {
                        this.f80299a.setValue(t11);
                        return j0.f45804a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(g<? extends T> gVar, InterfaceC3856j3<T> interfaceC3856j3, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f80297b = gVar;
                    this.f80298c = interfaceC3856j3;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f80297b, this.f80298c, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f80296a;
                    if (i11 == 0) {
                        v.b(obj);
                        g<T> gVar = this.f80297b;
                        C1184a c1184a = new C1184a(this.f80298c);
                        this.f80296a = 1;
                        if (gVar.collect(c1184a, this) == objF) {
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
            C1182a(h hVar, g<? extends T> gVar, InterfaceC3856j3<T> interfaceC3856j3, Continuation<? super C1182a> continuation) {
                super(2, continuation);
                this.f80292b = hVar;
                this.f80293c = gVar;
                this.f80294d = interfaceC3856j3;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C1182a(this.f80292b, this.f80293c, this.f80294d, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C1182a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
            
                if (r7.collect(r1, r6) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
            
                if (f70.i.g(r7, r1, r6) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
            
                return r0;
             */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r6.f80291a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1b
                    if (r1 == r3) goto L17
                    if (r1 != r2) goto Lf
                    goto L17
                Lf:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L17:
                    l30.v.b(r7)
                    goto L4f
                L1b:
                    l30.v.b(r7)
                    p30.h r7 = r6.f80292b
                    p30.i r1 = p30.i.f60821a
                    boolean r7 = kotlin.jvm.internal.s.e(r7, r1)
                    if (r7 == 0) goto L3a
                    i70.g<T> r7 = r6.f80293c
                    v8.a$a$a$a r1 = new v8.a$a$a$a
                    z3.j3<T> r2 = r6.f80294d
                    r1.<init>(r2)
                    r6.f80291a = r3
                    java.lang.Object r7 = r7.collect(r1, r6)
                    if (r7 != r0) goto L4f
                    goto L4e
                L3a:
                    p30.h r7 = r6.f80292b
                    v8.a$a$a$b r1 = new v8.a$a$a$b
                    i70.g<T> r3 = r6.f80293c
                    z3.j3<T> r4 = r6.f80294d
                    r5 = 0
                    r1.<init>(r3, r4, r5)
                    r6.f80291a = r2
                    java.lang.Object r7 = f70.i.g(r7, r1, r6)
                    if (r7 != r0) goto L4f
                L4e:
                    return r0
                L4f:
                    l30.j0 r7 = l30.j0.f45804a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: v8.a.C1181a.C1182a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C1181a(Lifecycle lifecycle, Lifecycle.State state, h hVar, g<? extends T> gVar, Continuation<? super C1181a> continuation) {
            super(2, continuation);
            this.f80287c = lifecycle;
            this.f80288d = state;
            this.f80289e = hVar;
            this.f80290f = gVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3856j3<T> interfaceC3856j3, Continuation<? super j0> continuation) {
            return ((C1181a) create(interfaceC3856j3, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            C1181a c1181a = new C1181a(this.f80287c, this.f80288d, this.f80289e, this.f80290f, continuation);
            c1181a.f80286b = obj;
            return c1181a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f80285a;
            if (i11 == 0) {
                v.b(obj);
                InterfaceC3856j3 interfaceC3856j3 = (InterfaceC3856j3) this.f80286b;
                Lifecycle lifecycle = this.f80287c;
                Lifecycle.State state = this.f80288d;
                C1182a c1182a = new C1182a(this.f80289e, this.f80290f, interfaceC3856j3, null);
                this.f80285a = 1;
                if (q0.a(lifecycle, state, c1182a, this) == objF) {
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

    public static final <T> InterfaceC3928t5<T> a(g<? extends T> gVar, T t11, Lifecycle lifecycle, Lifecycle.State state, h hVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 4) != 0) {
            state = Lifecycle.State.STARTED;
        }
        Lifecycle.State state2 = state;
        if ((i12 & 8) != 0) {
            hVar = i.f60821a;
        }
        h hVar2 = hVar;
        if (C3804c0.m()) {
            C3804c0.q(1977777920, i11, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:174)");
        }
        Object[] objArr = {gVar, lifecycle, state2, hVar2};
        boolean zG = interfaceC3901q.G(lifecycle) | ((((i11 & 7168) ^ 3072) > 2048 && interfaceC3901q.d(state2.ordinal())) || (i11 & 3072) == 2048) | interfaceC3901q.G(hVar2) | interfaceC3901q.G(gVar);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            C1181a c1181a = new C1181a(lifecycle, state2, hVar2, gVar, null);
            interfaceC3901q.w(c1181a);
            objE = c1181a;
        }
        InterfaceC3928t5<T> interfaceC3928t5N = C3837g5.n(t11, objArr, (p) objE, interfaceC3901q, (i11 >> 3) & 14);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5N;
    }

    public static final <T> InterfaceC3928t5<T> b(g<? extends T> gVar, T t11, LifecycleOwner lifecycleOwner, Lifecycle.State state, h hVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 2) != 0) {
            lifecycleOwner = (LifecycleOwner) interfaceC3901q.Q(c.c());
        }
        if ((i12 & 4) != 0) {
            state = Lifecycle.State.STARTED;
        }
        Lifecycle.State state2 = state;
        if ((i12 & 8) != 0) {
            hVar = i.f60821a;
        }
        h hVar2 = hVar;
        if (C3804c0.m()) {
            C3804c0.q(-1485997211, i11, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:138)");
        }
        InterfaceC3928t5<T> interfaceC3928t5A = a(gVar, t11, lifecycleOwner.getLifecycle(), state2, hVar2, interfaceC3901q, (i11 & 14) | (((i11 >> 3) & 8) << 3) | (i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (i11 & 7168) | (57344 & i11), 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5A;
    }

    public static final <T> InterfaceC3928t5<T> c(p0<? extends T> p0Var, LifecycleOwner lifecycleOwner, Lifecycle.State state, h hVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            lifecycleOwner = (LifecycleOwner) interfaceC3901q.Q(c.c());
        }
        if ((i12 & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        Lifecycle.State state2 = state;
        if ((i12 & 4) != 0) {
            hVar = i.f60821a;
        }
        h hVar2 = hVar;
        if (C3804c0.m()) {
            C3804c0.q(743249048, i11, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:62)");
        }
        int i13 = i11 << 3;
        InterfaceC3928t5<T> interfaceC3928t5A = a(p0Var, p0Var.getValue(), lifecycleOwner.getLifecycle(), state2, hVar2, interfaceC3901q, (i11 & 14) | (i13 & 7168) | (i13 & 57344), 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5A;
    }
}
