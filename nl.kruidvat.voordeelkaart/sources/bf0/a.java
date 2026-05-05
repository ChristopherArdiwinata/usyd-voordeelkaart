package bf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.List;
import jf0.p;
import jf0.z;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import ve0.b0;
import ve0.c0;
import ve0.d0;
import ve0.e0;
import ve0.m;
import ve0.n;
import ve0.w;
import ve0.x;
import x60.r;

/* JADX INFO: compiled from: BridgeInterceptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011¨\u0006\u0012"}, d2 = {"Lbf0/a;", "Lve0/w;", "Lve0/n;", "cookieJar", "<init>", "(Lve0/n;)V", "", "Lve0/m;", "cookies", "", "a", "(Ljava/util/List;)Ljava/lang/String;", "Lve0/w$a;", "chain", "Lve0/d0;", "intercept", "(Lve0/w$a;)Lve0/d0;", "Lve0/n;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final n cookieJar;

    public a(n cookieJar) {
        s.i(cookieJar, "cookieJar");
        this.cookieJar = cookieJar;
    }

    private final String a(List<m> cookies) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        for (Object obj : cookies) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                u.x();
            }
            m mVar = (m) obj;
            if (i11 > 0) {
                sb2.append("; ");
            }
            sb2.append(mVar.getName());
            sb2.append('=');
            sb2.append(mVar.getValue());
            i11 = i12;
        }
        String string = sb2.toString();
        s.h(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // ve0.w
    public d0 intercept(w.a chain) throws IOException {
        e0 body;
        s.i(chain, "chain");
        b0 request = chain.getRequest();
        b0.a aVarH = request.h();
        c0 body2 = request.getBody();
        if (body2 != null) {
            x contentType = body2.getContentType();
            if (contentType != null) {
                aVarH.d("Content-Type", contentType.getMediaType());
            }
            long jContentLength = body2.contentLength();
            if (jContentLength != -1) {
                aVarH.d("Content-Length", String.valueOf(jContentLength));
                aVarH.i("Transfer-Encoding");
            } else {
                aVarH.d("Transfer-Encoding", "chunked");
                aVarH.i("Content-Length");
            }
        }
        boolean z11 = false;
        if (request.d("Host") == null) {
            aVarH.d("Host", we0.d.R(request.getUrl(), false, 1, null));
        }
        if (request.d("Connection") == null) {
            aVarH.d("Connection", "Keep-Alive");
        }
        if (request.d("Accept-Encoding") == null && request.d("Range") == null) {
            aVarH.d("Accept-Encoding", "gzip");
            z11 = true;
        }
        List<m> listA = this.cookieJar.a(request.getUrl());
        if (!listA.isEmpty()) {
            aVarH.d("Cookie", a(listA));
        }
        if (request.d("User-Agent") == null) {
            aVarH.d("User-Agent", "okhttp/4.12.0");
        }
        d0 d0VarA = chain.a(aVarH.b());
        e.f(this.cookieJar, request.getUrl(), d0VarA.getHeaders());
        d0.a aVarR = d0VarA.b0().r(request);
        if (z11 && r.H("gzip", d0.E(d0VarA, "Content-Encoding", null, 2, null), true) && e.b(d0VarA) && (body = d0VarA.getBody()) != null) {
            p pVar = new p(body.getSource());
            aVarR.k(d0VarA.getHeaders().d().h("Content-Encoding").h("Content-Length").f());
            aVarR.b(new h(d0.E(d0VarA, "Content-Type", null, 2, null), -1L, z.c(pVar)));
        }
        return aVarR.c();
    }
}
