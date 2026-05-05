package jc0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfButtonComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfExtendedBannerCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.C2403i0;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3238b7;
import kotlin.C3246c0;
import kotlin.C3334hd;
import kotlin.C3353j2;
import kotlin.C3364jd;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2506t;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import o4.m;
import t2.e3;
import t2.h3;
import t2.x3;
import w2.b;
import x5.TextStyle;
import xc0.v1;
import xc0.x1;

/* JADX INFO: compiled from: FolderBannerGridComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/aswgandalf/model/GandalfExtendedBannerCarouselComponent;", "banner", "Lkotlin/Function0;", "Ll30/j0;", "onBack", "i", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfExtendedBannerCarouselComponent;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {

    /* JADX INFO: compiled from: FolderBannerGridComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f41761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2491f f41762b;

        a(boolean z11, C2491f c2491f) {
            this.f41761a = z11;
            this.f41762b = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            if (this.f41761a) {
                InterfaceC2490e0.a(constrainAs.getEnd(), this.f41762b.getStart(), 0.0f, 0.0f, 6, null);
            } else {
                InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FolderBannerGridComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.l<String, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f41763a = new b();

        b() {
        }

        public final void a(String it) {
            kotlin.jvm.internal.s.i(it, "it");
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            a(str);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FolderBannerGridComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f41764a = new c();

        c() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.o(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f41765a;

        public d(List list) {
            this.f41765a = list;
        }

        public final Object a(int i11) {
            this.f41765a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.r<w2.z, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f41766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f41767b;

        public e(List list, List list2) {
            this.f41766a = list;
            this.f41767b = list2;
        }

        public final void a(w2.z zVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            InterfaceC3848i2 interfaceC3848i2;
            InterfaceC3848i2 interfaceC3848i22;
            if ((i12 & 6) == 0) {
                i13 = i12 | (interfaceC3901q.X(zVar) ? 4 : 2);
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1942245546, i13, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:576)");
            }
            GandalfPromoBannerComponent gandalfPromoBannerComponent = (GandalfPromoBannerComponent) this.f41766a.get(i11);
            interfaceC3901q.Y(1798176693);
            boolean z11 = (i11 + 1) % 2 != 0;
            interfaceC3901q.Y(-1003410150);
            m.Companion companion = o4.m.INSTANCE;
            interfaceC3901q.Y(212064437);
            interfaceC3901q.R();
            l6.e eVar = (l6.e) interfaceC3901q.Q(androidx.compose.ui.platform.c1.h());
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = new C2512z(eVar);
                interfaceC3901q.w(objE);
            }
            C2512z c2512z = (C2512z) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion2.a()) {
                objE2 = new C2498l();
                interfaceC3901q.w(objE2);
            }
            C2498l c2498l = (C2498l) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion2.a()) {
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE3);
            }
            InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion2.a()) {
                objE4 = new C2502p(c2498l);
                interfaceC3901q.w(objE4);
            }
            C2502p c2502p = (C2502p) objE4;
            Object objE5 = interfaceC3901q.E();
            if (objE5 == companion2.a()) {
                objE5 = C3837g5.i(l30.j0.f45804a, C3837g5.k());
                interfaceC3901q.w(objE5);
            }
            InterfaceC3848i2 interfaceC3848i24 = (InterfaceC3848i2) objE5;
            boolean zG = interfaceC3901q.G(c2512z) | interfaceC3901q.d(257);
            Object objE6 = interfaceC3901q.E();
            if (zG || objE6 == companion2.a()) {
                interfaceC3848i2 = interfaceC3848i24;
                objE6 = new f(interfaceC3848i2, c2512z, c2502p, 257, interfaceC3848i23);
                interfaceC3848i22 = interfaceC3848i23;
                interfaceC3901q.w(objE6);
            } else {
                interfaceC3848i2 = interfaceC3848i24;
                interfaceC3848i22 = interfaceC3848i23;
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE6;
            Object objE7 = interfaceC3901q.E();
            if (objE7 == companion2.a()) {
                objE7 = new g(interfaceC3848i22, c2502p);
                interfaceC3901q.w(objE7);
            }
            z30.a aVar = (z30.a) objE7;
            boolean zG2 = interfaceC3901q.G(c2512z);
            Object objE8 = interfaceC3901q.E();
            if (zG2 || objE8 == companion2.a()) {
                objE8 = new h(c2512z);
                interfaceC3901q.w(objE8);
            }
            C2403i0.a(u5.w.d(companion, false, (z30.l) objE8, 1, null), h4.m.e(1200550679, true, new i(interfaceC3848i2, c2498l, aVar, z11, gandalfPromoBannerComponent, i11, this.f41767b), interfaceC3901q, 54), interfaceC2455v0, interfaceC3901q, 48, 0);
            interfaceC3901q.R();
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(w2.z zVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(zVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class f implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f41768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f41769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f41770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f41771d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f41772e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f41773b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f41774c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f41775d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f41773b = c2512z;
                this.f41774c = list;
                this.f41775d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f41773b.h(aVar, this.f41774c, this.f41775d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return l30.j0.f45804a;
            }
        }

        public f(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f41768a = interfaceC3848i2;
            this.f41769b = c2512z;
            this.f41770c = c2502p;
            this.f41771d = i11;
            this.f41772e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f41768a.getValue();
            long jI = this.f41769b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f41770c, list, linkedHashMap, this.f41771d);
            this.f41772e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new a(this.f41769b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f41776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f41777c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f41776b = interfaceC3848i2;
            this.f41777c = c2502p;
        }

        public final void a() {
            this.f41776b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f41777c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.jvm.internal.u implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f41778b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C2512z c2512z) {
            super(1);
            this.f41778b = c2512z;
        }

        public final void a(u5.i0 i0Var) {
            C2488d0.a(i0Var, this.f41778b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class i extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f41779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f41780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f41781d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f41782e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ GandalfPromoBannerComponent f41783f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f41784g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ List f41785h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, boolean z11, GandalfPromoBannerComponent gandalfPromoBannerComponent, int i11, List list) {
            super(2);
            this.f41779b = interfaceC3848i2;
            this.f41780c = c2498l;
            this.f41781d = aVar;
            this.f41782e = z11;
            this.f41783f = gandalfPromoBannerComponent;
            this.f41784g = i11;
            this.f41785h = list;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            Object obj;
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f41779b.setValue(l30.j0.f45804a);
            int helpersHashCode = this.f41780c.getHelpersHashCode();
            this.f41780c.d();
            C2498l c2498l = this.f41780c;
            interfaceC3901q.Y(507238491);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            m.Companion companion = o4.m.INSTANCE;
            boolean zB = interfaceC3901q.b(this.f41782e) | interfaceC3901q.X(c2491fB);
            Object objE = interfaceC3901q.E();
            if (zB || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(this.f41782e, c2491fB);
                interfaceC3901q.w(objE);
            }
            o4.m mVarE = c2498l.e(companion, c2491fA, (z30.l) objE);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.g(), interfaceC3901q, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarE);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE2, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String headline = this.f41783f.getHeadline();
            String urlLink = this.f41783f.getUrlLink();
            GandalfButtonComponent button = this.f41783f.getButton();
            String buttonText = button != null ? button.getButtonText() : null;
            GandalfImage media = this.f41783f.getMedia();
            String strC = x1.c(media != null ? media.getUrl() : null, interfaceC3901q, 0);
            Object objE2 = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE2 == companion3.a()) {
                objE2 = b.f41763a;
                interfaceC3901q.w(objE2);
            }
            v1.n(companion, null, headline, null, null, strC, null, buttonText, urlLink, null, null, false, false, true, false, false, null, false, false, false, (z30.l) objE2, null, interfaceC3901q, 6, 3072, 6, 3137114);
            if (this.f41784g < this.f41785h.size() - (this.f41785h.size() % 2 == 0 ? 2 : 1)) {
                interfaceC3901q.Y(-364501926);
                obj = null;
                C3353j2.h(x3.i(x3.h(companion, 0.0f, 1, null), l6.i.j(1)), 0.0f, ce0.a.j(), interfaceC3901q, 390, 2);
            } else {
                obj = null;
                interfaceC3901q.Y(-371336372);
            }
            interfaceC3901q.R();
            interfaceC3901q.y();
            if (this.f41782e) {
                interfaceC3901q.Y(509197008);
                Object objE3 = interfaceC3901q.E();
                if (objE3 == companion3.a()) {
                    objE3 = c.f41764a;
                    interfaceC3901q.w(objE3);
                }
                C3353j2.k(x3.w(x3.d(c2498l.e(companion, c2491fB, (z30.l) objE3), 0.0f, 1, obj), l6.i.j(1)), 0.0f, 0L, interfaceC3901q, 0, 6);
            } else {
                interfaceC3901q.Y(501863586);
            }
            interfaceC3901q.R();
            interfaceC3901q.R();
            if (this.f41780c.getHelpersHashCode() != helpersHashCode) {
                C3833g1.h(this.f41781d, interfaceC3901q, 6);
            }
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

    public static final void i(o4.m mVar, final GandalfExtendedBannerCarouselComponent gandalfExtendedBannerCarouselComponent, final z30.a<l30.j0> onBack, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(onBack, "onBack");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-384457758);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(gandalfExtendedBannerCarouselComponent) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onBack) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-384457758, i13, -1, "nl.kruidvat.customer.app.ui.folders.FolderBannerGridComposable (FolderBannerGridComposable.kt:55)");
            }
            final o4.m mVar5 = mVar4;
            interfaceC3901q2 = interfaceC3901qJ;
            C3238b7.f(x3.f(n2.j.d(mVar4, ce0.a.c(), null, 2, null), 0.0f, 1, null), h4.m.e(346110622, true, new z30.p() { // from class: jc0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.j(onBack, gandalfExtendedBannerCarouselComponent, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, 0L, 0L, null, h4.m.e(1953930611, true, new z30.q() { // from class: jc0.e
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return l.m(gandalfExtendedBannerCarouselComponent, mVar5, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 805306416, 508);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: jc0.f
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.q(mVar3, gandalfExtendedBannerCarouselComponent, onBack, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(final z30.a aVar, final GandalfExtendedBannerCarouselComponent gandalfExtendedBannerCarouselComponent, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(346110622, i11, -1, "nl.kruidvat.customer.app.ui.folders.FolderBannerGridComposable.<anonymous> (FolderBannerGridComposable.kt:62)");
            }
            o4.m mVarR = e3.r(n2.j.d(o4.m.INSTANCE, ce0.a.v(), null, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(16), 7, null);
            C3334hd c3334hdG = C3364jd.f78397a.g(ce0.a.v(), 0L, 0L, 0L, 0L, interfaceC3901q, (C3364jd.f78407k << 15) | 6, 30);
            jc0.c cVar = jc0.c.f41717a;
            C3246c0.o(cVar.c(), mVarR, h4.m.e(1162013527, true, new z30.p() { // from class: jc0.h
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.k(aVar, gandalfExtendedBannerCarouselComponent, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), cVar.d(), 0.0f, null, c3334hdG, null, interfaceC3901q, 3510, 176);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(final z30.a aVar, GandalfExtendedBannerCarouselComponent gandalfExtendedBannerCarouselComponent, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1162013527, i11, -1, "nl.kruidvat.customer.app.ui.folders.FolderBannerGridComposable.<anonymous>.<anonymous> (FolderBannerGridComposable.kt:70)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarH = x3.h(companion, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarH);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            float f11 = 16;
            o4.m mVarA = s4.f.a(e3.r(companion, l6.i.j(f11), 0.0f, 0.0f, 0.0f, 14, null), b3.g.f());
            boolean zX = interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: jc0.k
                    @Override // z30.a
                    public final Object invoke() {
                        return l.l(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_arrow_back, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_button_navigate_back, interfaceC3901q, 6), ee0.l0.l(mVarA, (z30.a) objE), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3072, 0);
            String header = gandalfExtendedBannerCarouselComponent != null ? gandalfExtendedBannerCarouselComponent.getHeader() : null;
            if (header == null) {
                interfaceC3901q.Y(895368604);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(895368605);
                C3423nc.o(header, e3.r(companion, l6.i.j(f11), l6.i.j(f11), 0.0f, 0.0f, 12, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
                interfaceC3901q.R();
            }
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(final GandalfExtendedBannerCarouselComponent gandalfExtendedBannerCarouselComponent, final o4.m mVar, h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1953930611, i12, -1, "nl.kruidvat.customer.app.ui.folders.FolderBannerGridComposable.<anonymous> (FolderBannerGridComposable.kt:104)");
            }
            if (gandalfExtendedBannerCarouselComponent == null) {
                interfaceC3901q.Y(-144784872);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-144784871);
                int i13 = i12;
                b.a aVar = new b.a(2);
                boolean zX = interfaceC3901q.X(mVar) | interfaceC3901q.G(gandalfExtendedBannerCarouselComponent);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: jc0.g
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return l.n(gandalfExtendedBannerCarouselComponent, mVar, (w2.x0) obj);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                w2.i.c(aVar, mVar, null, innerPadding, false, null, null, null, false, null, (z30.l) objE, interfaceC3901q, (i13 << 9) & 7168, 0, 1012);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(GandalfExtendedBannerCarouselComponent gandalfExtendedBannerCarouselComponent, final o4.m mVar, w2.x0 LazyVerticalGrid) {
        kotlin.jvm.internal.s.i(LazyVerticalGrid, "$this$LazyVerticalGrid");
        w2.x0.h(LazyVerticalGrid, null, new z30.l() { // from class: jc0.i
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l.o((w2.b0) obj);
            }
        }, null, h4.m.c(-122017851, true, new z30.q() { // from class: jc0.j
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return l.p(mVar, (w2.z) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }), 5, null);
        List<GandalfComponent> gandalfBanners = gandalfExtendedBannerCarouselComponent.getGandalfBanners();
        if (gandalfBanners != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : gandalfBanners) {
                if (obj instanceof GandalfPromoBannerComponent) {
                    arrayList.add(obj);
                }
            }
            LazyVerticalGrid.f(arrayList.size(), null, null, new d(arrayList), h4.m.c(-1942245546, true, new e(arrayList, arrayList)));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w2.c o(w2.b0 item) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        return w2.c.a(w2.b1.a(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(o4.m mVar, w2.z item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-122017851, i11, -1, "nl.kruidvat.customer.app.ui.folders.FolderBannerGridComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FolderBannerGridComposable.kt:111)");
            }
            xc0.w.c(mVar, null, null, false, null, interfaceC3901q, 3072, 22);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(o4.m mVar, GandalfExtendedBannerCarouselComponent gandalfExtendedBannerCarouselComponent, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(mVar, gandalfExtendedBannerCarouselComponent, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
