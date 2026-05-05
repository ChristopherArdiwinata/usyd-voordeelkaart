package tf;

import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.auth.AppHeadersInterceptor;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.m;
import l30.n;
import l30.z;

/* JADX INFO: compiled from: HttpClientFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\fR\u001b\u0010\u0012\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, d2 = {"Ltf/d;", "", "<init>", "()V", "Lcom/adyen/checkout/core/Environment;", "environment", "Ltf/b;", "b", "(Lcom/adyen/checkout/core/Environment;)Ltf/b;", "a", "", "", "Ljava/util/Map;", "defaultHeaders", "Lve0/z;", "c", "Ll30/m;", "()Lve0/z;", "okHttpClient", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f73714a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final Map<String, String> defaultHeaders = r0.f(z.a("Content-Type", AppHeadersInterceptor.ACCEPT_HEADER_VALUE));

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final m okHttpClient = n.b(a.f73717b);

    /* JADX INFO: compiled from: HttpClientFactory.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lve0/z;", "a", "()Lve0/z;"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements z30.a<ve0.z> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f73717b = new a();

        a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ve0.z invoke() {
            return new ve0.z();
        }
    }

    private d() {
    }

    private final ve0.z c() {
        return (ve0.z) okHttpClient.getValue();
    }

    public final b a(Environment environment) {
        s.i(environment, "environment");
        ve0.z zVarC = c();
        String string = environment.getCheckoutAnalyticsBaseUrl().toString();
        s.h(string, "toString(...)");
        return new e(zVarC, string, defaultHeaders);
    }

    public final b b(Environment environment) {
        s.i(environment, "environment");
        ve0.z zVarC = c();
        String string = environment.getCheckoutShopperBaseUrl().toString();
        s.h(string, "toString(...)");
        return new e(zVarC, string, defaultHeaders);
    }
}
