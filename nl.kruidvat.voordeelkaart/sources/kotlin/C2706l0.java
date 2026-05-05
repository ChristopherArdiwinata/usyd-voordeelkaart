package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.r1;

/* JADX INFO: renamed from: p3.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u000e\u0010\rJ\u001a\u0010\u0011\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Lp3/l0;", "Lp3/k;", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "contentColor", "disabledBackgroundColor", "disabledContentColor", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Lz3/t5;", "a", "(ZLz3/q;I)Lz3/t5;", "b", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "c", "d", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2706l0 implements InterfaceC2698k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long backgroundColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long contentColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long disabledBackgroundColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long disabledContentColor;

    public /* synthetic */ C2706l0(long j11, long j12, long j13, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12, j13, j14);
    }

    @Override // kotlin.InterfaceC2698k
    public InterfaceC3928t5<r1> a(boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(-655254499);
        if (C3804c0.m()) {
            C3804c0.q(-655254499, i11, -1, "androidx.compose.material.DefaultButtonColors.backgroundColor (Button.kt:581)");
        }
        InterfaceC3928t5<r1> interfaceC3928t5P = C3837g5.p(r1.j(z11 ? this.backgroundColor : this.disabledBackgroundColor), interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return interfaceC3928t5P;
    }

    @Override // kotlin.InterfaceC2698k
    public InterfaceC3928t5<r1> b(boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(-2133647540);
        if (C3804c0.m()) {
            C3804c0.q(-2133647540, i11, -1, "androidx.compose.material.DefaultButtonColors.contentColor (Button.kt:586)");
        }
        InterfaceC3928t5<r1> interfaceC3928t5P = C3837g5.p(r1.j(z11 ? this.contentColor : this.disabledContentColor), interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return interfaceC3928t5P;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || C2706l0.class != other.getClass()) {
            return false;
        }
        C2706l0 c2706l0 = (C2706l0) other;
        return r1.p(this.backgroundColor, c2706l0.backgroundColor) && r1.p(this.contentColor, c2706l0.contentColor) && r1.p(this.disabledBackgroundColor, c2706l0.disabledBackgroundColor) && r1.p(this.disabledContentColor, c2706l0.disabledContentColor);
    }

    public int hashCode() {
        return (((((r1.v(this.backgroundColor) * 31) + r1.v(this.contentColor)) * 31) + r1.v(this.disabledBackgroundColor)) * 31) + r1.v(this.disabledContentColor);
    }

    private C2706l0(long j11, long j12, long j13, long j14) {
        this.backgroundColor = j11;
        this.contentColor = j12;
        this.disabledBackgroundColor = j13;
        this.disabledContentColor = j14;
    }
}
