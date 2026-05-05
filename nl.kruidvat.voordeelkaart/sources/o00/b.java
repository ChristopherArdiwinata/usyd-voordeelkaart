package o00;

import com.adyen.threeds2.R;
import com.google.gson.GsonBuilder;
import gk0.z;
import if0.a;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ve0.b0;
import ve0.d0;
import ve0.w;
import ve0.z;
import x60.r;

/* JADX INFO: compiled from: ConfigRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lo00/b;", "", "", "userAgent", "<init>", "(Ljava/lang/String;)V", "Lo00/a;", "b", "(Ljava/lang/String;)Lo00/a;", "Lve0/z$a;", "a", "(Ljava/lang/String;)Lve0/z$a;", "Lo00/a;", "c", "()Lo00/a;", "service", "lib"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o00.a service;

    /* JADX INFO: compiled from: ConfigRepository.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"o00/b$a", "Lve0/w;", "Lve0/w$a;", "chain", "Lve0/d0;", "intercept", "(Lve0/w$a;)Lve0/d0;", "lib"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f55425a;

        a(String str) {
            this.f55425a = str;
        }

        @Override // ve0.w
        public d0 intercept(w.a chain) {
            s.i(chain, "chain");
            b0.a aVarH = chain.getRequest().h();
            aVarH.a("User-Agent", this.f55425a);
            return chain.a(aVarH.b());
        }
    }

    public b(String str) {
        this.service = b(str);
    }

    private final z.a a(String userAgent) {
        z.a aVar = new z.a();
        new CookieManager().setCookiePolicy(CookiePolicy.ACCEPT_ALL);
        if0.a aVar2 = new if0.a(null, 1, null);
        aVar2.b(a.EnumC0547a.BODY);
        aVar.L().add(aVar2);
        if (userAgent != null && !r.q0(userAgent)) {
            aVar.K().add(new a(userAgent));
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.e(30L, timeUnit);
        aVar.M(60L, timeUnit);
        aVar.O(60L, timeUnit);
        return aVar;
    }

    private final o00.a b(String userAgent) {
        z.b bVarF = new z.b().b("https://www.ovolab.com/").f(a(userAgent).c());
        bVarF.a(hk0.a.f(new GsonBuilder().create()));
        Object objB = bVarF.d().b(o00.a.class);
        s.h(objB, "create(...)");
        return (o00.a) objB;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final o00.a getService() {
        return this.service;
    }
}
