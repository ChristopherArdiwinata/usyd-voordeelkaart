package kotlin;

import androidx.compose.ui.platform.a2;
import androidx.compose.ui.platform.y1;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import i2.g2;
import i2.h0;
import i2.o;
import i2.o3;
import i2.r2;
import i2.u2;
import kotlin.AbstractC2444s1;
import kotlin.C2396g1;
import kotlin.C2415l0;
import kotlin.C3229ad;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.c;
import l6.i;
import n2.c2;
import n5.g;
import o4.k;
import o4.m;
import t2.e3;
import t2.h3;
import t2.s;
import t2.x3;
import t2.y;
import v4.c3;
import v4.e4;
import v4.k3;
import v4.m4;
import v4.r1;
import v4.x2;
import w3.d0;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.ad, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a{\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001as\u0010\u001d\u001a\u00020\u0004*\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u00152\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\nH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010#\u001a\u00020\u00062\b\b\u0002\u0010\u001f\u001a\u00020\f2\b\b\u0002\u0010 \u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$\u001a!\u0010'\u001a\u00020\b*\u00020\b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0%H\u0000¢\u0006\u0004\b'\u0010(\u001a'\u0010/\u001a\u00020)2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0000¢\u0006\u0004\b/\u00100\u001aO\u0010;\u001a\u00020\b*\u00020\b2\f\u00103\u001a\b\u0012\u0004\u0012\u000202012\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0014\u0010:\u001a\u0010\u0012\u0004\u0012\u000208\u0012\u0006\u0012\u0004\u0018\u0001090\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b;\u0010<\"\u001a\u0010A\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u001a\u0010D\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010>\u001a\u0004\bC\u0010@\"\u001a\u0010G\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\bE\u0010>\u001a\u0004\bF\u0010@\"\u0014\u0010I\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010>\"\u0014\u0010K\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010>\"\u001a\u0010Q\u001a\u00020L8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u001a\u0010S\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010>\u001a\u0004\bR\u0010@\"\u001a\u0010V\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\bT\u0010>\u001a\u0004\bU\u0010@\"\u0014\u0010X\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010>\"\u0014\u0010Y\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010>\"\u001a\u0010\\\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\bZ\u0010>\u001a\u0004\b[\u0010@\"\u001a\u0010_\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b]\u0010>\u001a\u0004\b^\u0010@¨\u0006b²\u0006\f\u0010`\u001a\u00020)8\nX\u008a\u0084\u0002²\u0006\f\u0010a\u001a\u00020)8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/window/u;", "positionProvider", "Lkotlin/Function1;", "Lv3/dd;", "Ll30/j0;", "tooltip", "Lv3/fd;", "state", "Lo4/m;", "modifier", "Lkotlin/Function0;", "onDismissRequest", "", "focusable", "enableUserInput", "hasAction", "content", "j", "(Landroidx/compose/ui/window/u;Lz30/q;Lv3/fd;Lo4/m;Lz30/a;ZZZLz30/p;Lz3/q;II)V", "Lv4/e4;", "caretShape", "Ll6/i;", "maxWidth", "shape", "Lv4/r1;", "contentColor", "containerColor", "tonalElevation", "shadowElevation", "g", "(Lv3/dd;Lo4/m;Lv4/e4;FLv4/e4;JJFFLz30/p;Lz3/q;II)V", "initialIsVisible", "isPersistent", "Ln2/c2;", "mutatorMutex", "v", "(ZZLn2/c2;Lz3/q;II)Lv3/fd;", "Li2/g2;", "transition", "m", "(Lo4/m;Li2/g2;)Lo4/m;", "", "tooltipWidth", "", "screenWidthPx", "Lu4/g;", "anchorBounds", "n", "(FILu4/g;)F", "Lz3/i2;", "Lv4/k3;", "transformationMatrix", "Ll6/e;", "density", "Ll6/s;", "windowContainerSize", "Ll5/x0;", "Ll5/a0;", "getAnchorLayoutCoordinates", "s", "(Lo4/m;Lz3/i2;Ll6/e;JLz30/l;Landroidx/compose/ui/window/u;)Lo4/m;", "a", "F", "p", "()F", "SpacingBetweenTooltipAndAnchor", "b", "q", "TooltipMinHeight", "c", "r", "TooltipMinWidth", "d", "PlainTooltipVerticalPadding", "e", "PlainTooltipHorizontalPadding", "Lt2/h3;", "f", "Lt2/h3;", "o", "()Lt2/h3;", "PlainTooltipContentPadding", "getRichTooltipHorizontalPadding", "RichTooltipHorizontalPadding", "h", "getHeightToSubheadFirstLine", "HeightToSubheadFirstLine", "i", "HeightFromSubheadToTextFirstLine", "TextBottomPadding", "k", "getActionLabelMinHeight", "ActionLabelMinHeight", "l", "getActionLabelBottomPadding", "ActionLabelBottomPadding", "scale", "alpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3229ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f77463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f77464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f77465c = i.j(40);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f77466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f77467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h3 f77468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f77469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f77470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f77471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f77472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f77473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f77474l;

    /* JADX INFO: renamed from: v3.ad$a */
    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f77475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f77476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77477c;

        /* JADX WARN: Multi-variable type inference failed */
        a(float f11, long j11, p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
            this.f77475a = f11;
            this.f77476b = j11;
            this.f77477c = pVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1573998995, i11, -1, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.kt:462)");
            }
            m mVarL = e3.l(x3.v(m.INSTANCE, C3229ad.r(), C3229ad.q(), this.f77475a, 0.0f, 8, null), C3229ad.o());
            long j11 = this.f77476b;
            p<InterfaceC3901q, Integer, j0> pVar = this.f77477c;
            InterfaceC2455v0 interfaceC2455v0I = s.i(o4.e.INSTANCE.o(), false);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarL);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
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
            p<g, Integer, j0> pVarC = companion.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            y yVar = y.f70889a;
            C3881n0.d(new C3877m3[]{C3412n1.a().d(r1.j(j11)), C3423nc.y().d(C3514td.e(y3.y.f89562a.d(), interfaceC3901q, 6))}, pVar, interfaceC3901q, C3877m3.f91614i);
            interfaceC3901q.y();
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

    /* JADX INFO: renamed from: v3.ad$b */
    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g2<Boolean> f77478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q<InterfaceC3274dd, InterfaceC3901q, Integer, j0> f77479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C3289ed f77480c;

        /* JADX WARN: Multi-variable type inference failed */
        b(g2<Boolean> g2Var, q<? super InterfaceC3274dd, ? super InterfaceC3901q, ? super Integer, j0> qVar, C3289ed c3289ed) {
            this.f77478a = g2Var;
            this.f77479b = qVar;
            this.f77480c = c3289ed;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-527401546, i11, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:321)");
            }
            m mVarM = C3229ad.m(m.INSTANCE, this.f77478a);
            q<InterfaceC3274dd, InterfaceC3901q, Integer, j0> qVar = this.f77479b;
            C3289ed c3289ed = this.f77480c;
            InterfaceC2455v0 interfaceC2455v0I = s.i(o4.e.INSTANCE.o(), false);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarM);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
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
            p<g, Integer, j0> pVarC = companion.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            y yVar = y.f70889a;
            qVar.invoke(c3289ed, interfaceC3901q, 6);
            interfaceC3901q.y();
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

    /* JADX INFO: renamed from: v3.ad$c */
    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<InterfaceC2371a0> f77481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f77482b;

        /* JADX WARN: Multi-variable type inference failed */
        c(InterfaceC3848i2<InterfaceC2371a0> interfaceC3848i2, p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
            this.f77481a = interfaceC3848i2;
            this.f77482b = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(InterfaceC3848i2 interfaceC3848i2, InterfaceC2371a0 interfaceC2371a0) {
            interfaceC3848i2.setValue(interfaceC2371a0);
            return j0.f45804a;
        }

        public final void b(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-23901870, i11, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:316)");
            }
            m.Companion companion = m.INSTANCE;
            final InterfaceC3848i2<InterfaceC2371a0> interfaceC3848i2 = this.f77481a;
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: v3.bd
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3229ad.c.c(interfaceC3848i2, (InterfaceC2371a0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            m mVarA = C2396g1.a(companion, (l) objE);
            p<InterfaceC3901q, Integer, j0> pVar = this.f77482b;
            InterfaceC2455v0 interfaceC2455v0I = s.i(o4.e.INSTANCE.o(), false);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarA);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            p<g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            pVar.invoke(interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            b(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.ad$d */
    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class d extends u implements l<a2, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f77483b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(g2 g2Var) {
            super(1);
            this.f77483b = g2Var;
        }

        public final void a(a2 a2Var) {
            a2Var.b("animateTooltip");
            a2Var.getProperties().b("transition", this.f77483b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(a2 a2Var) {
            a(a2Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.ad$e */
    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements q<m, InterfaceC3901q, Integer, m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g2<Boolean> f77484a;

        /* JADX INFO: renamed from: v3.ad$e$a */
        /* JADX INFO: compiled from: Tooltip.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements q<g2.b<Boolean>, InterfaceC3901q, Integer, h0<Float>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0<Float> f77485a;

            a(h0<Float> h0Var) {
                this.f77485a = h0Var;
            }

            public final h0<Float> a(g2.b<Boolean> bVar, InterfaceC3901q interfaceC3901q, int i11) {
                interfaceC3901q.Y(-281714272);
                if (C3804c0.m()) {
                    C3804c0.q(-281714272, i11, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1280)");
                }
                h0<Float> h0Var = this.f77485a;
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3901q.R();
                return h0Var;
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ h0<Float> invoke(g2.b<Boolean> bVar, InterfaceC3901q interfaceC3901q, Integer num) {
                return a(bVar, interfaceC3901q, num.intValue());
            }
        }

        /* JADX INFO: renamed from: v3.ad$e$b */
        /* JADX INFO: compiled from: Tooltip.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b implements q<g2.b<Boolean>, InterfaceC3901q, Integer, h0<Float>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0<Float> f77486a;

            b(h0<Float> h0Var) {
                this.f77486a = h0Var;
            }

            public final h0<Float> a(g2.b<Boolean> bVar, InterfaceC3901q interfaceC3901q, int i11) {
                interfaceC3901q.Y(386845748);
                if (C3804c0.m()) {
                    C3804c0.q(386845748, i11, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1272)");
                }
                h0<Float> h0Var = this.f77486a;
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3901q.R();
                return h0Var;
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ h0<Float> invoke(g2.b<Boolean> bVar, InterfaceC3901q interfaceC3901q, Integer num) {
                return a(bVar, interfaceC3901q, num.intValue());
            }
        }

        e(g2<Boolean> g2Var) {
            this.f77484a = g2Var;
        }

        private static final float b(InterfaceC3928t5<Float> interfaceC3928t5) {
            return interfaceC3928t5.getValue().floatValue();
        }

        private static final float c(InterfaceC3928t5<Float> interfaceC3928t5) {
            return interfaceC3928t5.getValue().floatValue();
        }

        public final m a(m mVar, InterfaceC3901q interfaceC3901q, int i11) throws Throwable {
            interfaceC3901q.Y(-1498516085);
            if (C3804c0.m()) {
                C3804c0.q(-1498516085, i11, -1, "androidx.compose.material3.animateTooltip.<anonymous> (Tooltip.kt:1268)");
            }
            h0 h0VarB = C3296f5.b(y3.u.FastSpatial, interfaceC3901q, 6);
            h0 h0VarB2 = C3296f5.b(y3.u.FastEffects, interfaceC3901q, 6);
            g2<Boolean> g2Var = this.f77484a;
            b bVar = new b(h0VarB);
            kotlin.jvm.internal.l lVar = kotlin.jvm.internal.l.f45120a;
            u2<Float, o> u2VarL = o3.L(lVar);
            boolean zBooleanValue = g2Var.p().booleanValue();
            interfaceC3901q.Y(-1553362193);
            if (C3804c0.m()) {
                C3804c0.q(-1553362193, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1275)");
            }
            float f11 = zBooleanValue ? 1.0f : 0.8f;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            Float fValueOf = Float.valueOf(f11);
            boolean zBooleanValue2 = g2Var.x().booleanValue();
            interfaceC3901q.Y(-1553362193);
            if (C3804c0.m()) {
                C3804c0.q(-1553362193, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1275)");
            }
            float f12 = zBooleanValue2 ? 1.0f : 0.8f;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            InterfaceC3928t5 interfaceC3928t5T = r2.t(g2Var, fValueOf, Float.valueOf(f12), bVar.invoke(g2Var.v(), interfaceC3901q, 0), u2VarL, "tooltip transition: scaling", interfaceC3901q, 196608);
            g2<Boolean> g2Var2 = this.f77484a;
            a aVar = new a(h0VarB2);
            u2<Float, o> u2VarL2 = o3.L(lVar);
            boolean zBooleanValue3 = g2Var2.p().booleanValue();
            interfaceC3901q.Y(2073045083);
            if (C3804c0.m()) {
                C3804c0.q(2073045083, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1283)");
            }
            float f13 = zBooleanValue3 ? 1.0f : 0.0f;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            Float fValueOf2 = Float.valueOf(f13);
            boolean zBooleanValue4 = g2Var2.x().booleanValue();
            interfaceC3901q.Y(2073045083);
            if (C3804c0.m()) {
                C3804c0.q(2073045083, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1283)");
            }
            float f14 = zBooleanValue4 ? 1.0f : 0.0f;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            m mVarD = c3.d(mVar, (124895 & 1) != 0 ? 1.0f : b(interfaceC3928t5T), (124895 & 2) != 0 ? 1.0f : b(interfaceC3928t5T), (124895 & 4) == 0 ? c(r2.t(g2Var2, fValueOf2, Float.valueOf(f14), aVar.invoke(g2Var2.v(), interfaceC3901q, 0), u2VarL2, "tooltip transition: alpha", interfaceC3901q, 196608)) : 1.0f, (124895 & 8) != 0 ? 0.0f : 0.0f, (124895 & 16) != 0 ? 0.0f : 0.0f, (124895 & 32) != 0 ? 0.0f : 0.0f, (124895 & 64) != 0 ? 0.0f : 0.0f, (124895 & 128) != 0 ? 0.0f : 0.0f, (124895 & 256) == 0 ? 0.0f : 0.0f, (124895 & 512) != 0 ? 8.0f : 0.0f, (124895 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? m4.INSTANCE.a() : 0L, (124895 & 2048) != 0 ? v4.x3.a() : null, (124895 & 4096) != 0 ? false : false, (124895 & 8192) != 0 ? null : null, (124895 & 16384) != 0 ? v4.e3.a() : 0L, (32768 & 124895) != 0 ? v4.e3.a() : 0L, (124895 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? x2.INSTANCE.a() : 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return mVarD;
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ m invoke(m mVar, InterfaceC3901q interfaceC3901q, Integer num) {
            return a(mVar, interfaceC3901q, num.intValue());
        }
    }

    static {
        float f11 = 4;
        f77463a = i.j(f11);
        float f12 = 24;
        f77464b = i.j(f12);
        float fJ = i.j(f11);
        f77466d = fJ;
        float f13 = 8;
        float fJ2 = i.j(f13);
        f77467e = fJ2;
        f77468f = e3.f(fJ2, fJ);
        float f14 = 16;
        f77469g = i.j(f14);
        f77470h = i.j(28);
        f77471i = i.j(f12);
        f77472j = i.j(f14);
        f77473k = i.j(36);
        f77474l = i.j(f13);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(final kotlin.InterfaceC3274dd r30, o4.m r31, v4.e4 r32, float r33, v4.e4 r34, long r35, long r37, float r39, float r40, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r41, kotlin.InterfaceC3901q r42, final int r43, final int r44) {
        /*
            Method dump skipped, instruction units count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3229ad.g(v3.dd, o4.m, v4.e4, float, v4.e4, long, long, float, float, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(InterfaceC3274dd interfaceC3274dd, m mVar, e4 e4Var, float f11, e4 e4Var2, long j11, long j12, float f12, float f13, p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(interfaceC3274dd, mVar, e4Var, f11, e4Var2, j11, j12, f12, f13, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2371a0 i(InterfaceC3274dd interfaceC3274dd, InterfaceC2461x0 interfaceC2461x0) {
        return interfaceC3274dd.b(interfaceC2461x0);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(final androidx.compose.ui.window.u r20, final z30.q<? super kotlin.InterfaceC3274dd, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r21, final kotlin.InterfaceC3304fd r22, o4.m r23, z30.a<l30.j0> r24, boolean r25, boolean r26, boolean r27, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r28, kotlin.InterfaceC3901q r29, final int r30, final int r31) {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3229ad.j(androidx.compose.ui.window.u, z30.q, v3.fd, o4.m, z30.a, boolean, boolean, boolean, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2371a0 k(InterfaceC3848i2 interfaceC3848i2) {
        return (InterfaceC2371a0) interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(androidx.compose.ui.window.u uVar, q qVar, InterfaceC3304fd interfaceC3304fd, m mVar, z30.a aVar, boolean z11, boolean z12, boolean z13, p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        j(uVar, qVar, interfaceC3304fd, mVar, aVar, z11, z12, z13, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final m m(m mVar, g2<Boolean> g2Var) {
        return k.b(mVar, y1.b() ? new d(g2Var) : y1.a(), new e(g2Var));
    }

    public static final float n(float f11, int i11, u4.g gVar) {
        float fMin;
        float left = gVar.getLeft();
        float right = gVar.getRight();
        float f12 = 2;
        float f13 = (left + right) / f12;
        float f14 = i11;
        if (f11 >= f14) {
            return f13;
        }
        float f15 = f11 / f12;
        if (f13 - f15 < 0.0f) {
            fMin = Math.max(f11 - f14, -left);
        } else {
            if (f13 + f15 <= f14) {
                return f15;
            }
            fMin = Math.min(f11 - right, 0.0f);
        }
        return f13 + fMin;
    }

    public static final h3 o() {
        return f77468f;
    }

    public static final float p() {
        return f77463a;
    }

    public static final float q() {
        return f77464b;
    }

    public static final float r() {
        return f77465c;
    }

    private static final m s(m mVar, final InterfaceC3848i2<k3> interfaceC3848i2, final l6.e eVar, final long j11, final l<? super InterfaceC2461x0, ? extends InterfaceC2371a0> lVar, final androidx.compose.ui.window.u uVar) {
        return C2415l0.a(mVar, new q() { // from class: v3.uc
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C3229ad.t(j11, lVar, eVar, uVar, interfaceC3848i2, (InterfaceC2461x0) obj, (InterfaceC2451u0) obj2, (c) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0150, code lost:
    
        r7 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009a A[PHI: r24 r25
      0x009a: PHI (r24v3 float) = (r24v1 float), (r24v4 float), (r24v4 float), (r24v4 float) binds: [B:30:0x00c5, B:26:0x00b5, B:23:0x00ad, B:18:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x009a: PHI (r25v2 char) = (r25v0 char), (r25v3 char), (r25v3 char), (r25v3 char) binds: [B:30:0x00c5, B:26:0x00b5, B:23:0x00ad, B:18:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.InterfaceC2458w0 t(long r24, z30.l r26, l6.e r27, androidx.compose.ui.window.u r28, kotlin.InterfaceC3848i2 r29, kotlin.InterfaceC2461x0 r30, kotlin.InterfaceC2451u0 r31, l6.c r32) {
        /*
            Method dump skipped, instruction units count: 715
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3229ad.t(long, z30.l, l6.e, androidx.compose.ui.window.u, z3.i2, l5.x0, l5.u0, l6.c):l5.w0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return j0.f45804a;
    }

    public static final InterfaceC3304fd v(boolean z11, boolean z12, c2 c2Var, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            z11 = false;
        }
        if ((i12 & 2) != 0) {
            z12 = false;
        }
        if ((i12 & 4) != 0) {
            c2Var = d0.f82503a.a();
        }
        if (C3804c0.m()) {
            C3804c0.q(-1413230530, i11, -1, "androidx.compose.material3.rememberTooltipState (Tooltip.kt:962)");
        }
        boolean z13 = ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.b(z12)) || (i11 & 48) == 32) | ((((i11 & 896) ^ 384) > 256 && interfaceC3901q.X(c2Var)) || (i11 & 384) == 256);
        Object objE = interfaceC3901q.E();
        if (z13 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new C3319gd(z11, z12, c2Var);
            interfaceC3901q.w(objE);
        }
        C3319gd c3319gd = (C3319gd) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3319gd;
    }
}
