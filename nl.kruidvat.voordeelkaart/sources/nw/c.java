package nw;

import com.google.firebase.perf.util.l;
import java.io.IOException;
import lw.g;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* JADX INFO: compiled from: InstrumentApacheHttpResponseHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public class c<T> implements ResponseHandler<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ResponseHandler<? extends T> f55378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f55379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f55380c;

    public c(ResponseHandler<? extends T> responseHandler, l lVar, g gVar) {
        this.f55378a = responseHandler;
        this.f55379b = lVar;
        this.f55380c = gVar;
    }

    @Override // org.apache.http.client.ResponseHandler
    public T handleResponse(HttpResponse httpResponse) throws IOException {
        this.f55380c.J(this.f55379b.f());
        this.f55380c.z(httpResponse.getStatusLine().getStatusCode());
        Long lA = d.a(httpResponse);
        if (lA != null) {
            this.f55380c.H(lA.longValue());
        }
        String strB = d.b(httpResponse);
        if (strB != null) {
            this.f55380c.E(strB);
        }
        this.f55380c.e();
        return this.f55378a.handleResponse(httpResponse);
    }
}
