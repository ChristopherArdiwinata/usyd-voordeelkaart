package ye0;

import com.adyen.threeds2.R;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import ve0.a0;
import ve0.b0;
import ve0.c;
import ve0.d0;
import ve0.e;
import ve0.e0;
import ve0.u;
import ve0.w;
import we0.d;
import x60.r;
import ye0.b;

/* JADX INFO: compiled from: CacheInterceptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lye0/a;", "Lve0/w;", "Lve0/c;", "cache", "<init>", "(Lve0/c;)V", "Lve0/w$a;", "chain", "Lve0/d0;", "intercept", "(Lve0/w$a;)Lve0/d0;", "a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ye0.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: CacheInterceptor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lye0/a$a;", "", "<init>", "()V", "Lve0/d0;", "response", "f", "(Lve0/d0;)Lve0/d0;", "Lve0/u;", "cachedHeaders", "networkHeaders", "c", "(Lve0/u;Lve0/u;)Lve0/u;", "", "fieldName", "", "e", "(Ljava/lang/String;)Z", "d", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final u c(u cachedHeaders, u networkHeaders) {
            u.a aVar = new u.a();
            int size = cachedHeaders.size();
            for (int i11 = 0; i11 < size; i11++) {
                String strC = cachedHeaders.c(i11);
                String strG = cachedHeaders.g(i11);
                if ((!r.H("Warning", strC, true) || !r.V(strG, "1", false, 2, null)) && (d(strC) || !e(strC) || networkHeaders.b(strC) == null)) {
                    aVar.d(strC, strG);
                }
            }
            int size2 = networkHeaders.size();
            for (int i12 = 0; i12 < size2; i12++) {
                String strC2 = networkHeaders.c(i12);
                if (!d(strC2) && e(strC2)) {
                    aVar.d(strC2, networkHeaders.g(i12));
                }
            }
            return aVar.f();
        }

        private final boolean d(String fieldName) {
            return r.H("Content-Length", fieldName, true) || r.H("Content-Encoding", fieldName, true) || r.H("Content-Type", fieldName, true);
        }

        private final boolean e(String fieldName) {
            return (r.H("Connection", fieldName, true) || r.H("Keep-Alive", fieldName, true) || r.H("Proxy-Authenticate", fieldName, true) || r.H("Proxy-Authorization", fieldName, true) || r.H("TE", fieldName, true) || r.H("Trailers", fieldName, true) || r.H("Transfer-Encoding", fieldName, true) || r.H("Upgrade", fieldName, true)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final d0 f(d0 response) {
            return (response != null ? response.getBody() : null) != null ? response.b0().b(null).c() : response;
        }

        private Companion() {
        }
    }

    public a(c cVar) {
    }

    @Override // ve0.w
    public d0 intercept(w.a chain) throws IOException {
        ve0.r eventListener;
        s.i(chain, "chain");
        e eVarCall = chain.call();
        b bVarB = new b.C1326b(System.currentTimeMillis(), chain.getRequest(), null).b();
        b0 b0VarB = bVarB.getNetworkRequest();
        d0 d0VarA = bVarB.getCacheResponse();
        af0.e eVar = eVarCall instanceof af0.e ? (af0.e) eVarCall : null;
        if (eVar == null || (eventListener = eVar.getEventListener()) == null) {
            eventListener = ve0.r.f80856b;
        }
        if (b0VarB == null && d0VarA == null) {
            d0 d0VarC = new d0.a().r(chain.getRequest()).p(a0.HTTP_1_1).g(504).m("Unsatisfiable Request (only-if-cached)").b(d.f84110c).s(-1L).q(System.currentTimeMillis()).c();
            eventListener.z(eVarCall, d0VarC);
            return d0VarC;
        }
        if (b0VarB == null) {
            s.f(d0VarA);
            d0 d0VarC2 = d0VarA.b0().d(INSTANCE.f(d0VarA)).c();
            eventListener.b(eVarCall, d0VarC2);
            return d0VarC2;
        }
        if (d0VarA != null) {
            eventListener.a(eVarCall, d0VarA);
        }
        d0 d0VarA2 = chain.a(b0VarB);
        if (d0VarA != null) {
            if (d0VarA2 != null && d0VarA2.getCode() == 304) {
                d0.a aVarB0 = d0VarA.b0();
                Companion companion = INSTANCE;
                aVarB0.k(companion.c(d0VarA.getHeaders(), d0VarA2.getHeaders())).s(d0VarA2.getSentRequestAtMillis()).q(d0VarA2.getReceivedResponseAtMillis()).d(companion.f(d0VarA)).n(companion.f(d0VarA2)).c();
                e0 body = d0VarA2.getBody();
                s.f(body);
                body.close();
                s.f(null);
                throw null;
            }
            e0 body2 = d0VarA.getBody();
            if (body2 != null) {
                d.m(body2);
            }
        }
        s.f(d0VarA2);
        d0.a aVarB02 = d0VarA2.b0();
        Companion companion2 = INSTANCE;
        return aVarB02.d(companion2.f(d0VarA)).n(companion2.f(d0VarA2)).c();
    }
}
