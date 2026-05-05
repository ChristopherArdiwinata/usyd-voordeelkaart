package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f2.j0;
import f2.r;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2370a;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2381c2;
import kotlin.InterfaceC2413k2;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import l6.u;
import z30.l;

/* JADX INFO: renamed from: x2.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutMeasureScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0010*\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0010*\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u000f*\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u000f*\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u001b*\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJH\u0010*\u001a\u00020)2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\t0\"2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%H\u0096\u0001¢\u0006\u0004\b*\u0010+J^\u0010.\u001a\u00020)2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\t0\"2\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020'\u0018\u00010%2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%H\u0096\u0001¢\u0006\u0004\b.\u0010/J\u0014\u00100\u001a\u00020\u0015*\u00020\u0010H\u0097\u0001¢\u0006\u0004\b0\u0010\u0017J\u0014\u00101\u001a\u00020\u0015*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b1\u0010\u0012J\u0014\u00102\u001a\u00020\t*\u00020\u0010H\u0097\u0001¢\u0006\u0004\b2\u00103J\u0014\u00104\u001a\u00020\t*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b4\u00105R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R \u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u000b0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR \u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010AR\u0014\u0010H\u001a\u00020E8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010O\u001a\u00020\u00158\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020\u00158\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bP\u0010N¨\u0006R"}, d2 = {"Lx2/z0;", "Lx2/y0;", "Ll5/x0;", "Lx2/j0;", "itemContentFactory", "Ll5/k2;", "subcomposeMeasureScope", "<init>", "(Lx2/j0;Ll5/k2;)V", "", "index", "", "Ll5/u0;", "a2", "(I)Ljava/util/List;", "Ll6/w;", "Ll6/i;", "g0", "(J)F", "I1", "(I)F", "", "J1", "(F)F", "p0", "(F)J", "a0", "Ll6/l;", "Lu4/k;", "i2", "(J)J", "b0", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "alignmentLines", "Lkotlin/Function1;", "Ll5/s1$a;", "Ll30/j0;", "placementBlock", "Ll5/w0;", "R0", "(IILjava/util/Map;Lz30/l;)Ll5/w0;", "Ll5/c2;", "rulers", "y0", "(IILjava/util/Map;Lz30/l;Lz30/l;)Ll5/w0;", "O1", "X0", "O0", "(F)I", "X1", "(J)I", "a", "Lx2/j0;", "b", "Ll5/k2;", "Lx2/n0;", "c", "Lx2/n0;", "itemProvider", "Lf2/j0;", "Ll5/s1;", "d", "Lf2/j0;", "placeablesCache", "e", "measurablesCache", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "layoutDirection", "", "C0", "()Z", "isLookingAhead", "getDensity", "()F", "density", "N1", "fontScale", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3719z0 implements InterfaceC3715y0, InterfaceC2461x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C3655j0 itemContentFactory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2413k2 subcomposeMeasureScope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3671n0 itemProvider;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final j0<List<AbstractC2444s1>> placeablesCache = r.c();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final j0<List<InterfaceC2451u0>> measurablesCache = r.c();

    public C3719z0(C3655j0 c3655j0, InterfaceC2413k2 interfaceC2413k2) {
        this.itemContentFactory = c3655j0;
        this.subcomposeMeasureScope = interfaceC2413k2;
        this.itemProvider = c3655j0.d().invoke();
    }

    @Override // kotlin.InterfaceC2457w
    public boolean C0() {
        return this.subcomposeMeasureScope.C0();
    }

    @Override // l6.e
    public float I1(int i11) {
        return this.subcomposeMeasureScope.I1(i11);
    }

    @Override // l6.e
    public float J1(float f11) {
        return this.subcomposeMeasureScope.J1(f11);
    }

    @Override // l6.m
    /* JADX INFO: renamed from: N1 */
    public float getFontScale() {
        return this.subcomposeMeasureScope.getFontScale();
    }

    @Override // l6.e
    public int O0(float f11) {
        return this.subcomposeMeasureScope.O0(f11);
    }

    @Override // l6.e
    public float O1(float f11) {
        return this.subcomposeMeasureScope.O1(f11);
    }

    @Override // kotlin.InterfaceC2461x0
    public InterfaceC2458w0 R0(int width, int height, Map<AbstractC2370a, Integer> alignmentLines, l<? super AbstractC2444s1.a, l30.j0> placementBlock) {
        return this.subcomposeMeasureScope.R0(width, height, alignmentLines, placementBlock);
    }

    @Override // l6.e
    public float X0(long j11) {
        return this.subcomposeMeasureScope.X0(j11);
    }

    @Override // l6.e
    public int X1(long j11) {
        return this.subcomposeMeasureScope.X1(j11);
    }

    @Override // l6.m
    public long a0(float f11) {
        return this.subcomposeMeasureScope.a0(f11);
    }

    @Override // kotlin.InterfaceC3715y0
    public List<InterfaceC2451u0> a2(int index) {
        List<InterfaceC2451u0> listB = this.measurablesCache.b(index);
        if (listB != null) {
            return listB;
        }
        Object objD = this.itemProvider.d(index);
        List<InterfaceC2451u0> listT0 = this.subcomposeMeasureScope.t0(objD, this.itemContentFactory.b(index, objD, this.itemProvider.f(index)));
        this.measurablesCache.r(index, listT0);
        return listT0;
    }

    @Override // l6.e
    public long b0(long j11) {
        return this.subcomposeMeasureScope.b0(j11);
    }

    @Override // l6.m
    public float g0(long j11) {
        return this.subcomposeMeasureScope.g0(j11);
    }

    @Override // l6.e
    public float getDensity() {
        return this.subcomposeMeasureScope.getDensity();
    }

    @Override // kotlin.InterfaceC2457w
    public u getLayoutDirection() {
        return this.subcomposeMeasureScope.getLayoutDirection();
    }

    @Override // l6.e
    public long i2(long j11) {
        return this.subcomposeMeasureScope.i2(j11);
    }

    @Override // l6.e
    public long p0(float f11) {
        return this.subcomposeMeasureScope.p0(f11);
    }

    @Override // kotlin.InterfaceC2461x0
    public InterfaceC2458w0 y0(int width, int height, Map<AbstractC2370a, Integer> alignmentLines, l<? super InterfaceC2381c2, l30.j0> rulers, l<? super AbstractC2444s1.a, l30.j0> placementBlock) {
        return this.subcomposeMeasureScope.y0(width, height, alignmentLines, rulers, placementBlock);
    }
}
