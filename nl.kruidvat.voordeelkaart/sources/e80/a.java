package e80;

import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustEvent;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: AdjustAnalyticsHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\nJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Le80/a;", "", "<init>", "()V", "", "userID", "", "isLoyalty", "Ll30/j0;", "d", "(Ljava/lang/String;Z)V", "a", "(Ljava/lang/String;)V", "b", "", "revenue", "c", "(D)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f25052a = new a();

    private a() {
    }

    public final void a(String userID) {
        s.i(userID, "userID");
        String str = (String) KVApp.INSTANCE.get().E(aa0.a.AdjustActivateMemberCardEventTokenKey);
        if (str == null) {
            return;
        }
        AdjustEvent adjustEvent = new AdjustEvent(str);
        adjustEvent.addPartnerParameter("user_id", userID);
        adjustEvent.addPartnerParameter("user_type", b.LOYALTY.getValue());
        Adjust.trackEvent(adjustEvent);
    }

    public final void b(String userID, boolean isLoyalty) {
        String str = (String) KVApp.INSTANCE.get().E(aa0.a.AdjustLoginEventTokenKey);
        if (str == null) {
            return;
        }
        b bVar = !isLoyalty ? b.E_SHOPPER : b.LOYALTY;
        AdjustEvent adjustEvent = new AdjustEvent(str);
        adjustEvent.addPartnerParameter("user_id", userID);
        adjustEvent.addPartnerParameter("user_type", bVar.getValue());
        Adjust.trackEvent(adjustEvent);
    }

    public final void c(double revenue) {
        String str = (String) KVApp.INSTANCE.get().E(aa0.a.AdjustPurchaseEventTokenKey);
        if (str == null) {
            return;
        }
        AdjustEvent adjustEvent = new AdjustEvent(str);
        adjustEvent.setRevenue(revenue, "EUR");
        Adjust.trackEvent(adjustEvent);
    }

    public final void d(String userID, boolean isLoyalty) {
        String str = (String) KVApp.INSTANCE.get().E(aa0.a.AdjustSignUpEventTokenKey);
        if (str == null) {
            return;
        }
        AdjustEvent adjustEvent = new AdjustEvent(str);
        b bVar = !isLoyalty ? b.E_SHOPPER : b.LOYALTY;
        adjustEvent.addPartnerParameter("user_id", userID);
        adjustEvent.addPartnerParameter("user_type", bVar.getValue());
        Adjust.trackEvent(adjustEvent);
    }
}
