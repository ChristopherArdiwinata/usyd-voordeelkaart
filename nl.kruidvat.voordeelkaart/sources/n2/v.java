package n2;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.e4;
import v4.m3;
import v4.q3;
import x4.Stroke;

/* JADX INFO: compiled from: Border.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0014\u001a\u00020\u0013*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u001b\u001a\u00020\u0013*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010(\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R*\u00104\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010\f\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010A\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, d2 = {"Ln2/v;", "Ln5/m;", "Ln5/a2;", "Ll6/i;", "widthParameter", "Lv4/j1;", "brushParameter", "Lv4/e4;", "shapeParameter", "<init>", "(FLv4/j1;Lv4/e4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ls4/e;", "brush", "Lv4/m3$a;", "outline", "", "fillArea", "", "strokeWidth", "Ls4/l;", "k3", "(Ls4/e;Lv4/j1;Lv4/m3$a;ZF)Ls4/l;", "Lv4/m3$c;", "Lu4/e;", "topLeft", "Lu4/k;", "borderSize", "n3", "(Ls4/e;Lv4/j1;Lv4/m3$c;JJZF)Ls4/l;", "Lu5/i0;", "Ll30/j0;", "s2", "(Lu5/i0;)V", "r", "Z", "D2", "()Z", "shouldAutoInvalidate", "x", "Q", "isImportantForBounds", "Ln2/m;", "y", "Ln2/m;", "borderCache", "value", "A", "F", "getWidth-D9Ej5fM", "()F", "s3", "(F)V", OTUXParamsKeys.OT_UX_WIDTH, "B", "Lv4/j1;", "getBrush", "()Lv4/j1;", "r3", "(Lv4/j1;)V", "C", "Lv4/e4;", "getShape", "()Lv4/e4;", "r2", "(Lv4/e4;)V", "shape", "Ls4/c;", m20.a.f49006c, "Ls4/c;", "drawWithCacheModifierNode", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v extends n5.m implements n5.a2 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private float width;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private v4.j1 brush;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private e4 shape;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final s4.c drawWithCacheModifierNode;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final boolean isImportantForBounds;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private BorderCache borderCache;

    public /* synthetic */ v(float f11, v4.j1 j1Var, e4 e4Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f11, j1Var, e4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x015f  */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, v4.f3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final s4.l k3(s4.e r43, final v4.j1 r44, final v4.m3.a r45, boolean r46, float r47) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.v.k3(s4.e, v4.j1, v4.m3$a, boolean, float):s4.l");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l3(m3.a aVar, v4.j1 j1Var, x4.c cVar) {
        cVar.q2();
        x4.f.F1(cVar, aVar.getPath(), j1Var, 0.0f, null, null, 0, 60, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m3(u4.g gVar, kotlin.jvm.internal.n0 n0Var, long j11, v4.s1 s1Var, x4.c cVar) {
        cVar.q2();
        float left = gVar.getLeft();
        float top = gVar.getTop();
        cVar.getDrawContext().getTransform().d(left, top);
        try {
            x4.f.q1(cVar, (v4.f3) n0Var.f45123a, 0L, j11, 0L, 0L, 0.0f, null, s1Var, 0, 0, 890, null);
            cVar.getDrawContext().getTransform().d(-left, -top);
            return l30.j0.f45804a;
        } catch (Throwable th2) {
            cVar.getDrawContext().getTransform().d(-left, -top);
            throw th2;
        }
    }

    private final s4.l n3(s4.e eVar, final v4.j1 j1Var, m3.c cVar, final long j11, final long j12, final boolean z11, final float f11) {
        if (u4.j.e(cVar.getRoundRect())) {
            final long topLeftCornerRadius = cVar.getRoundRect().getTopLeftCornerRadius();
            final float f12 = f11 / 2;
            final Stroke stroke = new Stroke(f11, 0.0f, 0, 0, null, 30, null);
            return eVar.h(new z30.l() { // from class: n2.r
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return v.o3(z11, j1Var, topLeftCornerRadius, f12, f11, j11, j12, stroke, (x4.c) obj);
                }
            });
        }
        if (this.borderCache == null) {
            this.borderCache = new BorderCache(null, null, null, null, 15, null);
        }
        BorderCache borderCache = this.borderCache;
        kotlin.jvm.internal.s.f(borderCache);
        final q3 q3VarL = p.l(borderCache.g(), cVar.getRoundRect(), f11, z11);
        return eVar.h(new z30.l() { // from class: n2.s
            @Override // z30.l
            public final Object invoke(Object obj) {
                return v.p3(q3VarL, j1Var, (x4.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o3(boolean z11, v4.j1 j1Var, long j11, float f11, float f12, long j12, long j13, Stroke stroke, x4.c cVar) {
        cVar.q2();
        if (z11) {
            x4.f.T0(cVar, j1Var, 0L, 0L, j11, 0.0f, null, null, 0, 246, null);
        } else if (Float.intBitsToFloat((int) (j11 >> 32)) < f11) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.a() >> 32)) - f12;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cVar.a() & 4294967295L)) - f12;
            int iA = v4.q1.INSTANCE.a();
            x4.d drawContext = cVar.getDrawContext();
            long jA = drawContext.a();
            drawContext.e().q();
            try {
                drawContext.getTransform().c(f12, f12, fIntBitsToFloat, fIntBitsToFloat2, iA);
                x4.f.T0(cVar, j1Var, 0L, 0L, j11, 0.0f, null, null, 0, 246, null);
            } finally {
                drawContext.e().n();
                drawContext.g(jA);
            }
        } else {
            x4.f.T0(cVar, j1Var, j12, j13, p.q(j11, f11), 0.0f, stroke, null, 0, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p3(q3 q3Var, v4.j1 j1Var, x4.c cVar) {
        cVar.q2();
        x4.f.F1(cVar, q3Var, j1Var, 0.0f, null, null, 0, 60, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s4.l q3(v vVar, s4.e eVar) {
        if (eVar.O1(vVar.width) < 0.0f || u4.k.h(eVar.a()) <= 0.0f) {
            return p.m(eVar);
        }
        float f11 = 2;
        float fMin = Math.min(l6.i.l(vVar.width, l6.i.INSTANCE.a()) ? 1.0f : (float) Math.ceil(eVar.O1(vVar.width)), (float) Math.ceil(u4.k.h(eVar.a()) / f11));
        float f12 = fMin / f11;
        long jE = u4.e.e((((long) Float.floatToRawIntBits(f12)) & 4294967295L) | (((long) Float.floatToRawIntBits(f12)) << 32));
        long jD = u4.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar.a() & 4294967295L)) - fMin)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar.a() >> 32)) - fMin)) << 32));
        boolean z11 = f11 * fMin > u4.k.h(eVar.a());
        v4.m3 m3VarA = vVar.shape.a(eVar.a(), eVar.getLayoutDirection(), eVar);
        if (m3VarA instanceof m3.a) {
            return vVar.k3(eVar, vVar.brush, (m3.a) m3VarA, z11, fMin);
        }
        if (m3VarA instanceof m3.c) {
            return vVar.n3(eVar, vVar.brush, (m3.c) m3VarA, jE, jD, z11, fMin);
        }
        if (m3VarA instanceof m3.b) {
            return p.o(eVar, vVar.brush, jE, jD, z11, fMin);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // n5.a2
    /* JADX INFO: renamed from: Q, reason: from getter */
    public boolean getIsImportantForBounds() {
        return this.isImportantForBounds;
    }

    public final void r2(e4 e4Var) {
        if (kotlin.jvm.internal.s.e(this.shape, e4Var)) {
            return;
        }
        this.shape = e4Var;
        this.drawWithCacheModifierNode.i1();
        n5.b2.b(this);
    }

    public final void r3(v4.j1 j1Var) {
        if (kotlin.jvm.internal.s.e(this.brush, j1Var)) {
            return;
        }
        this.brush = j1Var;
        this.drawWithCacheModifierNode.i1();
    }

    @Override // n5.a2
    public void s2(u5.i0 i0Var) {
        u5.g0.t0(i0Var, this.shape);
    }

    public final void s3(float f11) {
        if (l6.i.l(this.width, f11)) {
            return;
        }
        this.width = f11;
        this.drawWithCacheModifierNode.i1();
    }

    private v(float f11, v4.j1 j1Var, e4 e4Var) {
        this.width = f11;
        this.brush = j1Var;
        this.shape = e4Var;
        this.drawWithCacheModifierNode = (s4.c) Z2(s4.k.a(new z30.l() { // from class: n2.q
            @Override // z30.l
            public final Object invoke(Object obj) {
                return v.q3(this.f50750a, (s4.e) obj);
            }
        }));
    }
}
