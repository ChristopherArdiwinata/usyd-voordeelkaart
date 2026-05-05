package bf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.net.ProtocolException;
import jf0.z;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import okhttp3.internal.http2.ConnectionShutdownException;
import ve0.b0;
import ve0.c0;
import ve0.d0;
import ve0.e0;
import ve0.w;
import x60.r;

/* JADX INFO: compiled from: CallServerInterceptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lbf0/b;", "Lve0/w;", "", "forWebSocket", "<init>", "(Z)V", "", "code", "a", "(I)Z", "Lve0/w$a;", "chain", "Lve0/d0;", "intercept", "(Lve0/w$a;)Lve0/d0;", "Z", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean forWebSocket;

    public b(boolean z11) {
        this.forWebSocket = z11;
    }

    private final boolean a(int code) {
        if (code == 100) {
            return true;
        }
        return 102 <= code && code < 200;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, ve0.d0$a] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v4, types: [ve0.d0$a] */
    @Override // ve0.w
    public d0 intercept(w.a chain) throws IOException {
        boolean z11;
        ?? r92;
        ?? Q;
        d0.a aVar;
        s.i(chain, "chain");
        g gVar = (g) chain;
        af0.c exchange = gVar.getExchange();
        s.f(exchange);
        b0 b0VarJ = gVar.j();
        c0 body = b0VarJ.getBody();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            exchange.u(b0VarJ);
            ?? A = f.a(b0VarJ.getMethod());
            try {
                if (A == 0 || body == null) {
                    exchange.o();
                    z11 = true;
                    A = 0;
                } else {
                    if (r.H("100-continue", b0VarJ.d("Expect"), true)) {
                        exchange.f();
                        d0.a aVarQ = exchange.q(true);
                        try {
                            exchange.s();
                            z11 = false;
                            aVar = aVarQ;
                        } catch (IOException e11) {
                            e = e11;
                            z11 = true;
                            r92 = aVarQ;
                            if (e instanceof ConnectionShutdownException) {
                                throw e;
                            }
                            Q = r92;
                            if (!exchange.getHasFailure()) {
                                throw e;
                            }
                        }
                    } else {
                        z11 = true;
                        aVar = null;
                    }
                    if (aVar != null) {
                        exchange.o();
                        A = aVar;
                        if (!exchange.getConnection().w()) {
                            exchange.n();
                            A = aVar;
                        }
                    } else if (body.isDuplex()) {
                        exchange.f();
                        body.writeTo(z.b(exchange.c(b0VarJ, true)));
                        A = aVar;
                    } else {
                        jf0.f fVarB = z.b(exchange.c(b0VarJ, false));
                        body.writeTo(fVarB);
                        fVarB.close();
                        A = aVar;
                    }
                }
                if (body == null || !body.isDuplex()) {
                    exchange.e();
                }
                e = null;
                Q = A;
            } catch (IOException e12) {
                e = e12;
                r92 = A;
            }
        } catch (IOException e13) {
            e = e13;
            z11 = true;
            r92 = 0;
        }
        if (Q == 0) {
            try {
                Q = exchange.q(false);
                s.f(Q);
                if (z11) {
                    exchange.s();
                    z11 = false;
                }
            } catch (IOException e14) {
                if (e == null) {
                    throw e14;
                }
                l30.g.a(e, e14);
                throw e;
            }
        }
        d0 d0VarC = Q.r(b0VarJ).i(exchange.getConnection().getHandshake()).s(jCurrentTimeMillis).q(System.currentTimeMillis()).c();
        int code = d0VarC.getCode();
        if (a(code)) {
            d0.a aVarQ2 = exchange.q(false);
            s.f(aVarQ2);
            if (z11) {
                exchange.s();
            }
            d0VarC = aVarQ2.r(b0VarJ).i(exchange.getConnection().getHandshake()).s(jCurrentTimeMillis).q(System.currentTimeMillis()).c();
            code = d0VarC.getCode();
        }
        exchange.r(d0VarC);
        d0 d0VarC2 = (this.forWebSocket && code == 101) ? d0VarC.b0().b(we0.d.f84110c).c() : d0VarC.b0().b(exchange.p(d0VarC)).c();
        if (r.H("close", d0VarC2.getRequest().d("Connection"), true) || r.H("close", d0.E(d0VarC2, "Connection", null, 2, null), true)) {
            exchange.n();
        }
        if (code == 204 || code == 205) {
            e0 body2 = d0VarC2.getBody();
            if ((body2 != null ? body2.getContentLength() : -1L) > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("HTTP ");
                sb2.append(code);
                sb2.append(" had non-zero Content-Length: ");
                e0 body3 = d0VarC2.getBody();
                sb2.append(body3 != null ? Long.valueOf(body3.getContentLength()) : null);
                throw new ProtocolException(sb2.toString());
            }
        }
        return d0VarC2;
    }
}
