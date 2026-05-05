package kotlin;

import com.adyen.threeds2.R;
import i2.g0;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.r1;
import v4.t1;

/* JADX INFO: renamed from: tb0.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlexibleTopBar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Ltb0/g1;", "", "Lv4/r1;", "containerColor", "scrolledContainerColor", "<init>", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "colorTransitionFraction", "a", "(FLz3/q;I)J", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "getContainerColor-0d7_KjU", "()J", "b", "getScrolledContainerColor-0d7_KjU", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3026g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long containerColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long scrolledContainerColor;

    public /* synthetic */ C3026g1(long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12);
    }

    public final long a(float f11, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-433602091, i11, -1, "nl.kruidvat.customer.app.ui.common.FlexibleTopBarColors.containerColor (FlexibleTopBar.kt:202)");
        }
        long jH = t1.h(this.containerColor, this.scrolledContainerColor, g0.c().a(f11));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return jH;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof C3026g1)) {
            return false;
        }
        C3026g1 c3026g1 = (C3026g1) other;
        return r1.p(this.containerColor, c3026g1.containerColor) && r1.p(this.scrolledContainerColor, c3026g1.scrolledContainerColor);
    }

    public int hashCode() {
        return (r1.v(this.containerColor) * 31) + r1.v(this.scrolledContainerColor);
    }

    private C3026g1(long j11, long j12) {
        this.containerColor = j11;
        this.scrolledContainerColor = j12;
    }
}
