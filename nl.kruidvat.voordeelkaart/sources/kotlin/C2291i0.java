package kotlin;

import android.location.Location;
import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.LatLng;
import ir.c;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC3810d;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.x;
import kr.j;
import l30.j0;

/* JADX INFO: renamed from: ix.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MapClickListeners.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001aM\u0010\u000b\u001a\u00020\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00032\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00000\u00072\u0006\u0010\n\u001a\u00028\u0000H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\u000f\u001a\u00020\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\u0010\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u0005H\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ll30/j0;", "i", "(Lz3/q;I)V", "", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Lkotlin/Function0;", "callback", "Lkotlin/Function2;", "Lir/c;", "setter", "listener", "h", "(Lz30/a;Lz30/p;Ljava/lang/Object;Lz3/q;I)V", "Lix/a0;", "factory", "g", "(Lz30/a;Lz30/a;Lz3/q;I)V", "maps-compose_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2291i0 {

    /* JADX INFO: renamed from: ix.i0$a */
    /* JADX INFO: compiled from: Composables.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "T", "Lz3/d;", "E", "invoke", "()Ljava/lang/Object;", "androidx/compose/runtime/ComposablesKt$ComposeNode$1", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends u implements z30.a<C2259a0<?>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f40170b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(z30.a aVar) {
            super(0);
            this.f40170b = aVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ix.a0<?>, java.lang.Object] */
        @Override // z30.a
        public final C2259a0<?> invoke() {
            return this.f40170b.invoke();
        }
    }

    /* JADX INFO: renamed from: ix.i0$b */
    /* JADX INFO: compiled from: MapClickListeners.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Lix/a0;", "a", "()Lix/a0;"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.a<C2259a0<?>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2341z f40171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.p<ir.c, L, j0> f40172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ L f40173d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(C2341z c2341z, z30.p<? super ir.c, ? super L, j0> pVar, L l11) {
            super(0);
            this.f40171b = c2341z;
            this.f40172c = pVar;
            this.f40173d = l11;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2259a0<?> invoke() {
            return new C2259a0<>(this.f40171b.getMap(), this.f40172c, this.f40173d);
        }
    }

    /* JADX INFO: renamed from: ix.i0$c */
    /* JADX INFO: compiled from: MapClickListeners.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<Object> f40174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<C2259a0<?>> f40175c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f40176d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(z30.a<? extends Object> aVar, z30.a<? extends C2259a0<?>> aVar2, int i11) {
            super(2);
            this.f40174b = aVar;
            this.f40175c = aVar2;
            this.f40176d = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2291i0.g(this.f40174b, this.f40175c, interfaceC3901q, C3905q3.a(this.f40176d | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.i0$d */
    /* JADX INFO: compiled from: MapClickListeners.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.p<ir.c, c.r, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f40177b = new d();

        d() {
            super(2, ir.c.class, "setOnMyLocationButtonClickListener", "setOnMyLocationButtonClickListener(Lcom/google/android/gms/maps/GoogleMap$OnMyLocationButtonClickListener;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(ir.c cVar, c.r rVar) {
            m(cVar, rVar);
            return j0.f45804a;
        }

        public final void m(ir.c p02, c.r rVar) {
            kotlin.jvm.internal.s.i(p02, "p0");
            p02.I(rVar);
        }
    }

    /* JADX INFO: renamed from: ix.i0$f */
    /* JADX INFO: compiled from: MapClickListeners.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class f extends kotlin.jvm.internal.p implements z30.p<ir.c, c.s, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f40178b = new f();

        f() {
            super(2, ir.c.class, "setOnMyLocationClickListener", "setOnMyLocationClickListener(Lcom/google/android/gms/maps/GoogleMap$OnMyLocationClickListener;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(ir.c cVar, c.s sVar) {
            m(cVar, sVar);
            return j0.f45804a;
        }

        public final void m(ir.c p02, c.s sVar) {
            kotlin.jvm.internal.s.i(p02, "p0");
            p02.J(sVar);
        }
    }

    /* JADX INFO: renamed from: ix.i0$h */
    /* JADX INFO: compiled from: MapClickListeners.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class h extends kotlin.jvm.internal.p implements z30.p<ir.c, c.t, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f40179b = new h();

        h() {
            super(2, ir.c.class, "setOnPoiClickListener", "setOnPoiClickListener(Lcom/google/android/gms/maps/GoogleMap$OnPoiClickListener;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(ir.c cVar, c.t tVar) {
            m(cVar, tVar);
            return j0.f45804a;
        }

        public final void m(ir.c p02, c.t tVar) {
            kotlin.jvm.internal.s.i(p02, "p0");
            p02.K(tVar);
        }
    }

    /* JADX INFO: renamed from: ix.i0$j */
    /* JADX INFO: compiled from: MapClickListeners.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class j extends kotlin.jvm.internal.p implements z30.p<ir.c, c.i, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f40180b = new j();

        j() {
            super(2, ir.c.class, "setOnIndoorStateChangeListener", "setOnIndoorStateChangeListener(Lcom/google/android/gms/maps/GoogleMap$OnIndoorStateChangeListener;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(ir.c cVar, c.i iVar) {
            m(cVar, iVar);
            return j0.f45804a;
        }

        public final void m(ir.c p02, c.i iVar) {
            kotlin.jvm.internal.s.i(p02, "p0");
            p02.z(iVar);
        }
    }

    /* JADX INFO: renamed from: ix.i0$k */
    /* JADX INFO: compiled from: MapClickListeners.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"ix/i0$k", "Lir/c$i;", "Ll30/j0;", "a", "()V", "Lkr/f;", "building", "b", "(Lkr/f;)V", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k implements c.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g40.i<InterfaceC2308o> f40181a;

        k(g40.i<InterfaceC2308o> iVar) {
            this.f40181a = iVar;
        }

        @Override // ir.c.i
        public void a() {
            this.f40181a.invoke().a();
        }

        @Override // ir.c.i
        public void b(kr.f building) {
            kotlin.jvm.internal.s.i(building, "building");
            this.f40181a.invoke().b(building);
        }
    }

    /* JADX INFO: renamed from: ix.i0$m */
    /* JADX INFO: compiled from: MapClickListeners.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class m extends kotlin.jvm.internal.p implements z30.p<ir.c, c.m, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final m f40182b = new m();

        m() {
            super(2, ir.c.class, "setOnMapClickListener", "setOnMapClickListener(Lcom/google/android/gms/maps/GoogleMap$OnMapClickListener;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(ir.c cVar, c.m mVar) {
            m(cVar, mVar);
            return j0.f45804a;
        }

        public final void m(ir.c p02, c.m mVar) {
            kotlin.jvm.internal.s.i(p02, "p0");
            p02.D(mVar);
        }
    }

    /* JADX INFO: renamed from: ix.i0$o */
    /* JADX INFO: compiled from: MapClickListeners.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class o extends kotlin.jvm.internal.p implements z30.p<ir.c, c.o, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final o f40183b = new o();

        o() {
            super(2, ir.c.class, "setOnMapLongClickListener", "setOnMapLongClickListener(Lcom/google/android/gms/maps/GoogleMap$OnMapLongClickListener;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(ir.c cVar, c.o oVar) {
            m(cVar, oVar);
            return j0.f45804a;
        }

        public final void m(ir.c p02, c.o oVar) {
            kotlin.jvm.internal.s.i(p02, "p0");
            p02.F(oVar);
        }
    }

    /* JADX INFO: renamed from: ix.i0$q */
    /* JADX INFO: compiled from: MapClickListeners.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class q extends kotlin.jvm.internal.p implements z30.p<ir.c, c.n, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final q f40184b = new q();

        q() {
            super(2, ir.c.class, "setOnMapLoadedCallback", "setOnMapLoadedCallback(Lcom/google/android/gms/maps/GoogleMap$OnMapLoadedCallback;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(ir.c cVar, c.n nVar) {
            m(cVar, nVar);
            return j0.f45804a;
        }

        public final void m(ir.c p02, c.n nVar) {
            kotlin.jvm.internal.s.i(p02, "p0");
            p02.E(nVar);
        }
    }

    /* JADX INFO: renamed from: ix.i0$s */
    /* JADX INFO: compiled from: MapClickListeners.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class s extends u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f40185b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(int i11) {
            super(2);
            this.f40185b = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2291i0.i(interfaceC3901q, C3905q3.a(this.f40185b | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(z30.a<? extends Object> aVar, z30.a<? extends C2259a0<?>> aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1042600347);
        if ((i11 & 14) == 0) {
            i12 = (interfaceC3901qJ.G(aVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
            i12 |= interfaceC3901qJ.G(aVar2) ? 32 : 16;
        }
        if ((i12 & 91) == 18 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (C3804c0.m()) {
                C3804c0.q(-1042600347, i12, -1, "com.google.maps.android.compose.MapClickListenerComposeNode (MapClickListeners.kt:187)");
            }
            if (aVar.invoke() != null) {
                interfaceC3901qJ.D(1886828752);
                if (!(interfaceC3901qJ.l() instanceof C2341z)) {
                    C3873m.d();
                }
                interfaceC3901qJ.n();
                if (interfaceC3901qJ.getInserting()) {
                    interfaceC3901qJ.M(new a(aVar2));
                } else {
                    interfaceC3901qJ.u();
                }
                C3970z5.c(interfaceC3901qJ);
                interfaceC3901qJ.y();
                interfaceC3901qJ.W();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new c(aVar, aVar2, i11));
        }
    }

    private static final <L> void h(z30.a<? extends Object> aVar, z30.p<? super ir.c, ? super L, j0> pVar, L l11, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.D(-649632125);
        if (C3804c0.m()) {
            C3804c0.q(-649632125, i11, -1, "com.google.maps.android.compose.MapClickListenerComposeNode (MapClickListeners.kt:176)");
        }
        InterfaceC3810d<?> interfaceC3810dL = interfaceC3901q.l();
        kotlin.jvm.internal.s.g(interfaceC3810dL, "null cannot be cast to non-null type com.google.maps.android.compose.MapApplier");
        g(aVar, new b((C2341z) interfaceC3810dL, pVar, l11), interfaceC3901q, i11 & 14);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.W();
    }

    public static final void i(InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1792062778);
        if (i11 == 0 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (C3804c0.m()) {
                C3804c0.q(1792062778, i11, -1, "com.google.maps.android.compose.MapClickListenerUpdater (MapClickListeners.kt:88)");
            }
            InterfaceC3810d<?> interfaceC3810dL = interfaceC3901qJ.l();
            kotlin.jvm.internal.s.g(interfaceC3810dL, "null cannot be cast to non-null type com.google.maps.android.compose.MapApplier");
            C2263b0 mapClickListeners = ((C2341z) interfaceC3810dL).getMapClickListeners();
            interfaceC3901qJ.D(-918933839);
            x xVar = new x(mapClickListeners) { // from class: ix.i0.i
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return ((C2263b0) this.receiver).a();
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((C2263b0) this.receiver).h((InterfaceC2308o) obj);
                }
            };
            h(xVar, j.f40180b, new k(xVar), interfaceC3901qJ, 8);
            interfaceC3901qJ.W();
            interfaceC3901qJ.D(-918933301);
            final x xVar2 = new x(mapClickListeners) { // from class: ix.i0.l
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return ((C2263b0) this.receiver).b();
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((C2263b0) this.receiver).i((z30.l) obj);
                }
            };
            h(xVar2, m.f40182b, new c.m() { // from class: ix.c0
                @Override // ir.c.m
                public final void a(LatLng latLng) {
                    C2291i0.l(xVar2, latLng);
                }
            }, interfaceC3901qJ, 520);
            interfaceC3901qJ.W();
            interfaceC3901qJ.D(-918933054);
            final x xVar3 = new x(mapClickListeners) { // from class: ix.i0.n
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return ((C2263b0) this.receiver).d();
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((C2263b0) this.receiver).k((z30.l) obj);
                }
            };
            h(xVar3, o.f40183b, new c.o() { // from class: ix.d0
                @Override // ir.c.o
                public final void a(LatLng latLng) {
                    C2291i0.m(xVar3, latLng);
                }
            }, interfaceC3901qJ, 520);
            interfaceC3901qJ.W();
            interfaceC3901qJ.D(-918932802);
            final x xVar4 = new x(mapClickListeners) { // from class: ix.i0.p
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return ((C2263b0) this.receiver).c();
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((C2263b0) this.receiver).j((z30.a) obj);
                }
            };
            h(xVar4, q.f40184b, new c.n() { // from class: ix.e0
                @Override // ir.c.n
                public final void a() {
                    C2291i0.n(xVar4);
                }
            }, interfaceC3901qJ, 520);
            interfaceC3901qJ.W();
            interfaceC3901qJ.D(-918932546);
            final x xVar5 = new x(mapClickListeners) { // from class: ix.i0.r
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return ((C2263b0) this.receiver).e();
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((C2263b0) this.receiver).l((z30.a) obj);
                }
            };
            h(xVar5, d.f40177b, new c.r() { // from class: ix.f0
                @Override // ir.c.r
                public final boolean a() {
                    return C2291i0.o(xVar5);
                }
            }, interfaceC3901qJ, 520);
            interfaceC3901qJ.W();
            interfaceC3901qJ.D(-918932263);
            final x xVar6 = new x(mapClickListeners) { // from class: ix.i0.e
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return ((C2263b0) this.receiver).f();
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((C2263b0) this.receiver).m((z30.l) obj);
                }
            };
            h(xVar6, f.f40178b, new c.s() { // from class: ix.g0
                @Override // ir.c.s
                public final void a(Location location) {
                    C2291i0.j(xVar6, location);
                }
            }, interfaceC3901qJ, 520);
            interfaceC3901qJ.W();
            interfaceC3901qJ.D(-918932006);
            final x xVar7 = new x(mapClickListeners) { // from class: ix.i0.g
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return ((C2263b0) this.receiver).g();
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((C2263b0) this.receiver).n((z30.l) obj);
                }
            };
            h(xVar7, h.f40179b, new c.t() { // from class: ix.h0
                @Override // ir.c.t
                public final void a(j jVar) {
                    C2291i0.k(xVar7, jVar);
                }
            }, interfaceC3901qJ, 520);
            interfaceC3901qJ.W();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new s(i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(g40.i callback, Location it) {
        kotlin.jvm.internal.s.i(callback, "$callback");
        kotlin.jvm.internal.s.i(it, "it");
        z30.l lVar = (z30.l) callback.invoke();
        if (lVar != null) {
            lVar.invoke(it);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(g40.i callback, kr.j it) {
        kotlin.jvm.internal.s.i(callback, "$callback");
        kotlin.jvm.internal.s.i(it, "it");
        z30.l lVar = (z30.l) callback.invoke();
        if (lVar != null) {
            lVar.invoke(it);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(g40.i callback, LatLng it) {
        kotlin.jvm.internal.s.i(callback, "$callback");
        kotlin.jvm.internal.s.i(it, "it");
        z30.l lVar = (z30.l) callback.invoke();
        if (lVar != null) {
            lVar.invoke(it);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(g40.i callback, LatLng it) {
        kotlin.jvm.internal.s.i(callback, "$callback");
        kotlin.jvm.internal.s.i(it, "it");
        z30.l lVar = (z30.l) callback.invoke();
        if (lVar != null) {
            lVar.invoke(it);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(g40.i callback) {
        kotlin.jvm.internal.s.i(callback, "$callback");
        z30.a aVar = (z30.a) callback.invoke();
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(g40.i callback) {
        kotlin.jvm.internal.s.i(callback, "$callback");
        z30.a aVar = (z30.a) callback.invoke();
        if (aVar != null) {
            return ((Boolean) aVar.invoke()).booleanValue();
        }
        return false;
    }
}
