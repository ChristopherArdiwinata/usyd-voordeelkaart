package kotlin;

import android.util.Log;
import com.adyen.threeds2.R;
import f2.n;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.C2387e0;
import kotlin.InterfaceC2451u0;
import kotlin.Metadata;
import l6.c;
import l6.t;
import l6.u;
import t6.d;
import t6.h;
import w6.e;
import w6.f;
import w6.m;
import x6.b;

/* JADX INFO: renamed from: o6.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Measurer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JO\u0010\u0013\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u0018*\b\u0012\u0004\u0012\u00020\t0\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0018H\u0016¢\u0006\u0004\b$\u0010%JR\u00102\u001a\u0002012\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020.0-2\u0006\u00100\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0018H\u0000¢\u0006\u0004\b4\u0010%J\u001a\u00105\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0004ø\u0001\u0000¢\u0006\u0004\b5\u00106J3\u00108\u001a\u00020\u0018*\u0002072\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0018H\u0016¢\u0006\u0004\b:\u0010%R\u0016\u0010=\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010<R\u001a\u0010B\u001a\u00020>8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\"\u0010?\u001a\u0004\b@\u0010AR.\u0010H\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020.0-8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b5\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR&\u0010I\u001a\u0014\u0012\u0004\u0012\u00020;\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00150-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010CR&\u0010L\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020J0-8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0019\u0010C\u001a\u0004\bK\u0010ER\u001a\u0010Q\u001a\u00020M8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b \u0010N\u001a\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010RR\u0014\u0010T\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010RR\"\u0010[\u001a\u00020U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010Z\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\\"}, d2 = {"Lo6/z;", "Lx6/b$b;", "Lo6/s;", "Ll6/e;", "density", "<init>", "(Ll6/e;)V", "Lw6/e$b;", "dimensionBehaviour", "", "dimension", "matchConstraintDefaultDimension", "measureStrategy", "", "otherDimensionResolved", "currentDimensionResolved", "rootMaxConstraint", "", "outConstraints", "g", "(Lw6/e$b;IIIZZI[I)Z", "", "Lx6/b$a;", "measure", "Ll30/j0;", "e", "([Ljava/lang/Integer;Lx6/b$a;)V", "Lw6/e;", "constraintWidget", "Ll6/c;", "constraints", "Lf2/n;", "f", "(Lw6/e;J)J", "b", "(Lw6/e;Lx6/b$a;)V", "d", "()V", "Ll6/u;", "layoutDirection", "Lo6/o;", "constraintSet", "", "Ll5/u0;", "measurables", "", "Ll5/s1;", "placeableMap", "optimizationLevel", "Ll6/s;", "i", "(JLl6/u;Lo6/o;Ljava/util/List;Ljava/util/Map;I)J", "j", "c", "(J)V", "Ll5/s1$a;", "h", "(Ll5/s1$a;Ljava/util/List;Ljava/util/Map;)V", "a", "", "Ljava/lang/String;", "computedLayoutResult", "Lw6/f;", "Lw6/f;", "getRoot", "()Lw6/f;", "root", "Ljava/util/Map;", "getPlaceables", "()Ljava/util/Map;", "setPlaceables", "(Ljava/util/Map;)V", "placeables", "lastMeasures", "Lt6/h;", "getFrameCache", "frameCache", "Lo6/c0;", "Lo6/c0;", "getState", "()Lo6/c0;", "state", "[I", "widthConstraintsHolder", "heightConstraintsHolder", "", "F", "getForcedScaleFactor", "()F", "setForcedScaleFactor", "(F)V", "forcedScaleFactor", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class C2512z implements b.InterfaceC1273b, InterfaceC2505s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String computedLayoutResult = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f root;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Map<InterfaceC2451u0, AbstractC2444s1> placeables;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Map<String, Integer[]> lastMeasures;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Map<String, h> frameCache;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final C2486c0 state;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int[] widthConstraintsHolder;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int[] heightConstraintsHolder;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private float forcedScaleFactor;

    /* JADX INFO: renamed from: o6.z$a */
    /* JADX INFO: compiled from: Measurer.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56802a;

        static {
            int[] iArr = new int[e.b.values().length];
            try {
                iArr[e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.b.MATCH_CONSTRAINT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.b.MATCH_PARENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f56802a = iArr;
        }
    }

    public C2512z(l6.e eVar) {
        f fVar = new f(0, 0);
        fVar.e2(this);
        this.root = fVar;
        this.placeables = new LinkedHashMap();
        this.lastMeasures = new LinkedHashMap();
        this.frameCache = new LinkedHashMap();
        this.state = new C2486c0(eVar);
        this.widthConstraintsHolder = new int[2];
        this.heightConstraintsHolder = new int[2];
        this.forcedScaleFactor = Float.NaN;
    }

    private final void e(Integer[] numArr, b.a aVar) {
        numArr[0] = Integer.valueOf(aVar.f86041e);
        numArr[1] = Integer.valueOf(aVar.f86042f);
        numArr[2] = Integer.valueOf(aVar.f86043g);
    }

    private final long f(e constraintWidget, long constraints) {
        Object objU = constraintWidget.u();
        String str = constraintWidget.f83103o;
        int i11 = 0;
        if (constraintWidget instanceof m) {
            int i12 = c.j(constraints) ? 1073741824 : c.h(constraints) ? Integer.MIN_VALUE : 0;
            if (c.i(constraints)) {
                i11 = 1073741824;
            } else if (c.g(constraints)) {
                i11 = Integer.MIN_VALUE;
            }
            m mVar = (m) constraintWidget;
            mVar.J1(i12, c.l(constraints), i11, c.k(constraints));
            return n.b(mVar.E1(), mVar.D1());
        }
        if (objU instanceof InterfaceC2451u0) {
            AbstractC2444s1 abstractC2444s1N0 = ((InterfaceC2451u0) objU).n0(constraints);
            this.placeables.put((InterfaceC2451u0) objU, abstractC2444s1N0);
            return n.b(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
        }
        Log.w("CCL", "Nothing to measure for widget: " + str);
        return n.b(0, 0);
    }

    private final boolean g(e.b dimensionBehaviour, int dimension, int matchConstraintDefaultDimension, int measureStrategy, boolean otherDimensionResolved, boolean currentDimensionResolved, int rootMaxConstraint, int[] outConstraints) {
        int i11 = a.f56802a[dimensionBehaviour.ordinal()];
        if (i11 == 1) {
            outConstraints[0] = dimension;
            outConstraints[1] = dimension;
            return false;
        }
        if (i11 == 2) {
            outConstraints[0] = 0;
            outConstraints[1] = rootMaxConstraint;
            return true;
        }
        if (i11 == 3) {
            boolean z11 = currentDimensionResolved || ((measureStrategy == b.a.f86035l || measureStrategy == b.a.f86036m) && (measureStrategy == b.a.f86036m || matchConstraintDefaultDimension != 1 || otherDimensionResolved));
            outConstraints[0] = z11 ? dimension : 0;
            if (!z11) {
                dimension = rootMaxConstraint;
            }
            outConstraints[1] = dimension;
            return !z11;
        }
        if (i11 == 4) {
            outConstraints[0] = rootMaxConstraint;
            outConstraints[1] = rootMaxConstraint;
            return false;
        }
        throw new IllegalStateException((dimensionBehaviour + " is not supported").toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    @Override // x6.b.InterfaceC1273b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(w6.e r18, x6.b.a r19) {
        /*
            Method dump skipped, instruction units count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2512z.b(w6.e, x6.b$a):void");
    }

    protected final void c(long constraints) {
        this.root.r1(c.l(constraints));
        this.root.S0(c.k(constraints));
        this.forcedScaleFactor = Float.NaN;
    }

    public void d() {
        e eVar;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{ ");
        sb2.append("  root: {");
        sb2.append("interpolated: { left:  0,");
        sb2.append("  top:  0,");
        sb2.append("  right:   " + this.root.a0() + " ,");
        sb2.append("  bottom:  " + this.root.z() + " ,");
        sb2.append(" } }");
        for (e eVar2 : this.root.z1()) {
            Object objU = eVar2.u();
            if (objU instanceof InterfaceC2451u0) {
                h hVar = null;
                if (eVar2.f83103o == null) {
                    InterfaceC2451u0 interfaceC2451u0 = (InterfaceC2451u0) objU;
                    Object objA = C2387e0.a(interfaceC2451u0);
                    if (objA == null) {
                        objA = C2499m.a(interfaceC2451u0);
                    }
                    eVar2.f83103o = objA != null ? objA.toString() : null;
                }
                h hVar2 = this.frameCache.get(C2482a0.a((InterfaceC2451u0) objU));
                if (hVar2 != null && (eVar = hVar2.f71268a) != null) {
                    hVar = eVar.f83101n;
                }
                if (hVar != null) {
                    sb2.append(' ' + eVar2.f83103o + ": {");
                    sb2.append(" interpolated : ");
                    hVar.d(sb2, true);
                    sb2.append("}, ");
                }
            } else if (eVar2 instanceof w6.h) {
                sb2.append(' ' + eVar2.f83103o + ": {");
                w6.h hVar3 = (w6.h) eVar2;
                if (hVar3.z1() == 0) {
                    sb2.append(" type: 'hGuideline', ");
                } else {
                    sb2.append(" type: 'vGuideline', ");
                }
                sb2.append(" interpolated: ");
                sb2.append(" { left: " + hVar3.b0() + ", top: " + hVar3.c0() + ", right: " + (hVar3.b0() + hVar3.a0()) + ", bottom: " + (hVar3.c0() + hVar3.z()) + " }");
                sb2.append("}, ");
            }
        }
        sb2.append(" }");
        this.computedLayoutResult = sb2.toString();
    }

    public final void h(AbstractC2444s1.a aVar, List<? extends InterfaceC2451u0> list, Map<InterfaceC2451u0, AbstractC2444s1> map) {
        AbstractC2444s1 abstractC2444s1;
        AbstractC2444s1.a aVar2;
        this.placeables = map;
        int i11 = 0;
        if (this.frameCache.isEmpty()) {
            ArrayList<e> arrayListZ1 = this.root.z1();
            int size = arrayListZ1.size();
            for (int i12 = 0; i12 < size; i12++) {
                e eVar = arrayListZ1.get(i12);
                Object objU = eVar.u();
                if (objU instanceof InterfaceC2451u0) {
                    this.frameCache.put(C2482a0.a((InterfaceC2451u0) objU), new h(eVar.f83101n.i()));
                }
            }
        }
        int size2 = list.size();
        while (i11 < size2) {
            InterfaceC2451u0 interfaceC2451u0 = list.get(i11);
            h hVar = this.frameCache.get(C2482a0.a(interfaceC2451u0));
            if (hVar == null || (abstractC2444s1 = this.placeables.get(interfaceC2451u0)) == null) {
                aVar2 = aVar;
            } else {
                aVar2 = aVar;
                C2496j.d(aVar2, abstractC2444s1, hVar, 0L, 4, null);
            }
            i11++;
            aVar = aVar2;
        }
        if (EnumC2510x.BOUNDS == null) {
            d();
        }
    }

    public final long i(long constraints, u layoutDirection, InterfaceC2501o constraintSet, List<? extends InterfaceC2451u0> measurables, Map<InterfaceC2451u0, AbstractC2444s1> placeableMap, int optimizationLevel) {
        this.placeables = placeableMap;
        if (measurables.isEmpty()) {
            return t.a(c.n(constraints), c.m(constraints));
        }
        this.state.C(c.j(constraints) ? d.b(c.l(constraints)) : d.h().n(c.n(constraints)));
        this.state.m(c.i(constraints) ? d.b(c.k(constraints)) : d.h().n(c.m(constraints)));
        this.state.f71262f.E().a(this.state, this.root, 0);
        this.state.f71262f.C().a(this.state, this.root, 1);
        this.state.G(constraints);
        this.state.x(layoutDirection == u.Rtl);
        j();
        if (constraintSet.a(measurables)) {
            this.state.u();
            constraintSet.b(this.state, measurables);
            C2496j.a(this.state, measurables);
            this.state.a(this.root);
        } else {
            C2496j.a(this.state, measurables);
        }
        c(constraints);
        this.root.j2();
        this.root.f2(optimizationLevel);
        f fVar = this.root;
        fVar.a2(fVar.S1(), 0, 0, 0, 0, 0, 0, 0, 0);
        return t.a(this.root.a0(), this.root.z());
    }

    public final void j() {
        this.placeables.clear();
        this.lastMeasures.clear();
        this.frameCache.clear();
    }

    @Override // x6.b.InterfaceC1273b
    public void a() {
    }
}
