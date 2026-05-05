package tz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfUIOrder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\b\u0007\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0005\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0012\u001a\u0004\b!\u0010\u0014R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b#\u0010\u0014R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0012\u001a\u0004\b%\u0010\u0014R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0012\u001a\u0004\b'\u0010\u0014R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u0012\u001a\u0004\b)\u0010\u0014¨\u0006*"}, d2 = {"Ltz/c;", "", "", "code", "", "isCompleted", "amountToPay", "created", "La70/c;", "productImageUrls", "deliveryPromise", "status", "statusDisplay", "trackingUrl", "deliveryModeType", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;La70/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getCode", "()Ljava/lang/String;", "b", "Z", "()Z", "c", "getAmountToPay", "d", "getCreated", "e", "La70/c;", "getProductImageUrls", "()La70/c;", "f", "getDeliveryPromise", "g", "getStatus", "h", "getStatusDisplay", "i", "getTrackingUrl", "j", "getDeliveryModeType", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String code;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isCompleted;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String amountToPay;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String created;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final a70.c<String> productImageUrls;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String deliveryPromise;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String status;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String statusDisplay;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String trackingUrl;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final String deliveryModeType;

    public c(String code, boolean z11, String amountToPay, String str, a70.c<String> productImageUrls, String str2, String str3, String str4, String str5, String str6) {
        s.i(code, "code");
        s.i(amountToPay, "amountToPay");
        s.i(productImageUrls, "productImageUrls");
        this.code = code;
        this.isCompleted = z11;
        this.amountToPay = amountToPay;
        this.created = str;
        this.productImageUrls = productImageUrls;
        this.deliveryPromise = str2;
        this.status = str3;
        this.statusDisplay = str4;
        this.trackingUrl = str5;
        this.deliveryModeType = str6;
    }
}
