package y00;

import com.adyen.threeds2.R;
import if0.a;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import ve0.z;

/* JADX INFO: compiled from: BaseOKHttpClient.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ly00/b;", "", "<init>", "()V", "Lve0/z$a;", "a", "()Lve0/z$a;", "Lve0/z;", "b", "()Lve0/z;", "taggstar_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    private final z.a a() {
        z.a aVar = new z.a();
        new CookieManager().setCookiePolicy(CookiePolicy.ACCEPT_ALL);
        if0.a aVar2 = new if0.a(null, 1, null);
        aVar2.b(a.EnumC0547a.BODY);
        aVar.L().add(aVar2);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.e(30L, timeUnit);
        aVar.M(60L, timeUnit);
        aVar.O(60L, timeUnit);
        return aVar;
    }

    public final z b() {
        return a().c();
    }
}
