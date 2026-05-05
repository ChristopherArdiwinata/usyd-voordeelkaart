package ff;

import com.adyen.checkout.components.core.paymentmethod.IssuerListPaymentMethod;
import com.adyen.threeds2.R;
import ff.a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GenericEvents.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJA\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lff/j;", "", "<init>", "()V", "", "component", "", "isStoredPaymentMethod", "brand", "", "configData", "Lff/a$b;", "g", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/Map;)Lff/a$b;", "target", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lff/a$b;", IssuerListPaymentMethod.ISSUER, "i", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lff/a$b;", "d", "(Ljava/lang/String;Ljava/lang/String;)Lff/a$b;", "Lff/a$c;", "k", "(Ljava/lang/String;)Lff/a$c;", "subType", "message", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lff/a$c;", "Lff/i;", "event", "Lff/a$a;", "e", "(Ljava/lang/String;Lff/i;Ljava/lang/String;Ljava/lang/String;)Lff/a$a;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f30326a = new j();

    private j() {
    }

    public static /* synthetic */ a.Log b(j jVar, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        return jVar.a(str, str2, str3);
    }

    public static /* synthetic */ a.Error f(j jVar, String str, i iVar, String str2, String str3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        if ((i11 & 8) != 0) {
            str3 = null;
        }
        return jVar.e(str, iVar, str2, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a.Info h(j jVar, String str, Boolean bool, String str2, Map map, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            bool = null;
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        if ((i11 & 8) != 0) {
            map = null;
        }
        return jVar.g(str, bool, str2, map);
    }

    public static /* synthetic */ a.Info j(j jVar, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        if ((i11 & 8) != 0) {
            str4 = null;
        }
        return jVar.i(str, str2, str3, str4);
    }

    public final a.Log a(String component, String subType, String message) {
        s.i(component, "component");
        s.i(subType, "subType");
        return new a.Log(null, 0L, false, component, a.Log.EnumC0417a.ACTION, subType, null, null, message, 199, null);
    }

    public final a.Info c(String component, String target, String brand, Map<String, String> configData) {
        s.i(component, "component");
        s.i(target, "target");
        return new a.Info(null, 0L, false, component, a.Info.EnumC0416a.DISPLAYED, target, null, brand, null, null, null, configData, 1863, null);
    }

    public final a.Info d(String component, String target) {
        s.i(component, "component");
        s.i(target, "target");
        return new a.Info(null, 0L, false, component, a.Info.EnumC0416a.DOWNLOAD, target, null, null, null, null, null, null, 4039, null);
    }

    public final a.Error e(String component, i event, String target, String message) {
        s.i(component, "component");
        s.i(event, "event");
        return new a.Error(null, 0L, false, component, event.getErrorType(), event.getErrorCode(), target, message, 7, null);
    }

    public final a.Info g(String component, Boolean isStoredPaymentMethod, String brand, Map<String, String> configData) {
        s.i(component, "component");
        return new a.Info(null, 0L, false, component, a.Info.EnumC0416a.RENDERED, null, isStoredPaymentMethod, brand, null, null, null, configData, 1831, null);
    }

    public final a.Info i(String component, String target, String issuer, String brand) {
        s.i(component, "component");
        s.i(target, "target");
        return new a.Info(null, 0L, false, component, a.Info.EnumC0416a.SELECTED, target, null, brand, issuer, null, null, null, 3655, null);
    }

    public final a.Log k(String component) {
        s.i(component, "component");
        return new a.Log(null, 0L, false, component, a.Log.EnumC0417a.SUBMIT, null, null, null, null, 487, null);
    }
}
