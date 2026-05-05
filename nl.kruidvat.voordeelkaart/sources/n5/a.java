package n5;

import com.adyen.threeds2.R;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC2370a;
import kotlin.C2374b;
import kotlin.C2434q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LayoutNodeAlignmentLines.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\b*\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H$¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0017\u0010\u0010J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0010J\u001b\u0010\u001b\u001a\u00020\u0019*\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H$¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010(\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010+\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\"\u0010.\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010#\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\"\u00102\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010#\u001a\u0004\b0\u0010%\"\u0004\b1\u0010'R\"\u00105\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010#\u001a\u0004\b3\u0010%\"\u0004\b4\u0010'R\"\u00108\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010#\u001a\u0004\b6\u0010%\"\u0004\b7\u0010'R\u0018\u00109\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR \u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010;R\u0014\u0010>\u001a\u00020!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u0010%R\u0014\u0010@\u001a\u00020!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010%R$\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0011*\u00020\n8$X¤\u0004¢\u0006\u0006\u001a\u0004\b/\u0010A\u0082\u0001\u0002CD¨\u0006E"}, d2 = {"Ln5/a;", "", "Ln5/b;", "alignmentLinesOwner", "<init>", "(Ln5/b;)V", "Ll5/a;", "alignmentLine", "", "initialPosition", "Ln5/f1;", "initialCoordinator", "Ll30/j0;", "c", "(Ll5/a;ILn5/f1;)V", "o", "()V", "", "h", "()Ljava/util/Map;", "i", "(Ln5/f1;Ll5/a;)I", "n", "p", "m", "Lu4/e;", "position", "d", "(Ln5/f1;J)J", "a", "Ln5/b;", "f", "()Ln5/b;", "", "b", "Z", "g", "()Z", "setDirty$ui", "(Z)V", "dirty", "getUsedDuringParentMeasurement$ui", "u", "usedDuringParentMeasurement", "l", "t", "usedDuringParentLayout", "e", "getPreviousUsedDuringParentLayout$ui", "q", "previousUsedDuringParentLayout", "getUsedByModifierMeasurement$ui", "s", "usedByModifierMeasurement", "getUsedByModifierLayout$ui", "r", "usedByModifierLayout", "queryOwner", "", "Ljava/util/Map;", "alignmentLineMap", "j", "queried", "k", "required", "(Ln5/f1;)Ljava/util/Map;", "alignmentLinesMap", "Ln5/k0;", "Ln5/r0;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b alignmentLinesOwner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean dirty;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean usedDuringParentMeasurement;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean usedDuringParentLayout;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean previousUsedDuringParentLayout;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean usedByModifierMeasurement;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean usedByModifierLayout;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private b queryOwner;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Map<AbstractC2370a, Integer> alignmentLineMap;

    /* JADX INFO: renamed from: n5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LayoutNodeAlignmentLines.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/b;", "childOwner", "Ll30/j0;", "a", "(Ln5/b;)V"}, k = 3, mv = {2, 0, 0})
    static final class C0772a extends kotlin.jvm.internal.u implements z30.l<b, l30.j0> {
        C0772a() {
            super(1);
        }

        public final void a(b bVar) {
            if (bVar.getPlaceOrder() == Integer.MAX_VALUE) {
                return;
            }
            if (bVar.getAlignmentLines().getDirty()) {
                bVar.S();
            }
            Map map = bVar.getAlignmentLines().alignmentLineMap;
            a aVar = a.this;
            for (Map.Entry entry : map.entrySet()) {
                aVar.c((AbstractC2370a) entry.getKey(), ((Number) entry.getValue()).intValue(), bVar.d0());
            }
            f1 wrappedBy = bVar.d0().getWrappedBy();
            kotlin.jvm.internal.s.f(wrappedBy);
            while (!kotlin.jvm.internal.s.e(wrappedBy, a.this.getAlignmentLinesOwner().d0())) {
                Set<AbstractC2370a> setKeySet = a.this.e(wrappedBy).keySet();
                a aVar2 = a.this;
                for (AbstractC2370a abstractC2370a : setKeySet) {
                    aVar2.c(abstractC2370a, aVar2.i(wrappedBy, abstractC2370a), wrappedBy);
                }
                wrappedBy = wrappedBy.getWrappedBy();
                kotlin.jvm.internal.s.f(wrappedBy);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(b bVar) {
            a(bVar);
            return l30.j0.f45804a;
        }
    }

    public /* synthetic */ a(b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(AbstractC2370a alignmentLine, int initialPosition, f1 initialCoordinator) {
        float f11 = initialPosition;
        long jE = u4.e.e((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
        while (true) {
            jE = d(initialCoordinator, jE);
            initialCoordinator = initialCoordinator.getWrappedBy();
            kotlin.jvm.internal.s.f(initialCoordinator);
            if (kotlin.jvm.internal.s.e(initialCoordinator, this.alignmentLinesOwner.d0())) {
                break;
            } else if (e(initialCoordinator).containsKey(alignmentLine)) {
                float fI = i(initialCoordinator, alignmentLine);
                jE = u4.e.e((((long) Float.floatToRawIntBits(fI)) << 32) | (((long) Float.floatToRawIntBits(fI)) & 4294967295L));
            }
        }
        int iRound = Math.round(alignmentLine instanceof C2434q ? Float.intBitsToFloat((int) (jE & 4294967295L)) : Float.intBitsToFloat((int) (jE >> 32)));
        Map<AbstractC2370a, Integer> map = this.alignmentLineMap;
        if (map.containsKey(alignmentLine)) {
            iRound = C2374b.c(alignmentLine, ((Number) kotlin.collections.r0.j(this.alignmentLineMap, alignmentLine)).intValue(), iRound);
        }
        map.put(alignmentLine, Integer.valueOf(iRound));
    }

    protected abstract long d(f1 f1Var, long j11);

    protected abstract Map<AbstractC2370a, Integer> e(f1 f1Var);

    /* JADX INFO: renamed from: f, reason: from getter */
    public final b getAlignmentLinesOwner() {
        return this.alignmentLinesOwner;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getDirty() {
        return this.dirty;
    }

    public final Map<AbstractC2370a, Integer> h() {
        return this.alignmentLineMap;
    }

    protected abstract int i(f1 f1Var, AbstractC2370a abstractC2370a);

    public final boolean j() {
        return this.usedDuringParentMeasurement || this.previousUsedDuringParentLayout || this.usedByModifierMeasurement || this.usedByModifierLayout;
    }

    public final boolean k() {
        o();
        return this.queryOwner != null;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getUsedDuringParentLayout() {
        return this.usedDuringParentLayout;
    }

    public final void m() {
        this.dirty = true;
        b bVarF = this.alignmentLinesOwner.F();
        if (bVarF == null) {
            return;
        }
        if (this.usedDuringParentMeasurement) {
            bVarF.v0();
        } else if (this.previousUsedDuringParentLayout || this.usedDuringParentLayout) {
            bVarF.requestLayout();
        }
        if (this.usedByModifierMeasurement) {
            this.alignmentLinesOwner.v0();
        }
        if (this.usedByModifierLayout) {
            this.alignmentLinesOwner.requestLayout();
        }
        bVarF.getAlignmentLines().m();
    }

    public final void n() {
        this.alignmentLineMap.clear();
        this.alignmentLinesOwner.V(new C0772a());
        this.alignmentLineMap.putAll(e(this.alignmentLinesOwner.d0()));
        this.dirty = false;
    }

    public final void o() {
        b bVar;
        a aVarL;
        a aVarL2;
        if (j()) {
            bVar = this.alignmentLinesOwner;
        } else {
            b bVarF = this.alignmentLinesOwner.F();
            if (bVarF == null) {
                return;
            }
            bVar = bVarF.getAlignmentLines().queryOwner;
            if (bVar == null || !bVar.getAlignmentLines().j()) {
                b bVar2 = this.queryOwner;
                if (bVar2 == null || bVar2.getAlignmentLines().j()) {
                    return;
                }
                b bVarF2 = bVar2.F();
                if (bVarF2 != null && (aVarL2 = bVarF2.getAlignmentLines()) != null) {
                    aVarL2.o();
                }
                b bVarF3 = bVar2.F();
                bVar = (bVarF3 == null || (aVarL = bVarF3.getAlignmentLines()) == null) ? null : aVarL.queryOwner;
            }
        }
        this.queryOwner = bVar;
    }

    public final void p() {
        this.dirty = true;
        this.usedDuringParentMeasurement = false;
        this.previousUsedDuringParentLayout = false;
        this.usedDuringParentLayout = false;
        this.usedByModifierMeasurement = false;
        this.usedByModifierLayout = false;
        this.queryOwner = null;
    }

    public final void q(boolean z11) {
        this.previousUsedDuringParentLayout = z11;
    }

    public final void r(boolean z11) {
        this.usedByModifierLayout = z11;
    }

    public final void s(boolean z11) {
        this.usedByModifierMeasurement = z11;
    }

    public final void t(boolean z11) {
        this.usedDuringParentLayout = z11;
    }

    public final void u(boolean z11) {
        this.usedDuringParentMeasurement = z11;
    }

    private a(b bVar) {
        this.alignmentLinesOwner = bVar;
        this.dirty = true;
        this.alignmentLineMap = new HashMap();
    }
}
