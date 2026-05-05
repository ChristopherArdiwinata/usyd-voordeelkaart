package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.Metadata;
import l30.j0;
import l6.u;
import z30.l;

/* JADX INFO: renamed from: l5.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Layout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J]\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00100\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0014\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0097\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0014\u0010\u001c\u001a\u00020\u0018*\u00020\u001bH\u0097\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0014\u0010\u001e\u001a\u00020\b*\u00020\u0017H\u0097\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0014\u0010 \u001a\u00020\b*\u00020\u001bH\u0097\u0001¢\u0006\u0004\b \u0010!J\u0014\u0010\"\u001a\u00020\u0017*\u00020\bH\u0097\u0001¢\u0006\u0004\b\"\u0010#J\u0014\u0010$\u001a\u00020\u0017*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b$\u0010\u001aJ\u0014\u0010%\u001a\u00020\u0017*\u00020\u001bH\u0097\u0001¢\u0006\u0004\b%\u0010\u001dJ\u0014\u0010&\u001a\u00020\u001b*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b&\u0010'J\u0014\u0010(\u001a\u00020\u001b*\u00020\u0017H\u0097\u0001¢\u0006\u0004\b(\u0010'J\u0014\u0010+\u001a\u00020**\u00020)H\u0097\u0001¢\u0006\u0004\b+\u0010,J\u0014\u0010-\u001a\u00020)*\u00020*H\u0097\u0001¢\u0006\u0004\b-\u0010,R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u00105\u001a\u0002028VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00108\u001a\u00020\u00188\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010:\u001a\u00020\u00188\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b9\u00107¨\u0006;"}, d2 = {"Ll5/z;", "Ll5/x0;", "Ll5/w;", "intrinsicMeasureScope", "Ll6/u;", "layoutDirection", "<init>", "(Ll5/w;Ll6/u;)V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "alignmentLines", "Lkotlin/Function1;", "Ll5/c2;", "Ll30/j0;", "rulers", "Ll5/s1$a;", "placementBlock", "Ll5/w0;", "y0", "(IILjava/util/Map;Lz30/l;Lz30/l;)Ll5/w0;", "Ll6/i;", "", "O1", "(F)F", "Ll6/w;", "X0", "(J)F", "O0", "(F)I", "X1", "(J)I", "I1", "(I)F", "J1", "g0", "p0", "(F)J", "a0", "Ll6/l;", "Lu4/k;", "i2", "(J)J", "b0", "b", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "", "C0", "()Z", "isLookingAhead", "getDensity", "()F", "density", "N1", "fontScale", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2466z implements InterfaceC2461x0, InterfaceC2457w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ InterfaceC2457w f46167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u layoutDirection;

    public C2466z(InterfaceC2457w interfaceC2457w, u uVar) {
        this.f46167a = interfaceC2457w;
        this.layoutDirection = uVar;
    }

    @Override // kotlin.InterfaceC2457w
    public boolean C0() {
        return this.f46167a.C0();
    }

    @Override // l6.e
    public float I1(int i11) {
        return this.f46167a.I1(i11);
    }

    @Override // l6.e
    public float J1(float f11) {
        return this.f46167a.J1(f11);
    }

    @Override // l6.m
    /* JADX INFO: renamed from: N1 */
    public float getFontScale() {
        return this.f46167a.getFontScale();
    }

    @Override // l6.e
    public int O0(float f11) {
        return this.f46167a.O0(f11);
    }

    @Override // l6.e
    public float O1(float f11) {
        return this.f46167a.O1(f11);
    }

    @Override // l6.e
    public float X0(long j11) {
        return this.f46167a.X0(j11);
    }

    @Override // l6.e
    public int X1(long j11) {
        return this.f46167a.X1(j11);
    }

    @Override // l6.m
    public long a0(float f11) {
        return this.f46167a.a0(f11);
    }

    @Override // l6.e
    public long b0(long j11) {
        return this.f46167a.b0(j11);
    }

    @Override // l6.m
    public float g0(long j11) {
        return this.f46167a.g0(j11);
    }

    @Override // l6.e
    public float getDensity() {
        return this.f46167a.getDensity();
    }

    @Override // kotlin.InterfaceC2457w
    public u getLayoutDirection() {
        return this.layoutDirection;
    }

    @Override // l6.e
    public long i2(long j11) {
        return this.f46167a.i2(j11);
    }

    @Override // l6.e
    public long p0(float f11) {
        return this.f46167a.p0(f11);
    }

    @Override // kotlin.InterfaceC2461x0
    public InterfaceC2458w0 y0(int width, int height, Map<AbstractC2370a, Integer> alignmentLines, l<? super InterfaceC2381c2, j0> rulers, l<? super AbstractC2444s1.a, j0> placementBlock) {
        boolean z11 = false;
        if (width < 0) {
            width = 0;
        }
        if (height < 0) {
            height = 0;
        }
        if ((width & (-16777216)) == 0 && ((-16777216) & height) == 0) {
            z11 = true;
        }
        if (!z11) {
            k5.a.c("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(width, height, alignmentLines, rulers);
    }

    /* JADX INFO: renamed from: l5.z$a */
    /* JADX INFO: compiled from: Layout.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"l5/z$a", "Ll5/w0;", "Ll30/j0;", "m", "()V", "", "c", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "l", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Ll5/c2;", "n", "()Lz30/l;", "rulers", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC2458w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f46169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f46170b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map<AbstractC2370a, Integer> f46171c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l<InterfaceC2381c2, j0> f46172d;

        /* JADX WARN: Multi-variable type inference failed */
        a(int i11, int i12, Map<AbstractC2370a, Integer> map, l<? super InterfaceC2381c2, j0> lVar) {
            this.f46169a = i11;
            this.f46170b = i12;
            this.f46171c = map;
            this.f46172d = lVar;
        }

        @Override // kotlin.InterfaceC2458w0
        /* JADX INFO: renamed from: b, reason: from getter */
        public int getF45906b() {
            return this.f46170b;
        }

        @Override // kotlin.InterfaceC2458w0
        /* JADX INFO: renamed from: c, reason: from getter */
        public int getF45905a() {
            return this.f46169a;
        }

        @Override // kotlin.InterfaceC2458w0
        public Map<AbstractC2370a, Integer> l() {
            return this.f46171c;
        }

        @Override // kotlin.InterfaceC2458w0
        public l<InterfaceC2381c2, j0> n() {
            return this.f46172d;
        }

        @Override // kotlin.InterfaceC2458w0
        public void m() {
        }
    }
}
