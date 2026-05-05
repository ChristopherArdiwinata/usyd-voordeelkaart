package jf;

import com.adyen.checkout.components.core.internal.data.model.AnalyticsSetupRequest;
import com.adyen.checkout.components.core.internal.data.model.AnalyticsSetupResponse;
import com.adyen.checkout.components.core.internal.data.model.AnalyticsTrackRequest;
import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: DefaultAnalyticsRemoteDataStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u001a\u0010\t\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, d2 = {"Ljf/d;", "Ljf/a;", "Lkf/a;", "analyticsService", "", "clientKey", "", "infoSize", "logSize", "errorSize", "<init>", "(Lkf/a;Ljava/lang/String;III)V", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsSetupRequest;", "request", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsSetupResponse;", "e", "(Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsSetupRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackRequest;", PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, "Ll30/j0;", "d", "(Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkf/a;", "b", "Ljava/lang/String;", "c", "I", "()I", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final kf.a analyticsService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String clientKey;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int infoSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int logSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int errorSize;

    public d(kf.a analyticsService, String clientKey, int i11, int i12, int i13) {
        s.i(analyticsService, "analyticsService");
        s.i(clientKey, "clientKey");
        this.analyticsService = analyticsService;
        this.clientKey = clientKey;
        this.infoSize = i11;
        this.logSize = i12;
        this.errorSize = i13;
    }

    @Override // jf.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getLogSize() {
        return this.logSize;
    }

    @Override // jf.a
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getInfoSize() {
        return this.infoSize;
    }

    @Override // jf.a
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getErrorSize() {
        return this.errorSize;
    }

    @Override // jf.a
    public Object d(AnalyticsTrackRequest analyticsTrackRequest, String str, Continuation<? super j0> continuation) {
        Object objB = this.analyticsService.b(analyticsTrackRequest, str, this.clientKey, continuation);
        return objB == q30.b.f() ? objB : j0.f45804a;
    }

    @Override // jf.a
    public Object e(AnalyticsSetupRequest analyticsSetupRequest, Continuation<? super AnalyticsSetupResponse> continuation) {
        return this.analyticsService.c(analyticsSetupRequest, this.clientKey, continuation);
    }
}
