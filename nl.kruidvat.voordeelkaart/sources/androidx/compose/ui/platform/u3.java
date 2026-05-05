package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.ui.platform.r;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import java.util.Set;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.InterfaceC3811d0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Wrapper.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/compose/ui/platform/u3;", "Lz3/d0;", "Landroidx/lifecycle/v;", "", "Landroidx/compose/ui/platform/r;", "owner", "original", "<init>", "(Landroidx/compose/ui/platform/r;Lz3/d0;)V", "Lkotlin/Function0;", "Ll30/j0;", "content", "z", "(Lz30/p;)V", "d", "()V", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$a;", "event", "g", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$a;)V", "a", "Landroidx/compose/ui/platform/r;", "F", "()Landroidx/compose/ui/platform/r;", "b", "Lz3/d0;", "E", "()Lz3/d0;", "", "c", "Z", "disposed", "Landroidx/lifecycle/Lifecycle;", "Landroidx/lifecycle/Lifecycle;", "addedToLifecycle", "e", "Lz30/p;", "lastContent", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class u3 implements InterfaceC3811d0, InterfaceC1415v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final r owner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3811d0 original;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean disposed;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Lifecycle addedToLifecycle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> lastContent = b1.f4457a.a();

    /* JADX INFO: compiled from: Wrapper.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/platform/r$c;", "it", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/r$c;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<r.c, l30.j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f4948c;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.u3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Wrapper.android.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 0, 0})
        static final class C0045a extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ u3 f4949b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f4950c;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.u3$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Wrapper.android.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1$1", f = "Wrapper.android.kt", l = {138}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0046a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f4951a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ u3 f4952b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0046a(u3 u3Var, Continuation<? super C0046a> continuation) {
                    super(2, continuation);
                    this.f4952b = u3Var;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                    return new C0046a(this.f4952b, continuation);
                }

                @Override // z30.p
                public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                    return ((C0046a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f4951a;
                    if (i11 == 0) {
                        l30.v.b(obj);
                        r owner = this.f4952b.getOwner();
                        this.f4951a = 1;
                        if (owner.r0(this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                    }
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.u3$a$a$b */
            /* JADX INFO: compiled from: Wrapper.android.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$2$1", f = "Wrapper.android.kt", l = {139}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f4953a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ u3 f4954b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(u3 u3Var, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f4954b = u3Var;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f4954b, continuation);
                }

                @Override // z30.p
                public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                    return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f4953a;
                    if (i11 == 0) {
                        l30.v.b(obj);
                        r owner = this.f4954b.getOwner();
                        this.f4953a = 1;
                        if (owner.s0(this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                    }
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.u3$a$a$c */
            /* JADX INFO: compiled from: Wrapper.android.kt */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 0, 0})
            static final class c extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ u3 f4955b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f4956c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                c(u3 u3Var, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
                    super(2);
                    this.f4955b = u3Var;
                    this.f4956c = pVar;
                }

                public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                    if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                        interfaceC3901q.N();
                        return;
                    }
                    if (C3804c0.m()) {
                        C3804c0.q(-280240369, i11, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous>.<anonymous> (Wrapper.android.kt:141)");
                    }
                    AndroidCompositionLocals_androidKt.a(this.f4955b.getOwner(), this.f4956c, interfaceC3901q, 0);
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                }

                @Override // z30.p
                public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
                    a(interfaceC3901q, num.intValue());
                    return l30.j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0045a(u3 u3Var, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
                super(2);
                this.f4949b = u3Var;
                this.f4950c = pVar;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(1330788943, i11, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous> (Wrapper.android.kt:125)");
                }
                r owner = this.f4949b.getOwner();
                int i12 = o4.o.L;
                Object tag = owner.getTag(i12);
                Set<n4.g> set = kotlin.jvm.internal.u0.q(tag) ? (Set) tag : null;
                if (set == null) {
                    Object parent = this.f4949b.getOwner().getParent();
                    View view = parent instanceof View ? (View) parent : null;
                    Object tag2 = view != null ? view.getTag(i12) : null;
                    set = kotlin.jvm.internal.u0.q(tag2) ? (Set) tag2 : null;
                }
                if (set != null) {
                    set.add(interfaceC3901q.F());
                    interfaceC3901q.A();
                }
                r owner2 = this.f4949b.getOwner();
                boolean zG = interfaceC3901q.G(this.f4949b);
                u3 u3Var = this.f4949b;
                Object objE = interfaceC3901q.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new C0046a(u3Var, null);
                    interfaceC3901q.w(objE);
                }
                C3833g1.f(owner2, (z30.p) objE, interfaceC3901q, 0);
                r owner3 = this.f4949b.getOwner();
                boolean zG2 = interfaceC3901q.G(this.f4949b);
                u3 u3Var2 = this.f4949b;
                Object objE2 = interfaceC3901q.E();
                if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new b(u3Var2, null);
                    interfaceC3901q.w(objE2);
                }
                C3833g1.f(owner3, (z30.p) objE2, interfaceC3901q, 0);
                C3881n0.c(n4.q.c().d(set), h4.m.e(-280240369, true, new c(this.f4949b, this.f4950c), interfaceC3901q, 54), interfaceC3901q, C3877m3.f91614i | 48);
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
                a(interfaceC3901q, num.intValue());
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
            super(1);
            this.f4948c = pVar;
        }

        public final void a(r.c cVar) {
            if (u3.this.disposed) {
                return;
            }
            Lifecycle lifecycle = cVar.getLifecycleOwner().getLifecycle();
            u3.this.lastContent = this.f4948c;
            if (u3.this.addedToLifecycle == null) {
                u3.this.addedToLifecycle = lifecycle;
                lifecycle.a(u3.this);
            } else if (lifecycle.getState().b(Lifecycle.State.CREATED)) {
                u3.this.getOriginal().z(h4.m.c(1330788943, true, new C0045a(u3.this, this.f4948c)));
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(r.c cVar) {
            a(cVar);
            return l30.j0.f45804a;
        }
    }

    public u3(r rVar, InterfaceC3811d0 interfaceC3811d0) {
        this.owner = rVar;
        this.original = interfaceC3811d0;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final InterfaceC3811d0 getOriginal() {
        return this.original;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final r getOwner() {
        return this.owner;
    }

    @Override // kotlin.InterfaceC3811d0
    public void d() {
        if (!this.disposed) {
            this.disposed = true;
            this.owner.getView().setTag(o4.o.M, null);
            Lifecycle lifecycle = this.addedToLifecycle;
            if (lifecycle != null) {
                lifecycle.d(this);
            }
        }
        this.original.d();
    }

    @Override // androidx.view.InterfaceC1415v
    public void g(LifecycleOwner source, Lifecycle.a event) {
        if (event == Lifecycle.a.ON_DESTROY) {
            d();
        } else {
            if (event != Lifecycle.a.ON_CREATE || this.disposed) {
                return;
            }
            z(this.lastContent);
        }
    }

    @Override // kotlin.InterfaceC3811d0
    public void z(z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> content) {
        this.owner.setOnViewTreeOwnersAvailable(new a(content));
    }
}
