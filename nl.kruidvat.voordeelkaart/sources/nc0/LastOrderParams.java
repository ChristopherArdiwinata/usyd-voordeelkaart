package nc0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: renamed from: nc0.y0, reason: from toString */
/* JADX INFO: compiled from: HomeUIState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010\u000e¨\u0006&"}, d2 = {"Lnc0/y0;", "", "", "showCta", "Lv4/r1;", "orderStatusColor", "", "orderDescriptionStatus", "Lx5/b4;", "orderDescriptionStatusStyle", "orderLabel", "<init>", "(ZJLjava/lang/String;Lx5/b4;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getShowCta", "()Z", "b", "J", "getOrderStatusColor-0d7_KjU", "()J", "c", "Ljava/lang/String;", "getOrderDescriptionStatus", "d", "Lx5/b4;", "getOrderDescriptionStatusStyle", "()Lx5/b4;", "e", "getOrderLabel", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class LastOrderParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showCta;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long orderStatusColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String orderDescriptionStatus;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle orderDescriptionStatusStyle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String orderLabel;

    public /* synthetic */ LastOrderParams(boolean z11, long j11, String str, TextStyle textStyle, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, j11, str, textStyle, str2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastOrderParams)) {
            return false;
        }
        LastOrderParams lastOrderParams = (LastOrderParams) other;
        return this.showCta == lastOrderParams.showCta && r1.p(this.orderStatusColor, lastOrderParams.orderStatusColor) && kotlin.jvm.internal.s.e(this.orderDescriptionStatus, lastOrderParams.orderDescriptionStatus) && kotlin.jvm.internal.s.e(this.orderDescriptionStatusStyle, lastOrderParams.orderDescriptionStatusStyle) && kotlin.jvm.internal.s.e(this.orderLabel, lastOrderParams.orderLabel);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.showCta) * 31) + r1.v(this.orderStatusColor)) * 31) + this.orderDescriptionStatus.hashCode()) * 31) + this.orderDescriptionStatusStyle.hashCode()) * 31) + this.orderLabel.hashCode();
    }

    public String toString() {
        return "LastOrderParams(showCta=" + this.showCta + ", orderStatusColor=" + r1.w(this.orderStatusColor) + ", orderDescriptionStatus=" + this.orderDescriptionStatus + ", orderDescriptionStatusStyle=" + this.orderDescriptionStatusStyle + ", orderLabel=" + this.orderLabel + ")";
    }

    private LastOrderParams(boolean z11, long j11, String orderDescriptionStatus, TextStyle orderDescriptionStatusStyle, String orderLabel) {
        kotlin.jvm.internal.s.i(orderDescriptionStatus, "orderDescriptionStatus");
        kotlin.jvm.internal.s.i(orderDescriptionStatusStyle, "orderDescriptionStatusStyle");
        kotlin.jvm.internal.s.i(orderLabel, "orderLabel");
        this.showCta = z11;
        this.orderStatusColor = j11;
        this.orderDescriptionStatus = orderDescriptionStatus;
        this.orderDescriptionStatusStyle = orderDescriptionStatusStyle;
        this.orderLabel = orderLabel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LastOrderParams(boolean z11, long j11, String str, TextStyle textStyle, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z12 = (i11 & 1) != 0 ? false : z11;
        long jH = (i11 & 2) != 0 ? i00.a.f35767a.h() : j11;
        String str3 = (i11 & 4) != 0 ? "" : str;
        this(z12, jH, str3, (i11 & 8) != 0 ? new TextStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777215, null) : textStyle, (i11 & 16) == 0 ? str2 : "", null);
    }
}
