package g9;

import androidx.compose.ui.platform.z1;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import g9.m;
import g9.n;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.C1815d0;
import kotlin.C1840j1;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3905q3;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l4.SnapshotStateList;

/* JADX INFO: compiled from: DialogHost.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\t\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007H\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u0012²\u0006\u0012\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\nX\u008a\u0084\u0002"}, d2 = {"Lg9/n;", "dialogNavigator", "Ll30/j0;", "f", "(Lg9/n;Lz3/q;I)V", "", "Le9/d0;", "", "backStack", "k", "(Ljava/util/List;Ljava/util/Collection;Lz3/q;I)V", "Ll4/u;", "p", "(Ljava/util/Collection;Lz3/q;I)Ll4/u;", "", "dialogBackStack", "", "transitionInProgress", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: compiled from: DialogHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1815d0 f31600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f31601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k4.g f31602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<C1815d0> f31603d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n.b f31604e;

        /* JADX INFO: renamed from: g9.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DialogHost.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0439a implements z30.p<InterfaceC3901q, Integer, l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n.b f31605a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C1815d0 f31606b;

            C0439a(n.b bVar, C1815d0 c1815d0) {
                this.f31605a = bVar;
                this.f31606b = c1815d0;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(-497631156, i11, -1, "androidx.navigation.compose.DialogHost.<anonymous>.<anonymous>.<anonymous> (DialogHost.kt:66)");
                }
                this.f31605a.I().invoke(this.f31606b, interfaceC3901q, 0);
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

        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"g9/m$a$b", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b implements InterfaceC3805c1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n f31607a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C1815d0 f31608b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList f31609c;

            public b(n nVar, C1815d0 c1815d0, SnapshotStateList snapshotStateList) {
                this.f31607a = nVar;
                this.f31608b = c1815d0;
                this.f31609c = snapshotStateList;
            }

            @Override // kotlin.InterfaceC3805c1
            public void d() {
                this.f31607a.t(this.f31608b);
                this.f31609c.remove(this.f31608b);
            }
        }

        a(C1815d0 c1815d0, n nVar, k4.g gVar, SnapshotStateList<C1815d0> snapshotStateList, n.b bVar) {
            this.f31600a = c1815d0;
            this.f31601b = nVar;
            this.f31602c = gVar;
            this.f31603d = snapshotStateList;
            this.f31604e = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC3805c1 c(SnapshotStateList snapshotStateList, C1815d0 c1815d0, n nVar, C3812d1 c3812d1) {
            snapshotStateList.add(c1815d0);
            return new b(nVar, c1815d0, snapshotStateList);
        }

        public final void b(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1129586364, i11, -1, "androidx.navigation.compose.DialogHost.<anonymous>.<anonymous> (DialogHost.kt:55)");
            }
            C1815d0 c1815d0 = this.f31600a;
            boolean zG = interfaceC3901q.G(c1815d0) | interfaceC3901q.G(this.f31601b);
            final SnapshotStateList<C1815d0> snapshotStateList = this.f31603d;
            final C1815d0 c1815d02 = this.f31600a;
            final n nVar = this.f31601b;
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: g9.l
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m.a.c(snapshotStateList, c1815d02, nVar, (C3812d1) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3833g1.c(c1815d0, (z30.l) objE, interfaceC3901q, 0);
            C1815d0 c1815d03 = this.f31600a;
            r.d(c1815d03, this.f31602c, h4.m.e(-497631156, true, new C0439a(this.f31604e, c1815d03), interfaceC3901q, 54), interfaceC3901q, 384);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            b(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DialogHost.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.navigation.compose.DialogHostKt$DialogHost$2$1", f = "DialogHost.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f31610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Set<C1815d0>> f31611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n f31612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<C1815d0> f31613d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(InterfaceC3928t5<? extends Set<C1815d0>> interfaceC3928t5, n nVar, SnapshotStateList<C1815d0> snapshotStateList, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f31611b = interfaceC3928t5;
            this.f31612c = nVar;
            this.f31613d = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f31611b, this.f31612c, this.f31613d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f31610a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            Set<C1815d0> setH = m.h(this.f31611b);
            n nVar = this.f31612c;
            SnapshotStateList<C1815d0> snapshotStateList = this.f31613d;
            for (C1815d0 c1815d0 : setH) {
                if (!nVar.r().getValue().contains(c1815d0) && !snapshotStateList.contains(c1815d0)) {
                    nVar.t(c1815d0);
                }
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"g9/m$c", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1815d0 f31614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC1415v f31615b;

        public c(C1815d0 c1815d0, InterfaceC1415v interfaceC1415v) {
            this.f31614a = c1815d0;
            this.f31615b = interfaceC1415v;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f31614a.getLifecycle().d(this.f31615b);
        }
    }

    public static final void f(final n nVar, InterfaceC3901q interfaceC3901q, final int i11) {
        final n nVar2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(294589392);
        int i12 = (i11 & 6) == 0 ? (interfaceC3901qJ.G(nVar) ? 4 : 2) | i11 : i11;
        if ((i12 & 3) == 2 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
            nVar2 = nVar;
        } else {
            if (C3804c0.m()) {
                C3804c0.q(294589392, i12, -1, "androidx.navigation.compose.DialogHost (DialogHost.kt:40)");
            }
            k4.g gVarB = k4.o.b(interfaceC3901qJ, 0);
            InterfaceC3928t5 interfaceC3928t5B = C3837g5.b(nVar.r(), null, interfaceC3901qJ, 0, 1);
            SnapshotStateList<C1815d0> snapshotStateListP = p(g(interfaceC3928t5B), interfaceC3901qJ, 0);
            k(snapshotStateListP, g(interfaceC3928t5B), interfaceC3901qJ, 0);
            InterfaceC3928t5 interfaceC3928t5B2 = C3837g5.b(nVar.s(), null, interfaceC3901qJ, 0, 1);
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = C3837g5.f();
                interfaceC3901qJ.w(objE);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objE;
            interfaceC3901qJ.Y(-367418626);
            for (final C1815d0 c1815d0 : snapshotStateListP) {
                C1840j1 destination = c1815d0.getDestination();
                kotlin.jvm.internal.s.g(destination, "null cannot be cast to non-null type androidx.navigation.compose.DialogNavigator.Destination");
                n.b bVar = (n.b) destination;
                boolean zG = interfaceC3901qJ.G(nVar) | interfaceC3901qJ.G(c1815d0);
                Object objE2 = interfaceC3901qJ.E();
                if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: g9.g
                        @Override // z30.a
                        public final Object invoke() {
                            return m.i(nVar, c1815d0);
                        }
                    };
                    interfaceC3901qJ.w(objE2);
                }
                n nVar3 = nVar;
                androidx.compose.ui.window.b.a((z30.a) objE2, bVar.getDialogProperties(), h4.m.e(1129586364, true, new a(c1815d0, nVar3, gVarB, snapshotStateList, bVar), interfaceC3901qJ, 54), interfaceC3901qJ, 384, 0);
                nVar = nVar3;
            }
            nVar2 = nVar;
            interfaceC3901qJ.R();
            Set<C1815d0> setH = h(interfaceC3928t5B2);
            boolean zX = interfaceC3901qJ.X(interfaceC3928t5B2) | interfaceC3901qJ.G(nVar2);
            Object objE3 = interfaceC3901qJ.E();
            if (zX || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new b(interfaceC3928t5B2, nVar2, snapshotStateList, null);
                interfaceC3901qJ.w(objE3);
            }
            C3833g1.e(setH, snapshotStateList, (z30.p) objE3, interfaceC3901qJ, 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: g9.h
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m.j(nVar2, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<C1815d0> g(InterfaceC3928t5<? extends List<C1815d0>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<C1815d0> h(InterfaceC3928t5<? extends Set<C1815d0>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(n nVar, C1815d0 c1815d0) {
        nVar.q(c1815d0);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(n nVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        f(nVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final void k(final List<C1815d0> list, final Collection<C1815d0> collection, InterfaceC3901q interfaceC3901q, final int i11) {
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1537894851);
        int i12 = (i11 & 6) == 0 ? (interfaceC3901qJ.G(list) ? 4 : 2) | i11 : i11;
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(collection) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (C3804c0.m()) {
                C3804c0.q(1537894851, i12, -1, "androidx.navigation.compose.PopulateVisibleList (DialogHost.kt:88)");
            }
            final boolean zBooleanValue = ((Boolean) interfaceC3901qJ.Q(z1.a())).booleanValue();
            for (final C1815d0 c1815d0 : collection) {
                Lifecycle lifecycle = c1815d0.getLifecycle();
                boolean zB = interfaceC3901qJ.b(zBooleanValue) | interfaceC3901qJ.G(list) | interfaceC3901qJ.G(c1815d0);
                Object objE = interfaceC3901qJ.E();
                if (zB || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: g9.i
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return m.l(c1815d0, zBooleanValue, list, (C3812d1) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                C3833g1.c(lifecycle, (z30.l) objE, interfaceC3901qJ, 0);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: g9.j
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m.n(list, collection, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 l(final C1815d0 c1815d0, final boolean z11, final List list, C3812d1 c3812d1) {
        InterfaceC1415v interfaceC1415v = new InterfaceC1415v() { // from class: g9.k
            @Override // androidx.view.InterfaceC1415v
            public final void g(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
                m.m(z11, list, c1815d0, lifecycleOwner, aVar);
            }
        };
        c1815d0.getLifecycle().a(interfaceC1415v);
        return new c(c1815d0, interfaceC1415v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(boolean z11, List list, C1815d0 c1815d0, LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
        if (z11 && !list.contains(c1815d0)) {
            list.add(c1815d0);
        }
        if (aVar == Lifecycle.a.ON_START && !list.contains(c1815d0)) {
            list.add(c1815d0);
        }
        if (aVar == Lifecycle.a.ON_STOP) {
            list.remove(c1815d0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(List list, Collection collection, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        k(list, collection, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l4.SnapshotStateList<kotlin.C1815d0> p(java.util.Collection<kotlin.C1815d0> r5, kotlin.InterfaceC3901q r6, int r7) {
        /*
            boolean r0 = kotlin.C3804c0.m()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "androidx.navigation.compose.rememberVisibleList (DialogHost.kt:119)"
            r2 = 467378629(0x1bdba1c5, float:3.6335052E-22)
            kotlin.C3804c0.q(r2, r7, r0, r1)
        Lf:
            z3.l3 r7 = androidx.compose.ui.platform.z1.a()
            java.lang.Object r7 = r6.Q(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            boolean r0 = r6.X(r5)
            java.lang.Object r1 = r6.E()
            if (r0 != 0) goto L2f
            z3.q$a r0 = kotlin.InterfaceC3901q.INSTANCE
            java.lang.Object r0 = r0.a()
            if (r1 != r0) goto L69
        L2f:
            l4.u r1 = kotlin.C3837g5.f()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L3e:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L63
            java.lang.Object r2 = r5.next()
            r3 = r2
            e9.d0 r3 = (kotlin.C1815d0) r3
            if (r7 == 0) goto L4f
            r3 = 1
            goto L5d
        L4f:
            androidx.lifecycle.Lifecycle r3 = r3.getLifecycle()
            androidx.lifecycle.Lifecycle$State r3 = r3.getState()
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.STARTED
            boolean r3 = r3.b(r4)
        L5d:
            if (r3 == 0) goto L3e
            r0.add(r2)
            goto L3e
        L63:
            r1.addAll(r0)
            r6.w(r1)
        L69:
            l4.u r1 = (l4.SnapshotStateList) r1
            boolean r5 = kotlin.C3804c0.m()
            if (r5 == 0) goto L74
            kotlin.C3804c0.p()
        L74:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g9.m.p(java.util.Collection, z3.q, int):l4.u");
    }
}
