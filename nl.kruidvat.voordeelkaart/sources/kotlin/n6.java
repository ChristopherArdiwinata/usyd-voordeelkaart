package kotlin;

import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f70.o0;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.s0;
import l30.j0;
import l30.v;
import l4.SnapshotStateList;
import l6.o;
import l6.q;
import l6.r;
import l6.u;
import n2.f0;
import n2.f1;
import u4.g;
import u5.d0;
import u5.h0;
import u5.i0;
import u5.w;
import v4.c3;
import v4.d3;
import v4.e4;
import v4.m3;
import v4.q3;
import x5.SpanStyle;
import x5.TextLayoutInput;
import x5.TextLayoutResult;
import x5.e;
import x5.l;
import x5.t3;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: TextLinkScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\u0006*\u00020\u00062\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\tH\u0002¢\u0006\u0004\b\r\u0010\fJ#\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\t2\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u0004\u0018\u00010\u0018*\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J;\u0010&\u001a\u00020\u001e2\u0016\u0010\"\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010!\"\u0004\u0018\u00010\u00012\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001e0#H\u0003¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001eH\u0007¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0002H\u0000¢\u0006\u0004\b*\u0010+R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010+R/\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010/\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00109\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u0010-\u001a\u0004\b7\u0010+\"\u0004\b8\u0010\u0005R&\u0010=\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001e0#0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020?0>8F¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lc3/n6;", "", "Lx5/e;", "initialText", "<init>", "(Lx5/e;)V", "Lo4/m;", "Lx5/e$d;", "Lx5/l;", "Landroidx/compose/foundation/text/LinkRange;", "link", "J", "(Lo4/m;Lx5/e$d;)Lo4/m;", "A", "Lv4/e4;", "I", "(Lx5/e$d;)Lv4/e4;", "Lv4/q3;", "G", "(Lx5/e$d;)Lv4/q3;", "Lx5/s3;", "textLayoutResult", "z", "(Lx5/e$d;Lx5/s3;)Lx5/e$d;", "Lx5/g3;", "other", "F", "(Lx5/g3;Lx5/g3;)Lx5/g3;", "Landroidx/compose/ui/platform/c3;", "uriHandler", "Ll30/j0;", "E", "(Lx5/l;Landroidx/compose/ui/platform/c3;)V", "", "keys", "Lkotlin/Function1;", "Lc3/b4;", "block", "s", "([Ljava/lang/Object;Lz30/l;Lz3/q;I)V", "n", "(Lz3/q;I)V", "y", "()Lx5/e;", "a", "Lx5/e;", "getInitialText$foundation", "<set-?>", "b", "Lz3/i2;", m20.a.f49006c, "()Lx5/s3;", i.f21753n, "(Lx5/s3;)V", "c", "getText$foundation", "setText$foundation", "text", "Ll4/u;", "d", "Ll4/u;", "annotators", "Lkotlin/Function0;", "", "C", "()Lz30/a;", "shouldMeasureLinks", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e initialText;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private e text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 textLayoutResult = C3886n5.e(null, null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateList<l<b4, j0>> annotators = C3837g5.f();

    /* JADX INFO: compiled from: TextLinkScope.kt */
    @f(c = "androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$3$1", f = "TextLinkScope.kt", l = {247}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o3 f11894b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o3 o3Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f11894b = o3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f11894b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f11893a;
            if (i11 == 0) {
                v.b(obj);
                o3 o3Var = this.f11894b;
                this.f11893a = 1;
                if (o3Var.e(this) == objF) {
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

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"c3/n6$b", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f11896b;

        public b(l lVar) {
            this.f11896b = lVar;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            n6.this.annotators.remove(this.f11896b);
        }
    }

    /* JADX INFO: compiled from: TextLinkScope.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"c3/n6$c", "Lv4/e4;", "Lu4/k;", "size", "Ll6/u;", "layoutDirection", "Ll6/e;", "density", "Lv4/m3;", "a", "(JLl6/u;Ll6/e;)Lv4/m3;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements e4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q3 f11897a;

        c(q3 q3Var) {
            this.f11897a = q3Var;
        }

        @Override // v4.e4
        public m3 a(long size, u layoutDirection, l6.e density) {
            return new m3.a(this.f11897a);
        }
    }

    public n6(e eVar) {
        this.initialText = eVar;
        this.text = eVar.a(new l() { // from class: c3.a6
            @Override // z30.l
            public final Object invoke(Object obj) {
                return n6.w((e.Range) obj);
            }
        });
    }

    private final o4.m A(o4.m mVar, final e.Range<x5.l> range) {
        return c3.c(mVar, new l() { // from class: c3.j6
            @Override // z30.l
            public final Object invoke(Object obj) {
                return n6.B(this.f11769a, range, (d3) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(n6 n6Var, e.Range range, d3 d3Var) {
        e4 e4VarI = n6Var.I(range);
        if (e4VarI != null) {
            d3Var.r2(e4VarI);
            d3Var.q(true);
        }
        return j0.f45804a;
    }

    private final void E(x5.l link, androidx.compose.ui.platform.c3 uriHandler) {
        x5.m linkInteractionListener;
        if (!(link instanceof l.b)) {
            if (!(link instanceof l.a) || (linkInteractionListener = ((l.a) link).getLinkInteractionListener()) == null) {
                return;
            }
            linkInteractionListener.a(link);
            return;
        }
        x5.m linkInteractionListener2 = ((l.b) link).getLinkInteractionListener();
        if (linkInteractionListener2 != null) {
            linkInteractionListener2.a(link);
        } else {
            try {
                uriHandler.a(((l.b) link).getUrl());
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    private final SpanStyle F(SpanStyle spanStyle, SpanStyle spanStyle2) {
        SpanStyle spanStyleY;
        return (spanStyle == null || (spanStyleY = spanStyle.y(spanStyle2)) == null) ? spanStyle2 : spanStyleY;
    }

    private final q3 G(e.Range<x5.l> link) {
        q3 q3VarZ = null;
        if (!C().invoke().booleanValue()) {
            return null;
        }
        TextLayoutResult textLayoutResultD = D();
        if (textLayoutResultD != null) {
            e.Range<x5.l> rangeZ = z(link, textLayoutResultD);
            if (rangeZ == null) {
                return null;
            }
            q3VarZ = textLayoutResultD.z(rangeZ.h(), rangeZ.f());
            g gVarD = textLayoutResultD.d(rangeZ.h());
            q3VarZ.p(u4.e.e(u4.e.e((((long) Float.floatToRawIntBits(textLayoutResultD.q(rangeZ.h()) == textLayoutResultD.q(rangeZ.f() + (-1)) ? Math.min(textLayoutResultD.d(rangeZ.f() - 1).getLeft(), gVarD.getLeft()) : 0.0f)) << 32) | (((long) Float.floatToRawIntBits(gVarD.getTop())) & 4294967295L)) ^ (-9223372034707292160L)));
        }
        return q3VarZ;
    }

    private final e4 I(e.Range<x5.l> link) {
        q3 q3VarG = G(link);
        if (q3VarG != null) {
            return new c(q3VarG);
        }
        return null;
    }

    private final o4.m J(o4.m mVar, final e.Range<x5.l> range) {
        return mVar.x(new u6(new v6() { // from class: c3.m6
            @Override // kotlin.v6
            public final s6 a(t6 t6Var) {
                return n6.K(this.f11854a, range, t6Var);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s6 K(n6 n6Var, e.Range range, t6 t6Var) {
        TextLayoutResult textLayoutResultD = n6Var.D();
        if (textLayoutResultD == null) {
            return t6Var.a(0, 0, new z30.a() { // from class: c3.b6
                @Override // z30.a
                public final Object invoke() {
                    return n6.L();
                }
            });
        }
        e.Range<x5.l> rangeZ = n6Var.z(range, textLayoutResultD);
        if (rangeZ == null) {
            return t6Var.a(0, 0, new z30.a() { // from class: c3.c6
                @Override // z30.a
                public final Object invoke() {
                    return n6.M();
                }
            });
        }
        final q qVarB = r.b(textLayoutResultD.z(rangeZ.h(), rangeZ.f()).getBounds());
        return t6Var.a(qVarB.l(), qVarB.f(), new z30.a() { // from class: c3.d6
            @Override // z30.a
            public final Object invoke() {
                return n6.N(qVarB);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o L() {
        return o.c(o.INSTANCE.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o M() {
        return o.c(o.INSTANCE.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o N(q qVar) {
        return o.c(qVar.k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(i0 i0Var) {
        h0<j0> h0VarY = d0.f75112a.y();
        j0 j0Var = j0.f45804a;
        i0Var.b(h0VarY, j0Var);
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(n6 n6Var, e.Range range, androidx.compose.ui.platform.c3 c3Var) {
        n6Var.E((x5.l) range.g(), c3Var);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(n6 n6Var, e.Range range, o3 o3Var, b4 b4Var) {
        t3 styles;
        t3 styles2;
        t3 styles3;
        t3 styles4 = ((x5.l) range.g()).getStyles();
        SpanStyle pressedStyle = null;
        SpanStyle spanStyleF = n6Var.F(n6Var.F(styles4 != null ? styles4.getStyle() : null, (!o3Var.f() || (styles3 = ((x5.l) range.g()).getStyles()) == null) ? null : styles3.getFocusedStyle()), (!o3Var.g() || (styles2 = ((x5.l) range.g()).getStyles()) == null) ? null : styles2.getHoveredStyle());
        if (o3Var.h() && (styles = ((x5.l) range.g()).getStyles()) != null) {
            pressedStyle = styles.getPressedStyle();
        }
        b4Var.c(range, n6Var.F(spanStyleF, pressedStyle));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(n6 n6Var, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        n6Var.n(interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    private final void s(final Object[] objArr, final z30.l<? super b4, j0> lVar, InterfaceC3901q interfaceC3901q, final int i11) {
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-2083052099);
        int i12 = (i11 & 48) == 0 ? (interfaceC3901qJ.G(lVar) ? 32 : 16) | i11 : i11;
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(this) ? 256 : 128;
        }
        interfaceC3901qJ.I(-358306546, Integer.valueOf(objArr.length));
        int i13 = i12 | (interfaceC3901qJ.d(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i13 |= interfaceC3901qJ.G(obj) ? 4 : 0;
        }
        interfaceC3901qJ.V();
        if ((i13 & 14) == 0) {
            i13 |= 2;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2083052099, i13, -1, "androidx.compose.foundation.text.TextLinkScope.StyleAnnotation (TextLinkScope.kt:315)");
            }
            s0 s0Var = new s0(2);
            s0Var.a(lVar);
            s0Var.b(objArr);
            Object[] objArrD = s0Var.d(new Object[s0Var.c()]);
            boolean zG = interfaceC3901qJ.G(this) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: c3.k6
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return n6.t(this.f11781a, lVar, (C3812d1) obj2);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            C3833g1.d(objArrD, (z30.l) objE, interfaceC3901qJ, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: c3.l6
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return n6.u(this.f11796a, objArr, lVar, i11, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 t(n6 n6Var, z30.l lVar, C3812d1 c3812d1) {
        n6Var.annotators.add(lVar);
        return n6Var.new b(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(n6 n6Var, Object[] objArr, z30.l lVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        n6Var.s(objArr, lVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(n6 n6Var) {
        TextLayoutInput layoutInput;
        e eVar = n6Var.text;
        TextLayoutResult textLayoutResultD = n6Var.D();
        return s.e(eVar, (textLayoutResultD == null || (layoutInput = textLayoutResultD.getLayoutInput()) == null) ? null : layoutInput.getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List w(e.Range range) {
        SpanStyle spanStyle;
        if (range.g() instanceof x5.l) {
            Object objG = range.g();
            s.g(objG, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
            if (!o6.b(((x5.l) objG).getStyles())) {
                Object objG2 = range.g();
                s.g(objG2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
                t3 styles = ((x5.l) objG2).getStyles();
                if (styles == null || (spanStyle = styles.getStyle()) == null) {
                    spanStyle = new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65535, null);
                }
                return kotlin.collections.u.g(range, new e.Range(spanStyle, range.h(), range.f()));
            }
        }
        return kotlin.collections.u.g(range);
    }

    private final e.Range<x5.l> z(e.Range<x5.l> link, TextLayoutResult textLayoutResult) {
        int iP = TextLayoutResult.p(textLayoutResult, textLayoutResult.n() - 1, false, 2, null);
        if (link.h() < iP) {
            return e.Range.e(link, null, 0, Math.min(link.f(), iP), null, 11, null);
        }
        return null;
    }

    public final z30.a<Boolean> C() {
        return new z30.a() { // from class: c3.i6
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(n6.v(this.f11758a));
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TextLayoutResult D() {
        return (TextLayoutResult) this.textLayoutResult.getValue();
    }

    public final void H(TextLayoutResult textLayoutResult) {
        this.textLayoutResult.setValue(textLayoutResult);
    }

    public final void n(InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1154651354);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(this) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        int i13 = 1;
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1154651354, i12, -1, "androidx.compose.foundation.text.TextLinkScope.LinksComposables (TextLinkScope.kt:214)");
            }
            final androidx.compose.ui.platform.c3 c3Var = (androidx.compose.ui.platform.c3) interfaceC3901qJ.Q(c1.t());
            e eVar = this.text;
            List<e.Range<x5.l>> listE = eVar.e(0, eVar.length());
            int size = listE.size();
            int i14 = 0;
            while (i14 < size) {
                final e.Range<x5.l> range = listE.get(i14);
                if (range.h() != range.f()) {
                    interfaceC3901qJ.Y(725478935);
                    Object objE = interfaceC3901qJ.E();
                    InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
                    if (objE == companion.a()) {
                        objE = r2.l.a();
                        interfaceC3901qJ.w(objE);
                    }
                    r2.m mVar = (r2.m) objE;
                    o4.m mVarA = A(o4.m.INSTANCE, range);
                    Object objE2 = interfaceC3901qJ.E();
                    if (objE2 == companion.a()) {
                        objE2 = new z30.l() { // from class: c3.e6
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return n6.o((i0) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE2);
                    }
                    o4.m mVarB = h5.v.b(f1.b(J(w.d(mVarA, false, (z30.l) objE2, i13, null), range), mVar, false, 2, null), h5.u.INSTANCE.b(), false, 2, null);
                    boolean zG = interfaceC3901qJ.G(this) | interfaceC3901qJ.X(range) | interfaceC3901qJ.G(c3Var);
                    Object objE3 = interfaceC3901qJ.E();
                    if (zG || objE3 == companion.a()) {
                        objE3 = new z30.a() { // from class: c3.f6
                            @Override // z30.a
                            public final Object invoke() {
                                return n6.p(this.f11680a, range, c3Var);
                            }
                        };
                        interfaceC3901qJ.w(objE3);
                    }
                    t2.s.b(f0.s(mVarB, mVar, null, false, null, null, null, null, null, false, (z30.a) objE3, 508, null), interfaceC3901qJ, 0);
                    if (o6.b(range.g().getStyles())) {
                        interfaceC3901qJ.Y(716130110);
                    } else {
                        interfaceC3901qJ.Y(726303039);
                        Object objE4 = interfaceC3901qJ.E();
                        if (objE4 == companion.a()) {
                            objE4 = new o3(mVar);
                            interfaceC3901qJ.w(objE4);
                        }
                        final o3 o3Var = (o3) objE4;
                        j0 j0Var = j0.f45804a;
                        Object objE5 = interfaceC3901qJ.E();
                        if (objE5 == companion.a()) {
                            objE5 = new a(o3Var, null);
                            interfaceC3901qJ.w(objE5);
                        }
                        C3833g1.f(j0Var, (p) objE5, interfaceC3901qJ, 6);
                        Boolean boolValueOf = Boolean.valueOf(o3Var.g());
                        Boolean boolValueOf2 = Boolean.valueOf(o3Var.f());
                        Boolean boolValueOf3 = Boolean.valueOf(o3Var.h());
                        t3 styles = range.g().getStyles();
                        SpanStyle style = styles != null ? styles.getStyle() : null;
                        t3 styles2 = range.g().getStyles();
                        SpanStyle focusedStyle = styles2 != null ? styles2.getFocusedStyle() : null;
                        t3 styles3 = range.g().getStyles();
                        SpanStyle hoveredStyle = styles3 != null ? styles3.getHoveredStyle() : null;
                        t3 styles4 = range.g().getStyles();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, style, focusedStyle, hoveredStyle, styles4 != null ? styles4.getPressedStyle() : null};
                        boolean zG2 = interfaceC3901qJ.G(this) | interfaceC3901qJ.X(range);
                        Object objE6 = interfaceC3901qJ.E();
                        if (zG2 || objE6 == companion.a()) {
                            objE6 = new z30.l() { // from class: c3.g6
                                @Override // z30.l
                                public final Object invoke(Object obj) {
                                    return n6.q(this.f11691a, range, o3Var, (b4) obj);
                                }
                            };
                            interfaceC3901qJ.w(objE6);
                        }
                        s(objArr, (z30.l) objE6, interfaceC3901qJ, (i12 << 6) & 896);
                    }
                    interfaceC3901qJ.R();
                } else {
                    interfaceC3901qJ.Y(716130110);
                }
                interfaceC3901qJ.R();
                i14++;
                i13 = 1;
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: c3.h6
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n6.r(this.f11714a, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final e y() {
        e styledText;
        if (this.annotators.isEmpty()) {
            styledText = this.text;
        } else {
            b4 b4Var = new b4(this.text);
            SnapshotStateList<z30.l<b4, j0>> snapshotStateList = this.annotators;
            int size = snapshotStateList.size();
            for (int i11 = 0; i11 < size; i11++) {
                snapshotStateList.get(i11).invoke(b4Var);
            }
            styledText = b4Var.getStyledText();
        }
        this.text = styledText;
        return styledText;
    }
}
