package app.cash.paykit.core.models.response;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlinx.datetime.Instant;
import p10.e;
import p10.g;

/* JADX INFO: compiled from: AuthFlowTriggers.kt */
/* JADX INFO: loaded from: classes3.dex */
@g(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ8\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, d2 = {"Lapp/cash/paykit/core/models/response/AuthFlowTriggers;", "", "", "mobileUrl", "qrCodeImageUrl", "qrCodeSvgUrl", "Lkotlinx/datetime/Instant;", "refreshesAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/Instant;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/Instant;)Lapp/cash/paykit/core/models/response/AuthFlowTriggers;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "d", "Lkotlinx/datetime/Instant;", "()Lkotlinx/datetime/Instant;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AuthFlowTriggers {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String mobileUrl;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String qrCodeImageUrl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String qrCodeSvgUrl;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Instant refreshesAt;

    public AuthFlowTriggers(@e(name = "mobile_url") String mobileUrl, @e(name = "qr_code_image_url") String qrCodeImageUrl, @e(name = "qr_code_svg_url") String qrCodeSvgUrl, @e(name = "refreshes_at") Instant refreshesAt) {
        s.i(mobileUrl, "mobileUrl");
        s.i(qrCodeImageUrl, "qrCodeImageUrl");
        s.i(qrCodeSvgUrl, "qrCodeSvgUrl");
        s.i(refreshesAt, "refreshesAt");
        this.mobileUrl = mobileUrl;
        this.qrCodeImageUrl = qrCodeImageUrl;
        this.qrCodeSvgUrl = qrCodeSvgUrl;
        this.refreshesAt = refreshesAt;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMobileUrl() {
        return this.mobileUrl;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getQrCodeImageUrl() {
        return this.qrCodeImageUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getQrCodeSvgUrl() {
        return this.qrCodeSvgUrl;
    }

    public final AuthFlowTriggers copy(@e(name = "mobile_url") String mobileUrl, @e(name = "qr_code_image_url") String qrCodeImageUrl, @e(name = "qr_code_svg_url") String qrCodeSvgUrl, @e(name = "refreshes_at") Instant refreshesAt) {
        s.i(mobileUrl, "mobileUrl");
        s.i(qrCodeImageUrl, "qrCodeImageUrl");
        s.i(qrCodeSvgUrl, "qrCodeSvgUrl");
        s.i(refreshesAt, "refreshesAt");
        return new AuthFlowTriggers(mobileUrl, qrCodeImageUrl, qrCodeSvgUrl, refreshesAt);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Instant getRefreshesAt() {
        return this.refreshesAt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthFlowTriggers)) {
            return false;
        }
        AuthFlowTriggers authFlowTriggers = (AuthFlowTriggers) other;
        return s.e(this.mobileUrl, authFlowTriggers.mobileUrl) && s.e(this.qrCodeImageUrl, authFlowTriggers.qrCodeImageUrl) && s.e(this.qrCodeSvgUrl, authFlowTriggers.qrCodeSvgUrl) && s.e(this.refreshesAt, authFlowTriggers.refreshesAt);
    }

    public int hashCode() {
        return (((((this.mobileUrl.hashCode() * 31) + this.qrCodeImageUrl.hashCode()) * 31) + this.qrCodeSvgUrl.hashCode()) * 31) + this.refreshesAt.hashCode();
    }

    public String toString() {
        return "AuthFlowTriggers(mobileUrl=" + this.mobileUrl + ", qrCodeImageUrl=" + this.qrCodeImageUrl + ", qrCodeSvgUrl=" + this.qrCodeSvgUrl + ", refreshesAt=" + this.refreshesAt + ")";
    }
}
