package s4;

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
import n5.e0;
import o4.m;
import v4.s1;

/* JADX INFO: renamed from: s4.s, reason: from toString */
/* JADX INFO: compiled from: PainterModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b+\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0013\u0010\u0019\u001a\u00020\u0006*\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u0006*\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ#\u0010 \u001a\u00020\u001f*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b \u0010!J#\u0010&\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J#\u0010(\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b(\u0010'J#\u0010*\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010)\u001a\u00020$H\u0016¢\u0006\u0004\b*\u0010'J#\u0010+\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010)\u001a\u00020$H\u0016¢\u0006\u0004\b+\u0010'J\u0013\u0010.\u001a\u00020-*\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0014\u0010X\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010<R\u0014\u0010Z\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010<¨\u0006["}, d2 = {"Ls4/s;", "Ln5/e0;", "Lo4/m$c;", "Ln5/t;", "Lz4/c;", "painter", "", "sizeToIntrinsics", "Lo4/e;", "alignment", "Ll5/l;", "contentScale", "", "alpha", "Lv4/s1;", "colorFilter", "<init>", "(Lz4/c;ZLo4/e;Ll5/l;FLv4/s1;)V", "Lu4/k;", "dstSize", "Z2", "(J)J", "Ll6/c;", "constraints", "f3", "e3", "(J)Z", "d3", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "Ll5/w;", "Ll5/v;", "", OTUXParamsKeys.OT_UX_HEIGHT, "v", "(Ll5/w;Ll5/v;I)I", "M", OTUXParamsKeys.OT_UX_WIDTH, "G", "C", "Lx4/c;", "Ll30/j0;", "l", "(Lx4/c;)V", "", "toString", "()Ljava/lang/String;", "p", "Lz4/c;", "a3", "()Lz4/c;", "i3", "(Lz4/c;)V", "q", "Z", "b3", "()Z", "j3", "(Z)V", "r", "Lo4/e;", "getAlignment", "()Lo4/e;", "g3", "(Lo4/e;)V", "x", "Ll5/l;", "getContentScale", "()Ll5/l;", "h3", "(Ll5/l;)V", "y", "F", "getAlpha", "()F", "g", "(F)V", "A", "Lv4/s1;", "getColorFilter", "()Lv4/s1;", "f", "(Lv4/s1;)V", "c3", "useIntrinsicSize", "D2", "shouldAutoInvalidate", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class PainterModifier extends m.c implements e0, n5.t {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    private s1 colorFilter;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private z4.c painter;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean sizeToIntrinsics;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private o4.e alignment;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2414l contentScale;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata and from toString */
    private float alpha;

    /* JADX INFO: renamed from: s4.s$a */
    /* JADX INFO: compiled from: PainterModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2444s1 f67081b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC2444s1 abstractC2444s1) {
            super(1);
            this.f67081b = abstractC2444s1;
        }

        public final void a(AbstractC2444s1.a aVar) {
            AbstractC2444s1.a.M(aVar, this.f67081b, 0, 0, 0.0f, 4, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    public PainterModifier(z4.c cVar, boolean z11, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var) {
        this.painter = cVar;
        this.sizeToIntrinsics = z11;
        this.alignment = eVar;
        this.contentScale = interfaceC2414l;
        this.alpha = f11;
        this.colorFilter = s1Var;
    }

    private final long Z2(long dstSize) {
        if (!c3()) {
            return dstSize;
        }
        long jD = u4.k.d((((long) Float.floatToRawIntBits(!e3(this.painter.getIntrinsicSize()) ? Float.intBitsToFloat((int) (dstSize >> 32)) : Float.intBitsToFloat((int) (this.painter.getIntrinsicSize() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!d3(this.painter.getIntrinsicSize()) ? Float.intBitsToFloat((int) (dstSize & 4294967295L)) : Float.intBitsToFloat((int) (this.painter.getIntrinsicSize() & 4294967295L)))) & 4294967295L));
        return (Float.intBitsToFloat((int) (dstSize >> 32)) == 0.0f || Float.intBitsToFloat((int) (dstSize & 4294967295L)) == 0.0f) ? u4.k.INSTANCE.b() : C2393f2.a(jD, this.contentScale.a(jD, dstSize));
    }

    private final boolean c3() {
        return this.sizeToIntrinsics && this.painter.getIntrinsicSize() != 9205357640488583168L;
    }

    private final boolean d3(long j11) {
        return !u4.k.f(j11, u4.k.INSTANCE.a()) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    private final boolean e3(long j11) {
        return !u4.k.f(j11, u4.k.INSTANCE.a()) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    private final long f3(long constraints) {
        boolean z11 = false;
        boolean z12 = l6.c.h(constraints) && l6.c.g(constraints);
        if (l6.c.j(constraints) && l6.c.i(constraints)) {
            z11 = true;
        }
        if ((!c3() && z12) || z11) {
            return l6.c.d(constraints, l6.c.l(constraints), 0, l6.c.k(constraints), 0, 10, null);
        }
        long jK = this.painter.getIntrinsicSize();
        int iRound = e3(jK) ? Math.round(Float.intBitsToFloat((int) (jK >> 32))) : l6.c.n(constraints);
        int iRound2 = d3(jK) ? Math.round(Float.intBitsToFloat((int) (jK & 4294967295L))) : l6.c.m(constraints);
        long jZ2 = Z2(u4.k.d((((long) Float.floatToRawIntBits(l6.d.f(constraints, iRound2))) & 4294967295L) | (((long) Float.floatToRawIntBits(l6.d.g(constraints, iRound))) << 32)));
        return l6.c.d(constraints, l6.d.g(constraints, Math.round(Float.intBitsToFloat((int) (jZ2 >> 32)))), 0, l6.d.f(constraints, Math.round(Float.intBitsToFloat((int) (jZ2 & 4294967295L)))), 0, 10, null);
    }

    @Override // n5.e0
    public int C(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        if (!c3()) {
            return interfaceC2454v.s(i11);
        }
        long jF3 = f3(l6.d.b(0, i11, 0, 0, 13, null));
        return Math.max(l6.c.m(jF3), interfaceC2454v.s(i11));
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // n5.e0
    public int G(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        if (!c3()) {
            return interfaceC2454v.W(i11);
        }
        long jF3 = f3(l6.d.b(0, i11, 0, 0, 13, null));
        return Math.max(l6.c.m(jF3), interfaceC2454v.W(i11));
    }

    @Override // n5.e0
    public int M(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        if (!c3()) {
            return interfaceC2454v.m0(i11);
        }
        long jF3 = f3(l6.d.b(0, 0, 0, i11, 7, null));
        return Math.max(l6.c.n(jF3), interfaceC2454v.m0(i11));
    }

    /* JADX INFO: renamed from: a3, reason: from getter */
    public final z4.c getPainter() {
        return this.painter;
    }

    /* JADX INFO: renamed from: b3, reason: from getter */
    public final boolean getSizeToIntrinsics() {
        return this.sizeToIntrinsics;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(f3(j11));
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC2444s1N0), 4, null);
    }

    public final void f(s1 s1Var) {
        this.colorFilter = s1Var;
    }

    public final void g(float f11) {
        this.alpha = f11;
    }

    public final void g3(o4.e eVar) {
        this.alignment = eVar;
    }

    public final void h3(InterfaceC2414l interfaceC2414l) {
        this.contentScale = interfaceC2414l;
    }

    public final void i3(z4.c cVar) {
        this.painter = cVar;
    }

    public final void j3(boolean z11) {
        this.sizeToIntrinsics = z11;
    }

    @Override // n5.t
    public void l(x4.c cVar) {
        long jK = this.painter.getIntrinsicSize();
        float fIntBitsToFloat = e3(jK) ? Float.intBitsToFloat((int) (jK >> 32)) : Float.intBitsToFloat((int) (cVar.a() >> 32));
        long jD = u4.k.d((((long) Float.floatToRawIntBits(d3(jK) ? Float.intBitsToFloat((int) (jK & 4294967295L)) : Float.intBitsToFloat((int) (cVar.a() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32));
        long jB = (Float.intBitsToFloat((int) (cVar.a() >> 32)) == 0.0f || Float.intBitsToFloat((int) (cVar.a() & 4294967295L)) == 0.0f) ? u4.k.INSTANCE.b() : C2393f2.a(jD, this.contentScale.a(jD, cVar.a()));
        long jA = this.alignment.a(l6.s.c((((long) Math.round(Float.intBitsToFloat((int) (jB & 4294967295L)))) & 4294967295L) | (((long) Math.round(Float.intBitsToFloat((int) (jB >> 32)))) << 32)), l6.s.c((((long) Math.round(Float.intBitsToFloat((int) (cVar.a() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (cVar.a() & 4294967295L)))) & 4294967295L)), cVar.getLayoutDirection());
        float fI = l6.o.i(jA);
        float fJ = l6.o.j(jA);
        cVar.getDrawContext().getTransform().d(fI, fJ);
        try {
            this.painter.j(cVar, jB, this.alpha, this.colorFilter);
            cVar.getDrawContext().getTransform().d(-fI, -fJ);
            cVar.q2();
        } catch (Throwable th2) {
            cVar.getDrawContext().getTransform().d(-fI, -fJ);
            throw th2;
        }
    }

    public String toString() {
        return "PainterModifier(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }

    @Override // n5.e0
    public int v(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        if (!c3()) {
            return interfaceC2454v.j0(i11);
        }
        long jF3 = f3(l6.d.b(0, 0, 0, i11, 7, null));
        return Math.max(l6.c.n(jF3), interfaceC2454v.j0(i11));
    }
}
