package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import l6.c;

/* JADX INFO: renamed from: l5.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Layout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Ll5/n;", "Ll5/u0;", "Ll5/v;", "measurable", "Ll5/x;", "minMax", "Ll5/y;", "widthHeight", "<init>", "(Ll5/v;Ll5/x;Ll5/y;)V", "Ll6/c;", "constraints", "Ll5/s1;", "n0", "(J)Ll5/s1;", "", OTUXParamsKeys.OT_UX_HEIGHT, "j0", "(I)I", "m0", OTUXParamsKeys.OT_UX_WIDTH, "W", "s", "a", "Ll5/v;", "getMeasurable", "()Ll5/v;", "b", "Ll5/x;", "c", "Ll5/y;", "", "e", "()Ljava/lang/Object;", "parentData", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2422n implements InterfaceC2451u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2454v measurable;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final EnumC2460x minMax;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final EnumC2463y widthHeight;

    public C2422n(InterfaceC2454v interfaceC2454v, EnumC2460x enumC2460x, EnumC2463y enumC2463y) {
        this.measurable = interfaceC2454v;
        this.minMax = enumC2460x;
        this.widthHeight = enumC2463y;
    }

    @Override // kotlin.InterfaceC2454v
    public int W(int width) {
        return this.measurable.W(width);
    }

    @Override // kotlin.InterfaceC2454v
    public Object e() {
        return this.measurable.e();
    }

    @Override // kotlin.InterfaceC2454v
    public int j0(int height) {
        return this.measurable.j0(height);
    }

    @Override // kotlin.InterfaceC2454v
    public int m0(int height) {
        return this.measurable.m0(height);
    }

    @Override // kotlin.InterfaceC2451u0
    public AbstractC2444s1 n0(long constraints) {
        if (this.widthHeight == EnumC2463y.Width) {
            return new C2430p(this.minMax == EnumC2460x.Max ? this.measurable.m0(c.k(constraints)) : this.measurable.j0(c.k(constraints)), c.g(constraints) ? c.k(constraints) : 32767);
        }
        return new C2430p(c.h(constraints) ? c.l(constraints) : 32767, this.minMax == EnumC2460x.Max ? this.measurable.s(c.l(constraints)) : this.measurable.W(c.l(constraints)));
    }

    @Override // kotlin.InterfaceC2454v
    public int s(int width) {
        return this.measurable.s(width);
    }
}
