package e90;

import com.adyen.threeds2.R;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.user.User;
import d90.d;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.m;
import l30.z;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.utils.c0;
import v80.e;

/* JADX INFO: compiled from: FirebaseAnalyticsHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010&\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010 2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J%\u0010+\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010.\u001a\u0004\b/\u00100R\u001a\u00106\u001a\u0002028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u00103\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Le90/a;", "", "<init>", "()V", "", "isLoggedIn", "isLoyalty", "", "cardNumber", "currentPoints", "emailHash", "Ll30/j0;", "e", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "name", "value", "g", "(Ljava/lang/String;Ljava/lang/String;)V", "Lh80/a;", "event", "a", "(Lh80/a;)V", "Ld90/b;", "screen", "b", "(Ld90/b;)V", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "c", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)V", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "oldQuantity", "newQuantity", "index", "Lg80/c;", "itemListId", "h", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;IILjava/lang/Integer;Lg80/c;)V", "bucket1Consent", "bucket2Consent", "bucket3Consent", "d", "(ZZZ)V", "Lnl/kruidvat/customer/utils/c0;", "Ll30/m;", "getJsonMapper", "()Lnl/kruidvat/customer/utils/c0;", "jsonMapper", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "getFirebaseAnalytics$app_kvnProdRelease", "()Lcom/google/firebase/analytics/FirebaseAnalytics;", "firebaseAnalytics", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f25306a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final m jsonMapper = bk0.b.e(c0.class, null, null, 6, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final FirebaseAnalytics firebaseAnalytics = bu.a.a(com.google.firebase.c.f18974a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f25309d = 8;

    private a() {
    }

    private final void e(boolean isLoggedIn, boolean isLoyalty, String cardNumber, String currentPoints, String emailHash) {
        firebaseAnalytics.d(cardNumber);
        g("user_current_points", currentPoints);
        g("user_login_status", isLoggedIn ? "Logged" : "Anonymous");
        g("user_type", !isLoggedIn ? "Guest" : isLoyalty ? "Loyalty" : "E-shopper");
        g("user_email_hash", emailHash);
    }

    static /* synthetic */ void f(a aVar, boolean z11, boolean z12, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        if ((i11 & 16) != 0) {
            str3 = null;
        }
        aVar.e(z11, z12, str, str2, str3);
    }

    private final void g(String name, String value) {
        firebaseAnalytics.e(name, value);
    }

    public final void a(h80.a event) {
        s.i(event, "event");
        f90.a aVarB = b.b(event);
        if (aVarB != null) {
            firebaseAnalytics.a(aVarB.getName(), g80.b.f(aVarB.b()));
        }
    }

    public final void b(d90.b screen) {
        s.i(screen, "screen");
        String strB = d.b(screen);
        Map<String, String> mapC = d.c(screen);
        FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
        bu.b bVar = new bu.b();
        bVar.b("screen_name", strB);
        bVar.b("screen_class", "ContentView");
        for (Map.Entry<String, String> entry : mapC.entrySet()) {
            bVar.b(entry.getKey(), entry.getValue());
        }
        firebaseAnalytics2.a("screen_view", bVar.getF11413a());
    }

    public final void c(User user) {
        if (user == null) {
            f(this, false, false, null, null, null, 28, null);
            return;
        }
        boolean zE = s.e(user.getLoyalty(), Boolean.TRUE);
        LoyaltyInformation loyaltyInformation = user.getLoyaltyInformation();
        String cardNumber = loyaltyInformation != null ? loyaltyInformation.getCardNumber() : null;
        LoyaltyInformation loyaltyInformation2 = user.getLoyaltyInformation();
        f(this, true, zE, cardNumber, loyaltyInformation2 != null ? loyaltyInformation2.getPointsBalance() : null, null, 16, null);
    }

    public final void d(boolean bucket1Consent, boolean bucket2Consent, boolean bucket3Consent) {
        FirebaseAnalytics.a aVar = bucket1Consent ? FirebaseAnalytics.a.GRANTED : FirebaseAnalytics.a.DENIED;
        FirebaseAnalytics.a aVar2 = bucket2Consent ? FirebaseAnalytics.a.GRANTED : FirebaseAnalytics.a.DENIED;
        FirebaseAnalytics.a aVar3 = bucket3Consent ? FirebaseAnalytics.a.GRANTED : FirebaseAnalytics.a.DENIED;
        FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
        firebaseAnalytics2.c(r0.l(z.a(FirebaseAnalytics.b.ANALYTICS_STORAGE, aVar), z.a(FirebaseAnalytics.b.AD_STORAGE, aVar3), z.a(FirebaseAnalytics.b.AD_USER_DATA, aVar3), z.a(FirebaseAnalytics.b.AD_PERSONALIZATION, aVar3)));
        List listC = u.c();
        FirebaseAnalytics.a aVar4 = FirebaseAnalytics.a.GRANTED;
        if (aVar == aVar4) {
            listC.add("Bucket 1");
        }
        if (aVar2 == aVar4) {
            listC.add("Bucket 2");
        }
        if (aVar3 == aVar4) {
            listC.add("Bucket 3");
        }
        g("consent_buckets", u.C0(u.a(listC), ", ", null, null, 0, null, null, 62, null));
        if (bucket1Consent) {
            c(KVApp.INSTANCE.getUser());
        } else {
            c(null);
        }
        firebaseAnalytics2.b(bucket1Consent);
    }

    public final void h(Product product, int oldQuantity, int newQuantity, Integer index, g80.c itemListId) {
        s.i(product, "product");
        if (oldQuantity > newQuantity) {
            a(new e(product, oldQuantity - newQuantity, index, itemListId, null, null, 48, null));
        } else {
            a(new v80.a(product, newQuantity - oldQuantity, index, itemListId, null, null, 48, null));
        }
    }
}
