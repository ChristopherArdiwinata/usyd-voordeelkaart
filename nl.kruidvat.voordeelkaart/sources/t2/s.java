package t2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import o4.e;
import t2.s;

/* JADX INFO: compiled from: Box.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\t\u0010\n\u001aC\u0010\u0016\u001a\u00020\u0015*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\" \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\" \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001d\"\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\"\u001a\u0010&\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010%\"\u001a\u0010*\u001a\u0004\u0018\u00010'*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)\"\u0018\u0010-\u001a\u00020\u0000*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"", "propagate", "Lf2/t0;", "Lo4/e;", "Ll5/v0;", "f", "(Z)Lf2/t0;", "alignment", "propagateMinConstraints", "i", "(Lo4/e;Z)Ll5/v0;", "Ll5/s1$a;", "Ll5/s1;", "placeable", "Ll5/u0;", "measurable", "Ll6/u;", "layoutDirection", "", "boxWidth", "boxHeight", "Ll30/j0;", "j", "(Ll5/s1$a;Ll5/s1;Ll5/u0;Ll6/u;IILo4/e;)V", "Lo4/m;", "modifier", "b", "(Lo4/m;Lz3/q;I)V", "a", "Lf2/t0;", "Cache1", "Cache2", "c", "Ll5/v0;", "DefaultBoxMeasurePolicy", "d", "getEmptyBoxMeasurePolicy", "()Ll5/v0;", "EmptyBoxMeasurePolicy", "Lt2/p;", "g", "(Ll5/u0;)Lt2/p;", "boxChildDataNode", "h", "(Ll5/u0;)Z", "matchesParentSize", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f2.t0<o4.e, InterfaceC2455v0> f70776a = f(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f2.t0<o4.e, InterfaceC2455v0> f70777b = f(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final InterfaceC2455v0 f70778c = new w(o4.e.INSTANCE.o(), false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final InterfaceC2455v0 f70779d = a.f70780a;

    /* JADX INFO: compiled from: Box.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f70780a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 c(AbstractC2444s1.a aVar) {
            return l30.j0.f45804a;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.c.n(j11), l6.c.m(j11), null, new z30.l() { // from class: t2.r
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return s.a.c((AbstractC2444s1.a) obj);
                }
            }, 4, null);
        }
    }

    public static final void b(final o4.m mVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-211209833);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-211209833, i12, -1, "androidx.compose.foundation.layout.Box (Box.kt:232)");
            }
            InterfaceC2455v0 interfaceC2455v0 = f70779d;
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: t2.q
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s.c(mVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(o4.m mVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        b(mVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    private static final f2.t0<o4.e, InterfaceC2455v0> f(boolean z11) {
        f2.t0<o4.e, InterfaceC2455v0> t0Var = new f2.t0<>(9);
        e.Companion companion = o4.e.INSTANCE;
        t0Var.x(companion.o(), new w(companion.o(), z11));
        t0Var.x(companion.m(), new w(companion.m(), z11));
        t0Var.x(companion.n(), new w(companion.n(), z11));
        t0Var.x(companion.h(), new w(companion.h(), z11));
        t0Var.x(companion.e(), new w(companion.e(), z11));
        t0Var.x(companion.f(), new w(companion.f(), z11));
        t0Var.x(companion.d(), new w(companion.d(), z11));
        t0Var.x(companion.b(), new w(companion.b(), z11));
        t0Var.x(companion.c(), new w(companion.c(), z11));
        return t0Var;
    }

    private static final p g(InterfaceC2451u0 interfaceC2451u0) {
        Object objE = interfaceC2451u0.getParentData();
        if (objE instanceof p) {
            return (p) objE;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(InterfaceC2451u0 interfaceC2451u0) {
        p pVarG = g(interfaceC2451u0);
        if (pVarG != null) {
            return pVarG.getMatchParentSize();
        }
        return false;
    }

    public static final InterfaceC2455v0 i(o4.e eVar, boolean z11) {
        InterfaceC2455v0 interfaceC2455v0E = (z11 ? f70776a : f70777b).e(eVar);
        return interfaceC2455v0E == null ? new w(eVar, z11) : interfaceC2455v0E;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(AbstractC2444s1.a aVar, AbstractC2444s1 abstractC2444s1, InterfaceC2451u0 interfaceC2451u0, l6.u uVar, int i11, int i12, o4.e eVar) {
        o4.e alignment;
        p pVarG = g(interfaceC2451u0);
        AbstractC2444s1.a.G(aVar, abstractC2444s1, ((pVarG == null || (alignment = pVarG.getAlignment()) == null) ? eVar : alignment).a(l6.s.c((((long) abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32) | (((long) abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L)), l6.s.c((((long) i12) & 4294967295L) | (((long) i11) << 32)), uVar), 0.0f, 2, null);
    }
}
