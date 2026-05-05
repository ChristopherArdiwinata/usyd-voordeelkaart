package yb;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.AbstractC2444s1;
import kotlin.C2393f2;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import l30.j0;
import n5.a2;
import n5.e0;
import n5.t;
import o4.m;
import u5.g0;
import u5.i0;
import v4.s1;

/* JADX INFO: compiled from: ContentPainterModifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0006\b!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BE\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u0018J#\u0010 \u001a\u00020\u001f*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b \u0010!J#\u0010&\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J#\u0010(\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b(\u0010'J#\u0010*\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010)\u001a\u00020$H\u0016¢\u0006\u0004\b*\u0010'J#\u0010+\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010)\u001a\u00020$H\u0016¢\u0006\u0004\b+\u0010'J\u0013\u0010.\u001a\u00020-*\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\u00020-*\u000200H\u0016¢\u0006\u0004\b1\u00102R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020]8&X¦\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0014\u0010b\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010N¨\u0006c"}, d2 = {"Lyb/b;", "Lo4/m$c;", "Ln5/t;", "Ln5/e0;", "Ln5/a2;", "Lo4/e;", "alignment", "Ll5/l;", "contentScale", "", "alpha", "Lv4/s1;", "colorFilter", "", "clipToBounds", "", "contentDescription", "Lxb/j;", "constraintSizeResolver", "<init>", "(Lo4/e;Ll5/l;FLv4/s1;ZLjava/lang/String;Lxb/j;)V", "Lu4/k;", "dstSize", "a3", "(J)J", "Ll6/c;", "constraints", "f3", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "Ll5/w;", "Ll5/v;", "", OTUXParamsKeys.OT_UX_HEIGHT, "v", "(Ll5/w;Ll5/v;I)I", "M", OTUXParamsKeys.OT_UX_WIDTH, "G", "C", "Lx4/c;", "Ll30/j0;", "l", "(Lx4/c;)V", "Lu5/i0;", "s2", "(Lu5/i0;)V", "p", "Lo4/e;", "getAlignment", "()Lo4/e;", "g3", "(Lo4/e;)V", "q", "Ll5/l;", "getContentScale", "()Ll5/l;", "k3", "(Ll5/l;)V", "r", "F", "getAlpha", "()F", "g", "(F)V", "x", "Lv4/s1;", "getColorFilter", "()Lv4/s1;", "f", "(Lv4/s1;)V", "y", "Z", "getClipToBounds", "()Z", "h3", "(Z)V", "A", "Ljava/lang/String;", "c3", "()Ljava/lang/String;", "j3", "(Ljava/lang/String;)V", "B", "Lxb/j;", "b3", "()Lxb/j;", "i3", "(Lxb/j;)V", "Lz4/c;", "d3", "()Lz4/c;", "painter", "D2", "shouldAutoInvalidate", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b extends m.c implements t, e0, a2 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private String contentDescription;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private xb.j constraintSizeResolver;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private o4.e alignment;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2414l contentScale;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private s1 colorFilter;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean clipToBounds;

    public b(o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, boolean z11, String str, xb.j jVar) {
        this.alignment = eVar;
        this.contentScale = interfaceC2414l;
        this.alpha = f11;
        this.colorFilter = s1Var;
        this.clipToBounds = z11;
        this.contentDescription = str;
        this.constraintSizeResolver = jVar;
    }

    private final long a3(long dstSize) {
        if (u4.k.k(dstSize)) {
            return u4.k.INSTANCE.b();
        }
        long intrinsicSize = d3().getIntrinsicSize();
        if (intrinsicSize == 9205357640488583168L) {
            return dstSize;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (intrinsicSize >> 32));
        if (Math.abs(fIntBitsToFloat) > Float.MAX_VALUE) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (dstSize >> 32));
        }
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (intrinsicSize & 4294967295L));
        if (Math.abs(fIntBitsToFloat2) > Float.MAX_VALUE) {
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (dstSize & 4294967295L));
        }
        long jD = u4.k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32));
        long jA = this.contentScale.a(jD, dstSize);
        return (Math.abs(Float.intBitsToFloat((int) (jA >> 32))) > Float.MAX_VALUE || Math.abs(Float.intBitsToFloat((int) (4294967295L & jA))) > Float.MAX_VALUE) ? dstSize : C2393f2.b(jA, jD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e3(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.M(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return j0.f45804a;
    }

    private final long f3(long constraints) {
        float fD;
        int iM;
        float fC;
        boolean zJ = l6.c.j(constraints);
        boolean zI = l6.c.i(constraints);
        if (zJ && zI) {
            return constraints;
        }
        z4.c cVarD3 = d3();
        boolean z11 = l6.c.h(constraints) && l6.c.g(constraints);
        long intrinsicSize = cVarD3.getIntrinsicSize();
        if (intrinsicSize == 9205357640488583168L) {
            return z11 ? ((cVarD3 instanceof xb.e) && ((xb.e) cVarD3).x().getValue().getPainter() == null) ? constraints : l6.c.d(constraints, l6.c.l(constraints), 0, l6.c.k(constraints), 0, 10, null) : constraints;
        }
        if (z11 && (zJ || zI)) {
            fD = l6.c.l(constraints);
            iM = l6.c.k(constraints);
        } else {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (intrinsicSize >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (intrinsicSize & 4294967295L));
            fD = Math.abs(fIntBitsToFloat) <= Float.MAX_VALUE ? o.d(constraints, fIntBitsToFloat) : l6.c.n(constraints);
            if (Math.abs(fIntBitsToFloat2) <= Float.MAX_VALUE) {
                fC = o.c(constraints, fIntBitsToFloat2);
                long jA3 = a3(u4.k.d((((long) Float.floatToRawIntBits(fC)) & 4294967295L) | (((long) Float.floatToRawIntBits(fD)) << 32)));
                return l6.c.d(constraints, l6.d.g(constraints, b40.a.e(Float.intBitsToFloat((int) (jA3 >> 32)))), 0, l6.d.f(constraints, b40.a.e(Float.intBitsToFloat((int) (jA3 & 4294967295L)))), 0, 10, null);
            }
            iM = l6.c.m(constraints);
        }
        fC = iM;
        long jA32 = a3(u4.k.d((((long) Float.floatToRawIntBits(fC)) & 4294967295L) | (((long) Float.floatToRawIntBits(fD)) << 32)));
        return l6.c.d(constraints, l6.d.g(constraints, b40.a.e(Float.intBitsToFloat((int) (jA32 >> 32)))), 0, l6.d.f(constraints, b40.a.e(Float.intBitsToFloat((int) (jA32 & 4294967295L)))), 0, 10, null);
    }

    @Override // n5.e0
    public int C(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        long jB = l6.d.b(0, i11, 0, 0, 13, null);
        xb.j jVar = this.constraintSizeResolver;
        if (jVar != null) {
            jVar.I(jB);
        }
        if (d3().getIntrinsicSize() == 9205357640488583168L) {
            return interfaceC2454v.s(i11);
        }
        long jF3 = f3(jB);
        return Math.max(l6.c.m(jF3), interfaceC2454v.s(i11));
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // n5.e0
    public int G(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        long jB = l6.d.b(0, i11, 0, 0, 13, null);
        xb.j jVar = this.constraintSizeResolver;
        if (jVar != null) {
            jVar.I(jB);
        }
        if (d3().getIntrinsicSize() == 9205357640488583168L) {
            return interfaceC2454v.W(i11);
        }
        long jF3 = f3(jB);
        return Math.max(l6.c.m(jF3), interfaceC2454v.W(i11));
    }

    @Override // n5.e0
    public int M(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        long jB = l6.d.b(0, 0, 0, i11, 7, null);
        xb.j jVar = this.constraintSizeResolver;
        if (jVar != null) {
            jVar.I(jB);
        }
        if (d3().getIntrinsicSize() == 9205357640488583168L) {
            return interfaceC2454v.m0(i11);
        }
        long jF3 = f3(jB);
        return Math.max(l6.c.n(jF3), interfaceC2454v.m0(i11));
    }

    /* JADX INFO: renamed from: b3, reason: from getter */
    public final xb.j getConstraintSizeResolver() {
        return this.constraintSizeResolver;
    }

    /* JADX INFO: renamed from: c3, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        xb.j jVar = this.constraintSizeResolver;
        if (jVar != null) {
            jVar.I(j11);
        }
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(f3(j11));
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: yb.a
            @Override // z30.l
            public final Object invoke(Object obj) {
                return b.e3(abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    public abstract z4.c d3();

    public final void f(s1 s1Var) {
        this.colorFilter = s1Var;
    }

    public final void g(float f11) {
        this.alpha = f11;
    }

    public final void g3(o4.e eVar) {
        this.alignment = eVar;
    }

    public final void h3(boolean z11) {
        this.clipToBounds = z11;
    }

    public final void i3(xb.j jVar) {
        this.constraintSizeResolver = jVar;
    }

    public final void j3(String str) {
        this.contentDescription = str;
    }

    public final void k3(InterfaceC2414l interfaceC2414l) {
        this.contentScale = interfaceC2414l;
    }

    @Override // n5.t
    public void l(x4.c cVar) {
        long jA3 = a3(cVar.a());
        long jA = this.alignment.a(o.o(jA3), o.o(cVar.a()), cVar.getLayoutDirection());
        int i11 = l6.o.i(jA);
        int iJ = l6.o.j(jA);
        x4.d drawContext = cVar.getDrawContext();
        long jA2 = drawContext.a();
        drawContext.e().q();
        try {
            x4.h transform = drawContext.getTransform();
            if (this.clipToBounds) {
                x4.h.f(transform, 0.0f, 0.0f, 0.0f, 0.0f, 0, 31, null);
            }
            transform.d(i11, iJ);
            d3().j(cVar, jA3, this.alpha, this.colorFilter);
            drawContext.e().n();
            drawContext.g(jA2);
            cVar.q2();
        } catch (Throwable th2) {
            drawContext.e().n();
            drawContext.g(jA2);
            throw th2;
        }
    }

    @Override // n5.a2
    public void s2(i0 i0Var) {
        String str = this.contentDescription;
        if (str != null) {
            g0.b0(i0Var, str);
            g0.p0(i0Var, u5.l.INSTANCE.e());
        }
    }

    @Override // n5.e0
    public int v(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        long jB = l6.d.b(0, 0, 0, i11, 7, null);
        xb.j jVar = this.constraintSizeResolver;
        if (jVar != null) {
            jVar.I(jB);
        }
        if (d3().getIntrinsicSize() == 9205357640488583168L) {
            return interfaceC2454v.j0(i11);
        }
        long jF3 = f3(jB);
        return Math.max(l6.c.n(jF3), interfaceC2454v.j0(i11));
    }
}
