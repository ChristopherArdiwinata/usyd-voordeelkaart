package lb;

import app.cash.paykit.core.impl.RequestType;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import ve0.x;
import ve0.z;

/* JADX INFO: compiled from: NetworkManagerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001\u0014B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\f\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0011\u0010+\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b \u0010*R\u0011\u0010,\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b#\u0010*R\u0011\u0010-\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010*¨\u0006."}, d2 = {"Llb/i;", "Lhb/g;", "", "baseUrl", "analyticsBaseUrl", "userAgentValue", "Lve0/z;", "okHttpClient", "Lrb/e;", "retryManagerOptions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lve0/z;Lrb/e;)V", "clientId", "", "Lqb/a;", "paymentActions", "redirectUri", "referenceId", "Lnb/a;", "Lapp/cash/paykit/core/models/response/CustomerTopLevelResponse;", "a", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lnb/a;", "requestId", "b", "(Ljava/lang/String;Ljava/lang/String;)Lnb/a;", "eventsAsJson", "Lapp/cash/paykit/core/models/analytics/EventStream2Response;", "c", "(Ljava/util/List;)Lnb/a;", "Ljava/lang/String;", "d", "Lve0/z;", "e", "Lrb/e;", "Lib/b;", "f", "Lib/b;", "getAnalyticsEventDispatcher", "()Lib/b;", "g", "(Lib/b;)V", "analyticsEventDispatcher", "()Ljava/lang/String;", "CREATE_CUSTOMER_REQUEST_ENDPOINT", "RETRIEVE_EXISTING_REQUEST_ENDPOINT", "ANALYTICS_ENDPOINT", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i implements hb.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final x f47235h = x.INSTANCE.a("application/json; charset=utf-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String baseUrl;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String analyticsBaseUrl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String userAgentValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final z okHttpClient;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final rb.e retryManagerOptions;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ib.b analyticsEventDispatcher;

    /* JADX INFO: compiled from: NetworkManagerImpl.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47242a;

        static {
            int[] iArr = new int[RequestType.values().length];
            try {
                iArr[RequestType.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RequestType.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RequestType.PATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f47242a = iArr;
        }
    }

    public i(String baseUrl, String analyticsBaseUrl, String userAgentValue, z okHttpClient, rb.e retryManagerOptions) {
        s.i(baseUrl, "baseUrl");
        s.i(analyticsBaseUrl, "analyticsBaseUrl");
        s.i(userAgentValue, "userAgentValue");
        s.i(okHttpClient, "okHttpClient");
        s.i(retryManagerOptions, "retryManagerOptions");
        this.baseUrl = baseUrl;
        this.analyticsBaseUrl = analyticsBaseUrl;
        this.userAgentValue = userAgentValue;
        this.okHttpClient = okHttpClient;
        this.retryManagerOptions = retryManagerOptions;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x024d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // hb.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public nb.a<app.cash.paykit.core.models.response.CustomerTopLevelResponse> a(java.lang.String r11, java.util.List<? extends qb.a> r12, java.lang.String r13, java.lang.String r14) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lb.i.a(java.lang.String, java.util.List, java.lang.String, java.lang.String):nb.a");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0234 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // hb.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public nb.a<app.cash.paykit.core.models.response.CustomerTopLevelResponse> b(java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lb.i.b(java.lang.String, java.lang.String):nb.a");
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0217 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // hb.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public nb.a<app.cash.paykit.core.models.analytics.EventStream2Response> c(java.util.List<java.lang.String> r12) {
        /*
            Method dump skipped, instruction units count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lb.i.c(java.util.List):nb.a");
    }

    public final String d() {
        return this.analyticsBaseUrl + "2.0/log/eventstream";
    }

    public final String e() {
        return this.baseUrl + "requests";
    }

    public final String f() {
        return this.baseUrl + "requests/";
    }

    public final void g(ib.b bVar) {
        this.analyticsEventDispatcher = bVar;
    }

    public /* synthetic */ i(String str, String str2, String str3, z zVar, rb.e eVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, zVar, (i11 & 16) != 0 ? new rb.e(0, 0L, 3, null) : eVar);
    }
}
