package kotlin;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.a2;
import androidx.compose.ui.platform.c1;
import androidx.compose.ui.platform.y1;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f40.k;
import f70.o0;
import h4.m;
import h5.h0;
import h5.s0;
import h5.t0;
import kotlin.C2517a3;
import kotlin.C2526c2;
import kotlin.C2547g3;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3905q3;
import kotlin.C3909r0;
import kotlin.InterfaceC2477f;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import q30.b;
import t2.c0;
import t2.d0;
import t2.x3;
import v2.r0;
import v2.z0;
import v4.c3;
import v4.d3;
import v4.f3;
import v4.r1;
import z30.l;
import z30.p;
import z30.q;
import z30.r;

/* JADX INFO: renamed from: n10.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Bouquet.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0016\u0010\t\u001a\u00020\b*\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a?\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0018\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"Ln10/i;", "state", "Lo4/m;", "modifier", "Ll30/j0;", "b", "(Ln10/i;Lo4/m;Lz3/q;I)V", "", "Ll6/i;", "d", "(ILz3/q;I)F", "Lf70/o0;", "coroutineScope", "Landroid/content/Context;", "context", "Ln10/g;", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "portrait", "e", "(Lf70/o0;Landroid/content/Context;Ln10/g;IIZ)V", "Ll6/c;", "constraints", "f", "(Lo4/m;Ln10/i;J)Lo4/m;", "a", "(IILz3/q;I)V", "bouquet_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2473b {

    /* JADX INFO: renamed from: n10.b$a */
    /* JADX INFO: compiled from: Bouquet.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f50266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f50267c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f50268d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i11, int i12, int i13) {
            super(2);
            this.f50266b = i11;
            this.f50267c = i12;
            this.f50268d = i13;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2473b.a(this.f50266b, this.f50267c, interfaceC3901q, C3905q3.a(this.f50268d | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: n10.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Bouquet.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0754b extends u implements q<d0, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2480i f50269b;

        /* JADX INFO: renamed from: n10.b$b$a */
        /* JADX INFO: compiled from: Bouquet.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a extends u implements l<C3812d1, InterfaceC3805c1> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o0 f50270b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Context f50271c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ C2480i f50272d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d0 f50273e;

            /* JADX INFO: renamed from: n10.b$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Effects.kt */
            @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"n10/b$b$a$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0755a implements InterfaceC3805c1 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ C2480i f50274a;

                public C0755a(C2480i c2480i) {
                    this.f50274a = c2480i;
                }

                @Override // kotlin.InterfaceC3805c1
                public void d() {
                    this.f50274a.a();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(o0 o0Var, Context context, C2480i c2480i, d0 d0Var) {
                super(1);
                this.f50270b = o0Var;
                this.f50271c = context;
                this.f50272d = c2480i;
                this.f50273e = d0Var;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC3805c1 invoke(C3812d1 DisposableEffect) {
                s.i(DisposableEffect, "$this$DisposableEffect");
                C2473b.e(this.f50270b, this.f50271c, this.f50272d, l6.c.l(this.f50273e.getConstraints()), l6.c.k(this.f50273e.getConstraints()), true);
                return new C0755a(this.f50272d);
            }
        }

        /* JADX INFO: renamed from: n10.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Bouquet.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0756b extends u implements l<r0, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2474c f50275b;

            /* JADX INFO: renamed from: n10.b$b$b$a */
            /* JADX INFO: compiled from: Bouquet.kt */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class a extends u implements r<v2.f, Integer, InterfaceC3901q, Integer, j0> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2474c f50276b;

                /* JADX INFO: renamed from: n10.b$b$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Bouquet.kt */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class C0757a extends u implements l<C3812d1, InterfaceC3805c1> {

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ C2474c f50277b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ int f50278c;

                    /* JADX INFO: renamed from: n10.b$b$b$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: Effects.kt */
                    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"n10/b$b$b$a$a$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                    public static final class C0758a implements InterfaceC3805c1 {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        final /* synthetic */ C2474c f50279a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        final /* synthetic */ int f50280b;

                        public C0758a(C2474c c2474c, int i11) {
                            this.f50279a = c2474c;
                            this.f50280b = i11;
                        }

                        @Override // kotlin.InterfaceC3805c1
                        public void d() {
                            this.f50279a.e().get(this.f50280b).k();
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0757a(C2474c c2474c, int i11) {
                        super(1);
                        this.f50277b = c2474c;
                        this.f50278c = i11;
                    }

                    @Override // z30.l
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final InterfaceC3805c1 invoke(C3812d1 DisposableEffect) {
                        s.i(DisposableEffect, "$this$DisposableEffect");
                        this.f50277b.e().get(this.f50278c).j();
                        return new C0758a(this.f50277b, this.f50278c);
                    }
                }

                /* JADX INFO: renamed from: n10.b$b$b$a$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Bouquet.kt */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class C0759b extends u implements z30.a<f3> {

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ InterfaceC2477f f50281b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0759b(InterfaceC2477f interfaceC2477f) {
                        super(0);
                        this.f50281b = interfaceC2477f;
                    }

                    @Override // z30.a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final f3 invoke() {
                        return v4.o0.c(((InterfaceC2477f.PageContent) this.f50281b).getBitmap());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(C2474c c2474c) {
                    super(4);
                    this.f50276b = c2474c;
                }

                public final void a(v2.f items, int i11, InterfaceC3901q interfaceC3901q, int i12) {
                    int i13;
                    s.i(items, "$this$items");
                    if ((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
                        i13 = (interfaceC3901q.d(i11) ? 32 : 16) | i12;
                    } else {
                        i13 = i12;
                    }
                    if ((i13 & 721) == 144 && interfaceC3901q.k()) {
                        interfaceC3901q.N();
                        return;
                    }
                    if (C3804c0.m()) {
                        C3804c0.q(852223196, i12, -1, "com.rizzi.bouquet.VerticalPDFReader.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Bouquet.kt:74)");
                    }
                    InterfaceC2477f interfaceC2477f = (InterfaceC2477f) C3837g5.b(this.f50276b.e().get(i11).h(), null, interfaceC3901q, 8, 1).getValue();
                    C3833g1.c(j0.f45804a, new C0757a(this.f50276b, i11), interfaceC3901q, 6);
                    if (interfaceC2477f instanceof InterfaceC2477f.PageContent) {
                        interfaceC3901q.D(1380110391);
                        C2476e.a(new C0759b(interfaceC2477f), ((InterfaceC2477f.PageContent) interfaceC2477f).getContentDescription(), interfaceC3901q, 0, 0);
                        interfaceC3901q.W();
                    } else if (interfaceC2477f instanceof InterfaceC2477f.BlankPage) {
                        interfaceC3901q.D(1380110708);
                        InterfaceC2477f.BlankPage blankPage = (InterfaceC2477f.BlankPage) interfaceC2477f;
                        C2473b.a(blankPage.getWidth(), blankPage.getHeight(), interfaceC3901q, 0);
                        interfaceC3901q.W();
                    } else {
                        interfaceC3901q.D(1380110877);
                        interfaceC3901q.W();
                    }
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                }

                @Override // z30.r
                public /* bridge */ /* synthetic */ j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
                    a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0756b(C2474c c2474c) {
                super(1);
                this.f50275b = c2474c;
            }

            public final void a(r0 LazyColumn) {
                s.i(LazyColumn, "$this$LazyColumn");
                r0.i(LazyColumn, this.f50275b.d(), null, null, m.c(852223196, true, new a(this.f50275b)), 6, null);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(r0 r0Var) {
                a(r0Var);
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0754b(C2480i c2480i) {
            super(3);
            this.f50269b = c2480i;
        }

        public final void a(d0 BoxWithConstraints, InterfaceC3901q interfaceC3901q, int i11) {
            int i12;
            s.i(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i11 & 14) == 0) {
                i12 = (interfaceC3901q.X(BoxWithConstraints) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if ((i12 & 91) == 18 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(401723773, i11, -1, "com.rizzi.bouquet.VerticalPDFReader.<anonymous> (Bouquet.kt:49)");
            }
            Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
            interfaceC3901q.D(773894976);
            interfaceC3901q.D(-492369756);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                C3909r0 c3909r0 = new C3909r0(C3833g1.j(p30.i.f60821a, interfaceC3901q));
                interfaceC3901q.w(c3909r0);
                objE = c3909r0;
            }
            interfaceC3901q.W();
            o0 coroutineScope = ((C3909r0) objE).getCoroutineScope();
            interfaceC3901q.W();
            z0 lazyState = this.f50269b.getLazyState();
            C3833g1.c(j0.f45804a, new a(coroutineScope, context, this.f50269b, BoxWithConstraints), interfaceC3901q, 6);
            C2474c c2474cI = this.f50269b.i();
            if (c2474cI != null) {
                v2.e.e(C2473b.f(x3.f(o4.m.INSTANCE, 0.0f, 1, null), this.f50269b, BoxWithConstraints.getConstraints()), lazyState, null, false, null, o4.e.INSTANCE.g(), null, false, new C0756b(c2474cI), interfaceC3901q, 196608, 220);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(d0 d0Var, InterfaceC3901q interfaceC3901q, Integer num) {
            a(d0Var, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: n10.b$c */
    /* JADX INFO: compiled from: Bouquet.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2480i f50282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o4.m f50283c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f50284d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C2480i c2480i, o4.m mVar, int i11) {
            super(2);
            this.f50282b = c2480i;
            this.f50283c = mVar;
            this.f50284d = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2473b.b(this.f50282b, this.f50283c, interfaceC3901q, C3905q3.a(this.f50284d | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: n10.b$d */
    /* JADX INFO: compiled from: Bouquet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.rizzi.bouquet.BouquetKt$load$1$1", f = "Bouquet.kt", l = {182}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f50285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f50286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f50287c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f50288d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f50289e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f50290f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ AbstractC2478g f50291g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Context f50292h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f50293i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f50294j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f50295k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(AbstractC2478g abstractC2478g, Context context, int i11, int i12, boolean z11, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f50291g = abstractC2478g;
            this.f50292h = context;
            this.f50293i = i11;
            this.f50294j = i12;
            this.f50295k = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f50291g, this.f50292h, this.f50293i, this.f50294j, this.f50295k, continuation);
            dVar.f50290f = obj;
            return dVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r14.f50289e
                java.lang.String r2 = "pFD"
                r3 = 1
                if (r1 == 0) goto L2b
                if (r1 != r3) goto L23
                boolean r0 = r14.f50288d
                int r1 = r14.f50287c
                int r3 = r14.f50286b
                java.lang.Object r4 = r14.f50285a
                android.os.ParcelFileDescriptor r4 = (android.os.ParcelFileDescriptor) r4
                java.lang.Object r5 = r14.f50290f
                n10.g r5 = (kotlin.AbstractC2478g) r5
                l30.v.b(r15)     // Catch: java.lang.Throwable -> L1f
                goto L68
            L1f:
                r0 = move-exception
                r15 = r0
                goto L8b
            L23:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L2b:
                l30.v.b(r15)
                java.lang.Object r15 = r14.f50290f
                f70.o0 r15 = (f70.o0) r15
                n10.g r5 = r14.f50291g
                android.content.Context r15 = r14.f50292h
                int r1 = r14.f50293i
                int r4 = r14.f50294j
                boolean r6 = r14.f50295k
                l30.u$a r7 = l30.u.INSTANCE     // Catch: java.lang.Throwable -> L1f
                java.io.File r7 = r5.e()     // Catch: java.lang.Throwable -> L1f
                r8 = 268435456(0x10000000, float:2.524355E-29)
                android.os.ParcelFileDescriptor r7 = android.os.ParcelFileDescriptor.open(r7, r8)     // Catch: java.lang.Throwable -> L1f
                boolean r8 = r5.getIsAccessibleEnable()     // Catch: java.lang.Throwable -> L1f
                if (r8 == 0) goto L70
                kotlin.jvm.internal.s.h(r7, r2)     // Catch: java.lang.Throwable -> L1f
                r14.f50290f = r5     // Catch: java.lang.Throwable -> L1f
                r14.f50285a = r7     // Catch: java.lang.Throwable -> L1f
                r14.f50286b = r1     // Catch: java.lang.Throwable -> L1f
                r14.f50287c = r4     // Catch: java.lang.Throwable -> L1f
                r14.f50288d = r6     // Catch: java.lang.Throwable -> L1f
                r14.f50289e = r3     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r15 = kotlin.C2472a.a(r15, r7, r14)     // Catch: java.lang.Throwable -> L1f
                if (r15 != r0) goto L64
                return r0
            L64:
                r3 = r1
                r1 = r4
                r0 = r6
                r4 = r7
            L68:
                java.util.List r15 = (java.util.List) r15     // Catch: java.lang.Throwable -> L1f
                r13 = r0
                r12 = r1
                r11 = r3
                r9 = r4
            L6e:
                r10 = r15
                goto L79
            L70:
                java.util.List r15 = kotlin.collections.u.n()     // Catch: java.lang.Throwable -> L1f
                r11 = r1
                r12 = r4
                r13 = r6
                r9 = r7
                goto L6e
            L79:
                n10.c r8 = new n10.c     // Catch: java.lang.Throwable -> L1f
                kotlin.jvm.internal.s.h(r9, r2)     // Catch: java.lang.Throwable -> L1f
                r8.<init>(r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L1f
                r5.t(r8)     // Catch: java.lang.Throwable -> L1f
                l30.j0 r15 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r15 = l30.u.b(r15)     // Catch: java.lang.Throwable -> L1f
                goto L95
            L8b:
                l30.u$a r0 = l30.u.INSTANCE
                java.lang.Object r15 = l30.v.a(r15)
                java.lang.Object r15 = l30.u.b(r15)
            L95:
                n10.g r0 = r14.f50291g
                java.lang.Throwable r15 = l30.u.e(r15)
                if (r15 == 0) goto La0
                r0.o(r15)
            La0:
                l30.j0 r15 = l30.j0.f45804a
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2473b.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: n10.b$e */
    /* JADX INFO: compiled from: Bouquet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.rizzi.bouquet.BouquetKt$load$1$2", f = "Bouquet.kt", l = {196, 200}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f50296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f50297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f50298c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f50299d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f50300e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f50301f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f50302g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private /* synthetic */ Object f50303h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Context f50304i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ AbstractC2479h f50305j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ AbstractC2478g f50306k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f50307l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f50308m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ boolean f50309n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Context context, AbstractC2479h abstractC2479h, AbstractC2478g abstractC2478g, int i11, int i12, boolean z11, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f50304i = context;
            this.f50305j = abstractC2479h;
            this.f50306k = abstractC2478g;
            this.f50307l = i11;
            this.f50308m = i12;
            this.f50309n = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f50304i, this.f50305j, this.f50306k, this.f50307l, this.f50308m, this.f50309n, continuation);
            eVar.f50303h = obj;
            return eVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00cd, code lost:
        
            if (r0 != r6) goto L31;
         */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00d9 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:7:0x0015, B:31:0x00d0, B:33:0x00d9, B:34:0x00e0, B:35:0x00e7, B:14:0x003e, B:25:0x0090, B:28:0x00a7, B:17:0x005a, B:19:0x006f, B:21:0x0075, B:27:0x009b), top: B:42:0x000b }] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00e0 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:7:0x0015, B:31:0x00d0, B:33:0x00d9, B:34:0x00e0, B:35:0x00e7, B:14:0x003e, B:25:0x0090, B:28:0x00a7, B:17:0x005a, B:19:0x006f, B:21:0x0075, B:27:0x009b), top: B:42:0x000b }] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 256
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2473b.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: n10.b$f */
    /* JADX INFO: compiled from: Bouquet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.rizzi.bouquet.BouquetKt$load$1$3", f = "Bouquet.kt", l = {216, 242}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f50310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f50311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f50312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f50313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f50314e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f50315f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f50316g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f50317h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private /* synthetic */ Object f50318i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Context f50319j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ AbstractC2479h f50320k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ AbstractC2478g f50321l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f50322m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f50323n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f50324o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context, AbstractC2479h abstractC2479h, AbstractC2478g abstractC2478g, int i11, int i12, boolean z11, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f50319j = context;
            this.f50320k = abstractC2479h;
            this.f50321l = abstractC2478g;
            this.f50322m = i11;
            this.f50323n = i12;
            this.f50324o = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f50319j, this.f50320k, this.f50321l, this.f50322m, this.f50323n, this.f50324o, continuation);
            fVar.f50318i = obj;
            return fVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:60:0x017c  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 386
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2473b.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: n10.b$g */
    /* JADX INFO: compiled from: Bouquet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.rizzi.bouquet.BouquetKt$load$1$4", f = "Bouquet.kt", l = {256, 262}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f50325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f50326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f50327c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f50328d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f50329e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f50330f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private /* synthetic */ Object f50331g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Context f50332h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ AbstractC2479h f50333i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ AbstractC2478g f50334j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f50335k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f50336l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f50337m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Context context, AbstractC2479h abstractC2479h, AbstractC2478g abstractC2478g, int i11, int i12, boolean z11, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f50332h = context;
            this.f50333i = abstractC2479h;
            this.f50334j = abstractC2478g;
            this.f50335k = i11;
            this.f50336l = i12;
            this.f50337m = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f50332h, this.f50333i, this.f50334j, this.f50335k, this.f50336l, this.f50337m, continuation);
            gVar.f50331g = obj;
            return gVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00e8  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 238
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2473b.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: n10.b$h */
    /* JADX INFO: compiled from: Bouquet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.rizzi.bouquet.BouquetKt$load$1$5", f = "Bouquet.kt", l = {295}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f50338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f50339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f50340c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f50341d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f50342e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f50343f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private /* synthetic */ Object f50344g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Context f50345h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ AbstractC2479h f50346i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ AbstractC2478g f50347j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f50348k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f50349l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f50350m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Context context, AbstractC2479h abstractC2479h, AbstractC2478g abstractC2478g, int i11, int i12, boolean z11, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f50345h = context;
            this.f50346i = abstractC2479h;
            this.f50347j = abstractC2478g;
            this.f50348k = i11;
            this.f50349l = i12;
            this.f50350m = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f50345h, this.f50346i, this.f50347j, this.f50348k, this.f50349l, this.f50350m, continuation);
            hVar.f50344g = obj;
            return hVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 261
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2473b.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: n10.b$i */
    /* JADX INFO: compiled from: Bouquet.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo4/m;", "a", "(Lo4/m;Lz3/q;I)Lo4/m;"}, k = 3, mv = {1, 8, 0})
    static final class i extends u implements q<o4.m, InterfaceC3901q, Integer, o4.m> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2480i f50351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f50352c;

        /* JADX INFO: renamed from: n10.b$i$a */
        /* JADX INFO: compiled from: Bouquet.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.rizzi.bouquet.BouquetKt$tapToZoomVertical$2$1", f = "Bouquet.kt", l = {324}, m = "invokeSuspend")
        @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a extends kotlin.coroutines.jvm.internal.m implements p<h0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f50353a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f50354b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ C2480i f50355c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f50356d;

            /* JADX INFO: renamed from: n10.b$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Bouquet.kt */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0760a extends u implements l<u4.e, j0> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2480i f50357b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ long f50358c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0760a(C2480i c2480i, long j11) {
                    super(1);
                    this.f50357b = c2480i;
                    this.f50358c = j11;
                }

                public final void a(long j11) {
                    if (this.f50357b.n()) {
                        if (this.f50357b.g() > 1.0f) {
                            this.f50357b.r(1.0f);
                            this.f50357b.s(u4.f.a(0.0f, 0.0f));
                            return;
                        }
                        this.f50357b.r(3.0f);
                        l30.s sVar = new l30.s(Integer.valueOf(l6.c.l(this.f50358c) / 2), Integer.valueOf(l6.c.k(this.f50358c) / 2));
                        this.f50357b.s(u4.f.a(-((u4.e.m(j11) - ((Number) sVar.c()).floatValue()) * this.f50357b.k()), -k.m((u4.e.n(j11) - ((Number) sVar.d()).floatValue()) * this.f50357b.k(), -(((Number) sVar.d()).floatValue() * 2.0f), ((Number) sVar.d()).floatValue() * 2.0f)));
                    }
                }

                @Override // z30.l
                public /* bridge */ /* synthetic */ j0 invoke(u4.e eVar) {
                    a(eVar.getPackedValue());
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2480i c2480i, long j11, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f50355c = c2480i;
                this.f50356d = j11;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
                return ((a) create(h0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f50355c, this.f50356d, continuation);
                aVar.f50354b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = b.f();
                int i11 = this.f50353a;
                if (i11 == 0) {
                    v.b(obj);
                    h0 h0Var = (h0) this.f50354b;
                    C0760a c0760a = new C0760a(this.f50355c, this.f50356d);
                    this.f50353a = 1;
                    if (C2517a3.k(h0Var, c0760a, null, null, null, this, 14, null) == objF) {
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

        /* JADX INFO: renamed from: n10.b$i$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Bouquet.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.rizzi.bouquet.BouquetKt$tapToZoomVertical$2$2", f = "Bouquet.kt", l = {344}, m = "invokeSuspend")
        @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0761b extends kotlin.coroutines.jvm.internal.m implements p<h0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f50359a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f50360b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ C2480i f50361c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f50362d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ o0 f50363e;

            /* JADX INFO: renamed from: n10.b$i$b$a */
            /* JADX INFO: compiled from: Bouquet.kt */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class a extends u implements r<u4.e, u4.e, Float, Float, j0> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2480i f50364b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ long f50365c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ o0 f50366d;

                /* JADX INFO: renamed from: n10.b$i$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Bouquet.kt */
                @kotlin.coroutines.jvm.internal.f(c = "com.rizzi.bouquet.BouquetKt$tapToZoomVertical$2$2$1$1", f = "Bouquet.kt", l = {376}, m = "invokeSuspend")
                @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class C0762a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f50367a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ C2480i f50368b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ l30.s<Float, Float> f50369c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0762a(C2480i c2480i, l30.s<Float, Float> sVar, Continuation<? super C0762a> continuation) {
                        super(2, continuation);
                        this.f50368b = c2480i;
                        this.f50369c = sVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                        return new C0762a(this.f50368b, this.f50369c, continuation);
                    }

                    @Override // z30.p
                    public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                        return ((C0762a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        Object objF = b.f();
                        int i11 = this.f50367a;
                        if (i11 == 0) {
                            v.b(obj);
                            z0 lazyState = this.f50368b.getLazyState();
                            float fK = (-this.f50369c.d().floatValue()) / this.f50368b.k();
                            this.f50367a = 1;
                            if (C2526c2.c(lazyState, fK, this) == objF) {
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
                a(C2480i c2480i, long j11, o0 o0Var) {
                    super(4);
                    this.f50364b = c2480i;
                    this.f50365c = j11;
                    this.f50366d = o0Var;
                }

                public final void a(long j11, long j12, float f11, float f12) {
                    long jA;
                    float fN = u4.e.n(j12);
                    Float fValueOf = Float.valueOf(0.0f);
                    l30.s sVar = fN > 0.0f ? this.f50364b.getLazyState().c() ? new l30.s(fValueOf, Float.valueOf(u4.e.n(j12))) : new l30.s(Float.valueOf(u4.e.n(j12)), fValueOf) : this.f50364b.getLazyState().e() ? new l30.s(fValueOf, Float.valueOf(u4.e.n(j12))) : new l30.s(Float.valueOf(u4.e.n(j12)), fValueOf);
                    if (this.f50364b.k() > 1.0f) {
                        float fL = (l6.c.l(this.f50365c) * this.f50364b.k()) - l6.c.l(this.f50365c);
                        float fK = (l6.c.k(this.f50365c) * this.f50364b.k()) - l6.c.k(this.f50365c);
                        float f13 = 2;
                        jA = u4.f.a(k.m(u4.e.m(this.f50364b.h()) + u4.e.m(j12), ((-fL) / f13) * 1.3f, (fL / f13) * 1.3f), k.m(u4.e.n(this.f50364b.h()) + ((Number) sVar.c()).floatValue(), (-fK) / f13, fK / f13));
                    } else {
                        jA = u4.f.a(0.0f, 0.0f);
                    }
                    this.f50364b.s(jA);
                    f70.k.d(this.f50366d, null, null, new C0762a(this.f50364b, sVar, null), 3, null);
                }

                @Override // z30.r
                public /* bridge */ /* synthetic */ j0 f(u4.e eVar, u4.e eVar2, Float f11, Float f12) {
                    a(eVar.getPackedValue(), eVar2.getPackedValue(), f11.floatValue(), f12.floatValue());
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0761b(C2480i c2480i, long j11, o0 o0Var, Continuation<? super C0761b> continuation) {
                super(2, continuation);
                this.f50361c = c2480i;
                this.f50362d = j11;
                this.f50363e = o0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
                return ((C0761b) create(h0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C0761b c0761b = new C0761b(this.f50361c, this.f50362d, this.f50363e, continuation);
                c0761b.f50360b = obj;
                return c0761b;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = b.f();
                int i11 = this.f50359a;
                if (i11 == 0) {
                    v.b(obj);
                    h0 h0Var = (h0) this.f50360b;
                    a aVar = new a(this.f50361c, this.f50362d, this.f50363e);
                    this.f50359a = 1;
                    if (C2547g3.g(h0Var, true, aVar, this) == objF) {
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

        /* JADX INFO: renamed from: n10.b$i$c */
        /* JADX INFO: compiled from: Bouquet.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class c extends u implements l<d3, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2480i f50370b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(C2480i c2480i) {
                super(1);
                this.f50370b = c2480i;
            }

            public final void a(d3 graphicsLayer) {
                s.i(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.n(this.f50370b.k());
                graphicsLayer.E(this.f50370b.k());
                graphicsLayer.L(u4.e.m(this.f50370b.h()));
                graphicsLayer.i(u4.e.n(this.f50370b.h()));
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(d3 d3Var) {
                a(d3Var);
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(C2480i c2480i, long j11) {
            super(3);
            this.f50351b = c2480i;
            this.f50352c = j11;
        }

        public final o4.m a(o4.m composed, InterfaceC3901q interfaceC3901q, int i11) {
            s.i(composed, "$this$composed");
            interfaceC3901q.D(-1653338782);
            if (C3804c0.m()) {
                C3804c0.q(-1653338782, i11, -1, "com.rizzi.bouquet.tapToZoomVertical.<anonymous> (Bouquet.kt:319)");
            }
            interfaceC3901q.D(773894976);
            interfaceC3901q.D(-492369756);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                C3909r0 c3909r0 = new C3909r0(C3833g1.j(p30.i.f60821a, interfaceC3901q));
                interfaceC3901q.w(c3909r0);
                objE = c3909r0;
            }
            interfaceC3901q.W();
            o0 coroutineScope = ((C3909r0) objE).getCoroutineScope();
            interfaceC3901q.W();
            j0 j0Var = j0.f45804a;
            o4.m mVarC = c3.c(composed.x(new s0(j0Var, null, null, new t0.a(new a(this.f50351b, this.f50352c, null)), 6, null)).x(new s0(j0Var, null, null, new t0.a(new C0761b(this.f50351b, this.f50352c, coroutineScope, null)), 6, null)), new c(this.f50351b));
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.W();
            return mVarC;
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ o4.m invoke(o4.m mVar, InterfaceC3901q interfaceC3901q, Integer num) {
            return a(mVar, interfaceC3901q, num.intValue());
        }
    }

    /* JADX INFO: renamed from: n10.b$j */
    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {1, 8, 0})
    public static final class j extends u implements l<a2, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2480i f50371b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C2480i c2480i) {
            super(1);
            this.f50371b = c2480i;
        }

        public final void a(a2 a2Var) {
            s.i(a2Var, "$this$null");
            a2Var.b("verticalTapToZoom");
            a2Var.getProperties().b("state", this.f50371b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(a2 a2Var) {
            a(a2Var);
            return j0.f45804a;
        }
    }

    public static final void a(int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        int i14;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-839930781);
        if ((i13 & 14) == 0) {
            i14 = (interfaceC3901qJ.d(i11) ? 4 : 2) | i13;
        } else {
            i14 = i13;
        }
        if ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
            i14 |= interfaceC3901qJ.d(i12) ? 32 : 16;
        }
        if ((i14 & 91) == 18 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (C3804c0.m()) {
                C3804c0.q(-839930781, i14, -1, "com.rizzi.bouquet.BlackPage (Bouquet.kt:447)");
            }
            t2.s.b(n2.j.d(x3.t(o4.m.INSTANCE, d(i11, interfaceC3901qJ, i14 & 14), d(i12, interfaceC3901qJ, (i14 >> 3) & 14)), r1.INSTANCE.i(), null, 2, null), interfaceC3901qJ, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M == null) {
            return;
        }
        interfaceC3878m4M.a(new a(i11, i12, i13));
    }

    public static final void b(C2480i state, o4.m modifier, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        o4.m mVar;
        s.i(state, "state");
        s.i(modifier, "modifier");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-66196077);
        if ((i11 & 14) == 0) {
            i12 = (interfaceC3901qJ.X(state) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
            i12 |= interfaceC3901qJ.X(modifier) ? 32 : 16;
        }
        if ((i12 & 91) == 18 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
            mVar = modifier;
        } else {
            if (C3804c0.m()) {
                C3804c0.q(-66196077, i12, -1, "com.rizzi.bouquet.VerticalPDFReader (Bouquet.kt:42)");
            }
            mVar = modifier;
            c0.d(mVar, o4.e.INSTANCE.m(), false, m.b(interfaceC3901qJ, 401723773, true, new C0754b(state)), interfaceC3901qJ, ((i12 >> 3) & 14) | 3120, 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M == null) {
            return;
        }
        interfaceC3878m4M.a(new c(state, mVar, i11));
    }

    public static final float d(int i11, InterfaceC3901q interfaceC3901q, int i12) {
        interfaceC3901q.D(319134246);
        if (C3804c0.m()) {
            C3804c0.q(319134246, i12, -1, "com.rizzi.bouquet.dp (Bouquet.kt:102)");
        }
        float fJ = l6.i.j(i11 / ((l6.e) interfaceC3901q.Q(c1.h())).getDensity());
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.W();
        return fJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [n10.g] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [n10.g] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [n10.g] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(f70.o0 r8, android.content.Context r9, kotlin.AbstractC2478g r10, int r11, int r12, boolean r13) {
        /*
            l30.u$a r0 = l30.u.INSTANCE     // Catch: java.lang.Throwable -> L54
            boolean r0 = r10.m()     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L31
            r1 = r9
            f70.k0 r9 = f70.e1.b()     // Catch: java.lang.Throwable -> L2c
            n10.b$d r0 = new n10.b$d     // Catch: java.lang.Throwable -> L2c
            r6 = 0
            r3 = r11
            r4 = r12
            r5 = r13
            r2 = r1
            r1 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L29
            r11 = r0
            r3 = r1
            r12 = 2
            r13 = 0
            r10 = 0
            f70.b2 r8 = f70.i.d(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L24
            r10 = r3
            goto La7
        L24:
            r0 = move-exception
        L25:
            r8 = r0
            r10 = r3
            goto Lb2
        L29:
            r0 = move-exception
            r3 = r1
            goto L25
        L2c:
            r0 = move-exception
            r3 = r10
        L2e:
            r8 = r0
            goto Lb2
        L31:
            r1 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            n10.h r2 = r3.getResource()     // Catch: java.lang.Throwable -> L56
            boolean r9 = r2 instanceof kotlin.AbstractC2479h.Local     // Catch: java.lang.Throwable -> L56
            if (r9 == 0) goto L59
            f70.k0 r9 = f70.e1.b()     // Catch: java.lang.Throwable -> L56
            n10.b$e r0 = new n10.b$e     // Catch: java.lang.Throwable -> L56
            r7 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L56
            r10 = r3
            r4 = 2
            r5 = 0
            r2 = 0
            r1 = r9
            r3 = r0
            r0 = r8
            f70.b2 r8 = f70.i.d(r0, r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L54
            goto La7
        L54:
            r0 = move-exception
            goto L2e
        L56:
            r0 = move-exception
            r10 = r3
            goto L2e
        L59:
            r10 = r3
            boolean r9 = r2 instanceof kotlin.AbstractC2479h.Remote     // Catch: java.lang.Throwable -> L54
            if (r9 == 0) goto L74
            f70.k0 r9 = f70.e1.b()     // Catch: java.lang.Throwable -> L54
            n10.b$f r0 = new n10.b$f     // Catch: java.lang.Throwable -> L54
            r7 = 0
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L56
            r4 = 2
            r5 = 0
            r2 = 0
            r1 = r9
            r3 = r0
            r0 = r8
            f70.b2 r8 = f70.i.d(r0, r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L54
            goto La7
        L74:
            boolean r9 = r2 instanceof kotlin.AbstractC2479h.Base64     // Catch: java.lang.Throwable -> L54
            if (r9 == 0) goto L8e
            f70.k0 r9 = f70.e1.b()     // Catch: java.lang.Throwable -> L54
            n10.b$g r0 = new n10.b$g     // Catch: java.lang.Throwable -> L54
            r7 = 0
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L56
            r4 = 2
            r5 = 0
            r2 = 0
            r1 = r9
            r3 = r0
            r0 = r8
            f70.b2 r8 = f70.i.d(r0, r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L54
            goto La7
        L8e:
            boolean r9 = r2 instanceof kotlin.AbstractC2479h.Asset     // Catch: java.lang.Throwable -> L54
            if (r9 == 0) goto Lac
            f70.k0 r9 = f70.e1.b()     // Catch: java.lang.Throwable -> L54
            n10.b$h r0 = new n10.b$h     // Catch: java.lang.Throwable -> L54
            r7 = 0
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L56
            r4 = 2
            r5 = 0
            r2 = 0
            r1 = r9
            r3 = r0
            r0 = r8
            f70.b2 r8 = f70.i.d(r0, r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L54
        La7:
            java.lang.Object r8 = l30.u.b(r8)     // Catch: java.lang.Throwable -> L54
            goto Lbc
        Lac:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L54
            r8.<init>()     // Catch: java.lang.Throwable -> L54
            throw r8     // Catch: java.lang.Throwable -> L54
        Lb2:
            l30.u$a r9 = l30.u.INSTANCE
            java.lang.Object r8 = l30.v.a(r8)
            java.lang.Object r8 = l30.u.b(r8)
        Lbc:
            java.lang.Throwable r8 = l30.u.e(r8)
            if (r8 == 0) goto Lc5
            r10.o(r8)
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2473b.e(f70.o0, android.content.Context, n10.g, int, int, boolean):void");
    }

    public static final o4.m f(o4.m tapToZoomVertical, C2480i state, long j11) {
        s.i(tapToZoomVertical, "$this$tapToZoomVertical");
        s.i(state, "state");
        return o4.k.b(tapToZoomVertical, y1.b() ? new j(state) : y1.a(), new i(state, j11));
    }
}
