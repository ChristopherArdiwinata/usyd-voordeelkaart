package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f40.k;
import kotlin.Metadata;
import l30.j0;
import l6.c;
import l6.e;
import l6.o;
import l6.s;
import l6.u;
import n5.a1;
import v4.d3;
import z30.l;

/* JADX INFO: renamed from: l5.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Placeable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J5\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nH$¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R*\u0010$\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u001d8\u0004@DX\u0084\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010)\u001a\u00020%2\u0006\u0010\u0014\u001a\u00020%8\u0004@DX\u0084\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!\"\u0004\b(\u0010#R$\u0010,\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!R\u0014\u0010.\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0018R\u0014\u00100\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0018¨\u00061"}, d2 = {"Ll5/s1;", "Ll5/y0;", "<init>", "()V", "Ll30/j0;", "Y0", "Ll6/o;", "position", "", "zIndex", "Lkotlin/Function1;", "Lv4/d3;", "layerBlock", "c1", "(JFLz30/l;)V", "Ly4/c;", "layer", "a1", "(JFLy4/c;)V", "", "value", "a", "I", "W0", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", "D0", OTUXParamsKeys.OT_UX_HEIGHT, "Ll6/s;", "c", "J", "K0", "()J", "d1", "(J)V", "measuredSize", "Ll6/c;", "d", "V0", "e1", "measurementConstraints", "e", "B0", "apparentToRealOffset", "M0", "measuredWidth", "F0", "measuredHeight", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC2444s1 implements InterfaceC2464y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int width;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int height;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long measuredSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long measurementConstraints = C2448t1.f46130b;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long apparentToRealOffset = o.INSTANCE.b();

    public AbstractC2444s1() {
        long j11 = 0;
        this.measuredSize = s.c((j11 & 4294967295L) | (j11 << 32));
    }

    private final void Y0() {
        this.width = k.n((int) (this.measuredSize >> 32), c.n(this.measurementConstraints), c.l(this.measurementConstraints));
        int iN = k.n((int) (this.measuredSize & 4294967295L), c.m(this.measurementConstraints), c.k(this.measurementConstraints));
        this.height = iN;
        int i11 = this.width;
        long j11 = this.measuredSize;
        this.apparentToRealOffset = o.d((((long) ((i11 - ((int) (j11 >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iN - ((int) (j11 & 4294967295L))) / 2))));
    }

    /* JADX INFO: renamed from: B0, reason: from getter */
    protected final long getApparentToRealOffset() {
        return this.apparentToRealOffset;
    }

    /* JADX INFO: renamed from: D0, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public int F0() {
        return (int) (this.measuredSize & 4294967295L);
    }

    /* JADX INFO: renamed from: K0, reason: from getter */
    protected final long getMeasuredSize() {
        return this.measuredSize;
    }

    public int M0() {
        return (int) (this.measuredSize >> 32);
    }

    /* JADX INFO: renamed from: V0, reason: from getter */
    protected final long getMeasurementConstraints() {
        return this.measurementConstraints;
    }

    /* JADX INFO: renamed from: W0, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a1(long position, float zIndex, y4.c layer) {
        c1(position, zIndex, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void c1(long position, float zIndex, l<? super d3, j0> layerBlock);

    protected final void d1(long j11) {
        if (s.e(this.measuredSize, j11)) {
            return;
        }
        this.measuredSize = j11;
        Y0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void e1(long j11) {
        if (c.f(this.measurementConstraints, j11)) {
            return;
        }
        this.measurementConstraints = j11;
        Y0();
    }

    /* JADX INFO: renamed from: l5.s1$a */
    /* JADX INFO: compiled from: Placeable.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\t*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0015\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0016J#\u0010\u0018\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0011J9\u0010\u001c\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0004\b\u001c\u0010\u001dJA\u0010\u001e\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0004\b\u001e\u0010\u001fJA\u0010 \u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0004\b \u0010\u001fJ9\u0010!\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0004\b!\u0010\u001dJ+\u0010$\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b$\u0010%J+\u0010&\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b&\u0010%J!\u0010(\u001a\u00020\u00052\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010 R\u0014\u0010/\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010.R\u0014\u00104\u001a\u00020\u00128$X¤\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058$X¤\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0016\u0010<\u001a\u0004\u0018\u0001098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Ll5/s1$a;", "Ll6/e;", "<init>", "()V", "Ll5/s1;", "Ll30/j0;", "u", "(Ll5/s1;)V", "Ll5/a2;", "", "defaultValue", "l", "(Ll5/a2;F)F", "Ll6/o;", "position", "zIndex", i.f21752m, "(Ll5/s1;JF)V", "", "x", "y", i.f21753n, "(Ll5/s1;IIF)V", "v", "F", "Lkotlin/Function1;", "Lv4/d3;", "layerBlock", "U", "(Ll5/s1;JFLz30/l;)V", m20.a.f49005b, "(Ll5/s1;IIFLz30/l;)V", "Z", "h0", "Ly4/c;", "layer", "j0", "(Ll5/s1;JLy4/c;F)V", "V", "block", "n0", "(Lz30/l;)V", "", "a", "motionFrameOfReferencePlacement", "getDensity", "()F", "density", "N1", "fontScale", "s", "()I", "parentWidth", "Ll6/u;", "o", "()Ll6/u;", "parentLayoutDirection", "Ll5/a0;", m20.a.f49006c, "()Ll5/a0;", "coordinates", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean motionFrameOfReferencePlacement;

        public static /* synthetic */ void C(a aVar, AbstractC2444s1 abstractC2444s1, int i11, int i12, float f11, int i13, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
            }
            if ((i13 & 4) != 0) {
                f11 = 0.0f;
            }
            aVar.v(abstractC2444s1, i11, i12, f11);
        }

        public static /* synthetic */ void G(a aVar, AbstractC2444s1 abstractC2444s1, long j11, float f11, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
            }
            if ((i11 & 2) != 0) {
                f11 = 0.0f;
            }
            aVar.F(abstractC2444s1, j11, f11);
        }

        public static /* synthetic */ void M(a aVar, AbstractC2444s1 abstractC2444s1, int i11, int i12, float f11, int i13, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i13 & 4) != 0) {
                f11 = 0.0f;
            }
            aVar.H(abstractC2444s1, i11, i12, f11);
        }

        public static /* synthetic */ void Q(a aVar, AbstractC2444s1 abstractC2444s1, long j11, float f11, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
            }
            if ((i11 & 2) != 0) {
                f11 = 0.0f;
            }
            aVar.P(abstractC2444s1, j11, f11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void T(a aVar, AbstractC2444s1 abstractC2444s1, int i11, int i12, float f11, l lVar, int i13, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i13 & 4) != 0) {
                f11 = 0.0f;
            }
            float f12 = f11;
            if ((i13 & 8) != 0) {
                lVar = C2448t1.f46129a;
            }
            aVar.S(abstractC2444s1, i11, i12, f12, lVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void W(a aVar, AbstractC2444s1 abstractC2444s1, long j11, float f11, l lVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i11 & 2) != 0) {
                f11 = 0.0f;
            }
            float f12 = f11;
            if ((i11 & 4) != 0) {
                lVar = C2448t1.f46129a;
            }
            aVar.U(abstractC2444s1, j11, f12, lVar);
        }

        public static /* synthetic */ void Y(a aVar, AbstractC2444s1 abstractC2444s1, long j11, y4.c cVar, float f11, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i11 & 4) != 0) {
                f11 = 0.0f;
            }
            aVar.V(abstractC2444s1, j11, cVar, f11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void d0(a aVar, AbstractC2444s1 abstractC2444s1, int i11, int i12, float f11, l lVar, int i13, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i13 & 4) != 0) {
                f11 = 0.0f;
            }
            float f12 = f11;
            if ((i13 & 8) != 0) {
                lVar = C2448t1.f46129a;
            }
            aVar.Z(abstractC2444s1, i11, i12, f12, lVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void l0(a aVar, AbstractC2444s1 abstractC2444s1, long j11, float f11, l lVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i11 & 2) != 0) {
                f11 = 0.0f;
            }
            float f12 = f11;
            if ((i11 & 4) != 0) {
                lVar = C2448t1.f46129a;
            }
            aVar.h0(abstractC2444s1, j11, f12, lVar);
        }

        public static /* synthetic */ void m0(a aVar, AbstractC2444s1 abstractC2444s1, long j11, y4.c cVar, float f11, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i11 & 4) != 0) {
                f11 = 0.0f;
            }
            aVar.j0(abstractC2444s1, j11, cVar, f11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public final void u(AbstractC2444s1 abstractC2444s1) {
            if (abstractC2444s1 instanceof a1) {
                ((a1) abstractC2444s1).M(this.motionFrameOfReferencePlacement);
            }
        }

        public InterfaceC2371a0 D() {
            return null;
        }

        public final void F(AbstractC2444s1 abstractC2444s1, long j11, float f11) {
            u(abstractC2444s1);
            abstractC2444s1.c1(o.m(j11, abstractC2444s1.apparentToRealOffset), f11, null);
        }

        public final void H(AbstractC2444s1 abstractC2444s1, int i11, int i12, float f11) {
            long jD = o.d((((long) i11) << 32) | (((long) i12) & 4294967295L));
            if (getParentLayoutDirection() == u.Ltr || getParentWidth() == 0) {
                u(abstractC2444s1);
                abstractC2444s1.c1(o.m(jD, abstractC2444s1.apparentToRealOffset), f11, null);
            } else {
                long jD2 = o.d((((long) ((getParentWidth() - abstractC2444s1.getWidth()) - o.i(jD))) << 32) | (((long) o.j(jD)) & 4294967295L));
                u(abstractC2444s1);
                abstractC2444s1.c1(o.m(jD2, abstractC2444s1.apparentToRealOffset), f11, null);
            }
        }

        @Override // l6.m
        /* JADX INFO: renamed from: N1 */
        public float getFontScale() {
            return 1.0f;
        }

        public final void P(AbstractC2444s1 abstractC2444s1, long j11, float f11) {
            if (getParentLayoutDirection() == u.Ltr || getParentWidth() == 0) {
                u(abstractC2444s1);
                abstractC2444s1.c1(o.m(j11, abstractC2444s1.apparentToRealOffset), f11, null);
                return;
            }
            int iS = (getParentWidth() - abstractC2444s1.getWidth()) - o.i(j11);
            long jD = o.d((((long) o.j(j11)) & 4294967295L) | (((long) iS) << 32));
            u(abstractC2444s1);
            abstractC2444s1.c1(o.m(jD, abstractC2444s1.apparentToRealOffset), f11, null);
        }

        public final void S(AbstractC2444s1 abstractC2444s1, int i11, int i12, float f11, l<? super d3, j0> lVar) {
            long jD = o.d((((long) i11) << 32) | (((long) i12) & 4294967295L));
            if (getParentLayoutDirection() == u.Ltr || getParentWidth() == 0) {
                u(abstractC2444s1);
                abstractC2444s1.c1(o.m(jD, abstractC2444s1.apparentToRealOffset), f11, lVar);
            } else {
                long jD2 = o.d((((long) ((getParentWidth() - abstractC2444s1.getWidth()) - o.i(jD))) << 32) | (((long) o.j(jD)) & 4294967295L));
                u(abstractC2444s1);
                abstractC2444s1.c1(o.m(jD2, abstractC2444s1.apparentToRealOffset), f11, lVar);
            }
        }

        public final void U(AbstractC2444s1 abstractC2444s1, long j11, float f11, l<? super d3, j0> lVar) {
            if (getParentLayoutDirection() == u.Ltr || getParentWidth() == 0) {
                u(abstractC2444s1);
                abstractC2444s1.c1(o.m(j11, abstractC2444s1.apparentToRealOffset), f11, lVar);
                return;
            }
            int iS = (getParentWidth() - abstractC2444s1.getWidth()) - o.i(j11);
            long jD = o.d((((long) o.j(j11)) & 4294967295L) | (((long) iS) << 32));
            u(abstractC2444s1);
            abstractC2444s1.c1(o.m(jD, abstractC2444s1.apparentToRealOffset), f11, lVar);
        }

        public final void V(AbstractC2444s1 abstractC2444s1, long j11, y4.c cVar, float f11) {
            if (getParentLayoutDirection() == u.Ltr || getParentWidth() == 0) {
                u(abstractC2444s1);
                abstractC2444s1.a1(o.m(j11, abstractC2444s1.apparentToRealOffset), f11, cVar);
                return;
            }
            int iS = (getParentWidth() - abstractC2444s1.getWidth()) - o.i(j11);
            long jD = o.d((((long) o.j(j11)) & 4294967295L) | (((long) iS) << 32));
            u(abstractC2444s1);
            abstractC2444s1.a1(o.m(jD, abstractC2444s1.apparentToRealOffset), f11, cVar);
        }

        public final void Z(AbstractC2444s1 abstractC2444s1, int i11, int i12, float f11, l<? super d3, j0> lVar) {
            long jD = o.d((((long) i12) & 4294967295L) | (((long) i11) << 32));
            u(abstractC2444s1);
            abstractC2444s1.c1(o.m(jD, abstractC2444s1.apparentToRealOffset), f11, lVar);
        }

        @Override // l6.e
        public float getDensity() {
            return 1.0f;
        }

        public final void h0(AbstractC2444s1 abstractC2444s1, long j11, float f11, l<? super d3, j0> lVar) {
            u(abstractC2444s1);
            abstractC2444s1.c1(o.m(j11, abstractC2444s1.apparentToRealOffset), f11, lVar);
        }

        public final void j0(AbstractC2444s1 abstractC2444s1, long j11, y4.c cVar, float f11) {
            u(abstractC2444s1);
            abstractC2444s1.a1(o.m(j11, abstractC2444s1.apparentToRealOffset), f11, cVar);
        }

        public final void n0(l<? super a, j0> block) {
            this.motionFrameOfReferencePlacement = true;
            block.invoke(this);
            this.motionFrameOfReferencePlacement = false;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: o */
        public abstract u getParentLayoutDirection();

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: s */
        public abstract int getParentWidth();

        public final void v(AbstractC2444s1 abstractC2444s1, int i11, int i12, float f11) {
            long jD = o.d((((long) i12) & 4294967295L) | (((long) i11) << 32));
            u(abstractC2444s1);
            abstractC2444s1.c1(o.m(jD, abstractC2444s1.apparentToRealOffset), f11, null);
        }

        public float l(AbstractC2373a2 abstractC2373a2, float f11) {
            return f11;
        }
    }
}
