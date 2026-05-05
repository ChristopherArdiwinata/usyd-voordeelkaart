package xd0;

import androidx.compose.ui.platform.c1;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.UserState;
import f70.o0;
import f70.y0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2194c0;
import kotlin.AbstractC2200e0;
import kotlin.AbstractC2444s1;
import kotlin.C2188a0;
import kotlin.C2220l;
import kotlin.C2403i0;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3013e8;
import kotlin.C3042h7;
import kotlin.C3110o5;
import kotlin.C3232b1;
import kotlin.C3423nc;
import kotlin.C3571y0;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2506t;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import n2.k1;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.x3;
import t2.y;
import u5.g0;
import u5.i0;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: SplashLoadingScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f²\u0006\u000e\u0010\u000b\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/asw/consumer2/UserState;", "userState", "", "timeoutMillis", "", "showWarningDefault", "Ll30/j0;", "c", "(Lo4/m;Lcom/ovolab/asw/consumer2/UserState;JZLz3/q;II)V", "showCardInfo", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: compiled from: SplashLoadingScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.splash.SplashLoadingScreenKt$SplashLoadingScreen$1$1", f = "SplashLoadingScreen.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingStart}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f87230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserState f87231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f87232c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f87233d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(UserState userState, long j11, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f87231b = userState;
            this.f87232c = j11;
            this.f87233d = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f87231b, this.f87232c, this.f87233d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f87230a;
            if (i11 == 0) {
                l30.v.b(obj);
                if (this.f87231b instanceof UserState.Result) {
                    long j11 = this.f87232c;
                    this.f87230a = 1;
                    if (y0.b(j11, this) == objF) {
                        return objF;
                    }
                }
                return j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            p.e(this.f87233d, true);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SplashLoadingScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f87234a = new b();

        b() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
            constrainAs.r(companion.b());
            constrainAs.o(companion.b());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SplashLoadingScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f87235a = new c();

        c() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), l6.i.j(40), 0.0f, 4, null);
            float f11 = 16;
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), l6.i.j(f11), 0.0f, 4, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), l6.i.j(f11), 0.0f, 4, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SplashLoadingScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements z30.q<InterfaceC2223m, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f87236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f87237b;

        /* JADX INFO: compiled from: SplashLoadingScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.l<i0, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f87238a = new a();

            a() {
            }

            public final void a(i0 semantics) {
                kotlin.jvm.internal.s.i(semantics, "$this$semantics");
                g0.p0(semantics, u5.l.INSTANCE.e());
                g0.b0(semantics, "Barcode");
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(i0 i0Var) {
                a(i0Var);
                return j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: SplashLoadingScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b implements z30.q<t2.i0, InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f87239a;

            /* JADX INFO: compiled from: SplashLoadingScreen.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class a implements z30.l<i0, j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ String f87240a;

                a(String str) {
                    this.f87240a = str;
                }

                public final void a(i0 semantics) {
                    kotlin.jvm.internal.s.i(semantics, "$this$semantics");
                    g0.b0(semantics, C3013e8.P(this.f87240a));
                }

                @Override // z30.l
                public /* bridge */ /* synthetic */ j0 invoke(i0 i0Var) {
                    a(i0Var);
                    return j0.f45804a;
                }
            }

            b(String str) {
                this.f87239a = str;
            }

            public final void a(t2.i0 Card, InterfaceC3901q interfaceC3901q, int i11) {
                int i12;
                kotlin.jvm.internal.s.i(Card, "$this$Card");
                if ((i11 & 6) == 0) {
                    i12 = i11 | (interfaceC3901q.X(Card) ? 4 : 2);
                } else {
                    i12 = i11;
                }
                if (!interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(1160943274, i12, -1, "nl.kruidvat.customer.app.ui.splash.SplashLoadingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SplashLoadingScreen.kt:142)");
                }
                ee0.k.e(null, this.f87239a, l6.i.j(64), null, null, null, interfaceC3901q, 384, 57);
                TextStyle textStyle = new TextStyle(r1.INSTANCE.a(), ce0.b.a(), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, ce0.b.f(), null, null, null, 0L, null, null, null, 0, 0, ce0.b.k(), null, null, null, 0, 0, null, 16645976, null);
                o4.m mVarR = e3.r(Card.c(o4.m.INSTANCE, o4.e.INSTANCE.g()), 0.0f, 0.0f, 0.0f, l6.i.j(16), 7, null);
                boolean zX = interfaceC3901q.X(this.f87239a);
                String str = this.f87239a;
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new a(str);
                    interfaceC3901q.w(objE);
                }
                C3423nc.o("2622003234152", u5.w.d(mVarR, false, (z30.l) objE, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 6, 0, 131068);
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ j0 invoke(t2.i0 i0Var, InterfaceC3901q interfaceC3901q, Integer num) {
                a(i0Var, interfaceC3901q, num.intValue());
                return j0.f45804a;
            }
        }

        d(String str, InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.f87236a = str;
            this.f87237b = interfaceC3848i2;
        }

        public final void a(InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
            kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3804c0.m()) {
                C3804c0.q(-102281100, i11, -1, "nl.kruidvat.customer.app.ui.splash.SplashLoadingScreen.<anonymous>.<anonymous>.<anonymous> (SplashLoadingScreen.kt:121)");
            }
            if (this.f87236a == null) {
                interfaceC3901q.Y(-1924345754);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1924345753);
                InterfaceC3848i2<Boolean> interfaceC3848i2 = this.f87237b;
                String str = this.f87236a;
                C3110o5.d(p.d(interfaceC3848i2), false, interfaceC3901q, 0, 2);
                float f11 = 16;
                o4.m mVarN = e3.n(n2.j.c(o4.m.INSTANCE, ce0.a.Q(), b3.g.c(l6.i.j(f11))), l6.i.j(f11));
                Object objE = interfaceC3901q.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = a.f87238a;
                    interfaceC3901q.w(objE);
                }
                o4.m mVarD = u5.w.d(mVarN, false, (z30.l) objE, 1, null);
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                o4.m mVarE = o4.k.e(interfaceC3901q, mVarD);
                g.Companion companion = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion.b();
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
                C3970z5.g(interfaceC3901qC, companion.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion.e());
                y yVar = y.f70889a;
                C3232b1.b(null, b3.g.c(l6.i.j(f11)), C3571y0.f79730a.b(r1.INSTANCE.i(), 0L, 0L, 0L, interfaceC3901q, (C3571y0.f79731b << 12) | 6, 14), null, null, h4.m.e(1160943274, true, new b(str), interfaceC3901q, 54), interfaceC3901q, 196608, 25);
                interfaceC3901q.y();
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC2223m interfaceC2223m, InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC2223m, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SplashLoadingScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f87241a = new e();

        e() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            C2489e.b(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
            constrainAs.c(constrainAs.getParent(), 0.425f);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SplashLoadingScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f87242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2498l f87243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2491f f87244c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2491f f87245d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f87246e;

        /* JADX INFO: compiled from: SplashLoadingScreen.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.l<C2489e, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2491f f87247a;

            a(C2491f c2491f) {
                this.f87247a = c2491f;
            }

            public final void a(C2489e constrainAs) {
                kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
                InterfaceC2509w.b(constrainAs.getTop(), this.f87247a.getBottom(), 0.0f, 0.0f, 6, null);
                constrainAs.r(InterfaceC2506t.INSTANCE.e(0.65f));
                C2489e.b(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
                a(c2489e);
                return j0.f45804a;
            }
        }

        f(String str, C2498l c2498l, C2491f c2491f, C2491f c2491f2, InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.f87242a = str;
            this.f87243b = c2498l;
            this.f87244c = c2491f;
            this.f87245d = c2491f2;
            this.f87246e = interfaceC3848i2;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1956613748, i11, -1, "nl.kruidvat.customer.app.ui.splash.SplashLoadingScreen.<anonymous>.<anonymous>.<anonymous> (SplashLoadingScreen.kt:183)");
            }
            String str = this.f87242a;
            String strB = s5.f.b((str == null || x60.r.q0(str)) ? nl.kruidvat.voordeelkaart.R.string.splash_label_other_users : nl.kruidvat.voordeelkaart.R.string.splash_label_loyalty_users, interfaceC3901q, 0);
            if (!p.d(this.f87246e)) {
                strB = null;
            }
            if (strB == null) {
                strB = "";
            }
            long jA = ce0.b.a();
            long jK = ce0.b.k();
            b6.m mVarB = ce0.c.b();
            TextStyle textStyle = new TextStyle(r1.INSTANCE.a(), jA, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, mVarB, null, ce0.b.f(), null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jK, null, null, null, 0, 0, null, 16613208, null);
            C2498l c2498l = this.f87243b;
            m.Companion companion = o4.m.INSTANCE;
            C2491f c2491f = this.f87244c;
            boolean zX = interfaceC3901q.X(this.f87245d);
            C2491f c2491f2 = this.f87245d;
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(c2491f2);
                interfaceC3901q.w(objE);
            }
            C3423nc.o(strB, c2498l.e(companion, c2491f, (z30.l) objE), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 3, null, textStyle, interfaceC3901q, 0, 196608, 98300);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SplashLoadingScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f87248a;

        g(C2491f c2491f) {
            this.f87248a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f87248a.getBottom(), l6.i.j(40), 0.0f, 4, null);
            C2489e.b(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class h implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f87249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f87250b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f87251c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f87252d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f87253e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f87254b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f87255c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f87256d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f87254b = c2512z;
                this.f87255c = list;
                this.f87256d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f87254b.h(aVar, this.f87255c, this.f87256d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }
        }

        public h(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f87249a = interfaceC3848i2;
            this.f87250b = c2512z;
            this.f87251c = c2502p;
            this.f87252d = i11;
            this.f87253e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f87249a.getValue();
            long jI = this.f87250b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f87251c, list, linkedHashMap, this.f87252d);
            this.f87253e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new a(this.f87250b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.jvm.internal.u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f87257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f87258c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f87257b = interfaceC3848i2;
            this.f87258c = c2502p;
        }

        public final void a() {
            this.f87257b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f87258c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.jvm.internal.u implements z30.l<i0, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f87259b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C2512z c2512z) {
            super(1);
            this.f87259b = c2512z;
        }

        public final void a(i0 i0Var) {
            C2488d0.a(i0Var, this.f87259b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(i0 i0Var) {
            a(i0Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class k extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f87260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f87261c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f87262d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f87263e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f87264f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, InterfaceC3848i2 interfaceC3848i22, String str) {
            super(2);
            this.f87260b = interfaceC3848i2;
            this.f87261c = c2498l;
            this.f87262d = aVar;
            this.f87263e = interfaceC3848i22;
            this.f87264f = str;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f87260b.setValue(j0.f45804a);
            int helpersHashCode = this.f87261c.getHelpersHashCode();
            this.f87261c.d();
            C2498l c2498l = this.f87261c;
            interfaceC3901q.Y(-467871848);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            C2491f c2491fC = bVarG.c();
            C2491f c2491fD = bVarG.d();
            C2491f c2491fE = bVarG.e();
            z4.c cVarC = s5.d.c(2131165941, interfaceC3901q, 6);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_splash_background, interfaceC3901q, 6);
            InterfaceC2414l interfaceC2414lA = InterfaceC2414l.INSTANCE.a();
            e.Companion companion = o4.e.INSTANCE;
            o4.e eVarE = companion.e();
            m.Companion companion2 = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE == companion3.a()) {
                objE = b.f87234a;
                interfaceC3901q.w(objE);
            }
            o4.m mVarE = c2498l.e(companion2, c2491fA, (z30.l) objE);
            int i12 = z4.c.f91912g;
            k1.c(cVarC, strB, mVarE, eVarE, interfaceC2414lA, 0.0f, null, interfaceC3901q, i12 | 27648, 96);
            boolean zD = p.d(this.f87263e);
            AbstractC2194c0 abstractC2194c0C = C2188a0.o(null, 0.0f, 3, null).c(C2188a0.m(null, companion.l(), false, null, 13, null));
            AbstractC2200e0 abstractC2200e0C = C2188a0.q(null, 0.0f, 3, null).c(C2188a0.A(null, companion.l(), false, null, 13, null));
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion3.a()) {
                objE2 = c.f87235a;
                interfaceC3901q.w(objE2);
            }
            C2220l.f(zD, c2498l.e(companion2, c2491fD, (z30.l) objE2), abstractC2194c0C, abstractC2200e0C, null, h4.m.e(-102281100, true, new d(this.f87264f, this.f87263e), interfaceC3901q, 54), interfaceC3901q, 200064, 16);
            z4.c cVarC2 = s5.d.c(2131165812, interfaceC3901q, 6);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_kv_logo, interfaceC3901q, 6);
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion3.a()) {
                objE3 = e.f87241a;
                interfaceC3901q.w(objE3);
            }
            k1.c(cVarC2, strB2, c2498l.e(companion2, c2491fB, (z30.l) objE3), null, null, 0.0f, null, interfaceC3901q, i12, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            l6.e eVar = (l6.e) interfaceC3901q.Q(c1.h());
            boolean zX = interfaceC3901q.X(eVar);
            Object objE4 = interfaceC3901q.E();
            if (zX || objE4 == companion3.a()) {
                objE4 = l6.g.a(eVar.getDensity(), Math.min(eVar.getFontScale(), 1.6f));
                interfaceC3901q.w(objE4);
            }
            C3881n0.c(c1.h().d((l6.e) objE4), h4.m.e(-1956613748, true, new f(this.f87264f, c2498l, c2491fE, c2491fB, this.f87263e), interfaceC3901q, 54), interfaceC3901q, C3877m3.f91614i | 48);
            float fD = k00.a.d(50, 0.5f, null, interfaceC3901q, 54, 2);
            float fD2 = k00.a.d(8, 0.5f, null, interfaceC3901q, 54, 2);
            long jP = ce0.a.P();
            boolean zX2 = interfaceC3901q.X(c2491fE);
            Object objE5 = interfaceC3901q.E();
            if (zX2 || objE5 == companion3.a()) {
                objE5 = new g(c2491fE);
                interfaceC3901q.w(objE5);
            }
            C3042h7.b(c2498l.e(companion2, c2491fC, (z30.l) objE5), jP, fD, fD2, interfaceC3901q, 48, 0);
            interfaceC3901q.R();
            if (this.f87261c.getHelpersHashCode() != helpersHashCode) {
                C3833g1.h(this.f87262d, interfaceC3901q, 6);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(o4.m r34, final com.ovolab.asw.consumer2.UserState r35, long r36, boolean r38, kotlin.InterfaceC3901q r39, final int r40, final int r41) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xd0.p.c(o4.m, com.ovolab.asw.consumer2.UserState, long, boolean, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(InterfaceC3848i2 interfaceC3848i2, String str, t2.x KVScaffold, z30.l it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(it, "it");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-391820669, i11, -1, "nl.kruidvat.customer.app.ui.splash.SplashLoadingScreen.<anonymous> (SplashLoadingScreen.kt:92)");
            }
            o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
            interfaceC3901q.Y(-1003410150);
            interfaceC3901q.Y(212064437);
            interfaceC3901q.R();
            l6.e eVar = (l6.e) interfaceC3901q.Q(c1.h());
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new C2512z(eVar);
                interfaceC3901q.w(objE);
            }
            C2512z c2512z = (C2512z) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = new C2498l();
                interfaceC3901q.w(objE2);
            }
            C2498l c2498l = (C2498l) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE3);
            }
            InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion.a()) {
                objE4 = new C2502p(c2498l);
                interfaceC3901q.w(objE4);
            }
            C2502p c2502p = (C2502p) objE4;
            Object objE5 = interfaceC3901q.E();
            if (objE5 == companion.a()) {
                objE5 = C3837g5.i(j0.f45804a, C3837g5.k());
                interfaceC3901q.w(objE5);
            }
            InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE5;
            boolean zG = interfaceC3901q.G(c2512z) | interfaceC3901q.d(257);
            Object objE6 = interfaceC3901q.E();
            if (zG || objE6 == companion.a()) {
                objE6 = new h(interfaceC3848i23, c2512z, c2502p, 257, interfaceC3848i22);
                interfaceC3901q.w(objE6);
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE6;
            Object objE7 = interfaceC3901q.E();
            if (objE7 == companion.a()) {
                objE7 = new i(interfaceC3848i22, c2502p);
                interfaceC3901q.w(objE7);
            }
            z30.a aVar = (z30.a) objE7;
            boolean zG2 = interfaceC3901q.G(c2512z);
            Object objE8 = interfaceC3901q.E();
            if (zG2 || objE8 == companion.a()) {
                objE8 = new j(c2512z);
                interfaceC3901q.w(objE8);
            }
            C2403i0.a(u5.w.d(mVarF, false, (z30.l) objE8, 1, null), h4.m.e(1200550679, true, new k(interfaceC3848i23, c2498l, aVar, interfaceC3848i2, str), interfaceC3901q, 54), interfaceC2455v0, interfaceC3901q, 48, 0);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(o4.m mVar, UserState userState, long j11, boolean z11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(mVar, userState, j11, z11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
