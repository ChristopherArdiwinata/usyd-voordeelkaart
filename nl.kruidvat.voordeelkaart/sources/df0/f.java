package df0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import jf0.m0;
import jf0.n0;
import jf0.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import ve0.a0;
import ve0.b0;
import ve0.d0;
import ve0.u;
import ve0.z;

/* JADX INFO: compiled from: Http2ExchangeCodec.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0018B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0013H\u0016¢\u0006\u0004\b%\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010/R\u0016\u00102\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00101¨\u00063"}, d2 = {"Ldf0/f;", "Lbf0/d;", "Lve0/z;", "client", "Laf0/f;", "connection", "Lbf0/g;", "chain", "Ldf0/e;", "http2Connection", "<init>", "(Lve0/z;Laf0/f;Lbf0/g;Ldf0/e;)V", "Lve0/b0;", "request", "", "contentLength", "Ljf0/m0;", "c", "(Lve0/b0;J)Ljf0/m0;", "Ll30/j0;", "g", "(Lve0/b0;)V", "h", "()V", "a", "", "expectContinue", "Lve0/d0$a;", "f", "(Z)Lve0/d0$a;", "Lve0/d0;", "response", "e", "(Lve0/d0;)J", "Ljf0/n0;", "d", "(Lve0/d0;)Ljf0/n0;", "cancel", "Laf0/f;", "b", "()Laf0/f;", "Lbf0/g;", "Ldf0/e;", "Ldf0/h;", "Ldf0/h;", "stream", "Lve0/a0;", "Lve0/a0;", "protocol", "Z", "canceled", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f implements bf0.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List<String> f24189h = we0.d.w("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List<String> f24190i = we0.d.w("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final af0.f connection;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bf0.g chain;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final e http2Connection;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private volatile h stream;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final a0 protocol;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private volatile boolean canceled;

    /* JADX INFO: renamed from: df0.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Http2ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0013R\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013¨\u0006\u001e"}, d2 = {"Ldf0/f$a;", "", "<init>", "()V", "Lve0/b0;", "request", "", "Ldf0/b;", "a", "(Lve0/b0;)Ljava/util/List;", "Lve0/u;", "headerBlock", "Lve0/a0;", "protocol", "Lve0/d0$a;", "b", "(Lve0/u;Lve0/a0;)Lve0/d0$a;", "", "CONNECTION", "Ljava/lang/String;", "ENCODING", "HOST", "HTTP_2_SKIPPED_REQUEST_HEADERS", "Ljava/util/List;", "HTTP_2_SKIPPED_RESPONSE_HEADERS", "KEEP_ALIVE", "PROXY_CONNECTION", "TE", "TRANSFER_ENCODING", "UPGRADE", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<b> a(b0 request) {
            s.i(request, "request");
            u headers = request.getHeaders();
            ArrayList arrayList = new ArrayList(headers.size() + 4);
            arrayList.add(new b(b.f24088g, request.getMethod()));
            arrayList.add(new b(b.f24089h, bf0.i.f10342a.c(request.getUrl())));
            String strD = request.d("Host");
            if (strD != null) {
                arrayList.add(new b(b.f24091j, strD));
            }
            arrayList.add(new b(b.f24090i, request.getUrl().getCom.adyen.checkout.components.core.paymentmethod.CardPaymentMethod.PAYMENT_METHOD_TYPE java.lang.String()));
            int size = headers.size();
            for (int i11 = 0; i11 < size; i11++) {
                String strC = headers.c(i11);
                Locale US = Locale.US;
                s.h(US, "US");
                String lowerCase = strC.toLowerCase(US);
                s.h(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (!f.f24189h.contains(lowerCase) || (s.e(lowerCase, "te") && s.e(headers.g(i11), "trailers"))) {
                    arrayList.add(new b(lowerCase, headers.g(i11)));
                }
            }
            return arrayList;
        }

        public final d0.a b(u headerBlock, a0 protocol) throws IOException {
            s.i(headerBlock, "headerBlock");
            s.i(protocol, "protocol");
            u.a aVar = new u.a();
            int size = headerBlock.size();
            bf0.k kVarA = null;
            for (int i11 = 0; i11 < size; i11++) {
                String strC = headerBlock.c(i11);
                String strG = headerBlock.g(i11);
                if (s.e(strC, ":status")) {
                    kVarA = bf0.k.INSTANCE.a("HTTP/1.1 " + strG);
                } else if (!f.f24190i.contains(strC)) {
                    aVar.d(strC, strG);
                }
            }
            if (kVarA != null) {
                return new d0.a().p(protocol).g(kVarA.code).m(kVarA.message).k(aVar.f());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        private Companion() {
        }
    }

    public f(z client, af0.f connection, bf0.g chain, e http2Connection) {
        s.i(client, "client");
        s.i(connection, "connection");
        s.i(chain, "chain");
        s.i(http2Connection, "http2Connection");
        this.connection = connection;
        this.chain = chain;
        this.http2Connection = http2Connection;
        List<a0> listY = client.y();
        a0 a0Var = a0.H2_PRIOR_KNOWLEDGE;
        this.protocol = listY.contains(a0Var) ? a0Var : a0.HTTP_2;
    }

    @Override // bf0.d
    public void a() throws IOException {
        h hVar = this.stream;
        s.f(hVar);
        hVar.n().close();
    }

    @Override // bf0.d
    /* JADX INFO: renamed from: b, reason: from getter */
    public af0.f getConnection() {
        return this.connection;
    }

    @Override // bf0.d
    public m0 c(b0 request, long contentLength) {
        s.i(request, "request");
        h hVar = this.stream;
        s.f(hVar);
        return hVar.n();
    }

    @Override // bf0.d
    public void cancel() {
        this.canceled = true;
        h hVar = this.stream;
        if (hVar != null) {
            hVar.f(a.CANCEL);
        }
    }

    @Override // bf0.d
    public n0 d(d0 response) {
        s.i(response, "response");
        h hVar = this.stream;
        s.f(hVar);
        return hVar.getSource();
    }

    @Override // bf0.d
    public long e(d0 response) {
        s.i(response, "response");
        if (bf0.e.b(response)) {
            return we0.d.v(response);
        }
        return 0L;
    }

    @Override // bf0.d
    public d0.a f(boolean expectContinue) throws IOException {
        h hVar = this.stream;
        if (hVar == null) {
            throw new IOException("stream wasn't created");
        }
        d0.a aVarB = INSTANCE.b(hVar.C(), this.protocol);
        if (expectContinue && aVarB.getCode() == 100) {
            return null;
        }
        return aVarB;
    }

    @Override // bf0.d
    public void g(b0 request) throws IOException {
        s.i(request, "request");
        if (this.stream != null) {
            return;
        }
        this.stream = this.http2Connection.T1(INSTANCE.a(request), request.getBody() != null);
        if (this.canceled) {
            h hVar = this.stream;
            s.f(hVar);
            hVar.f(a.CANCEL);
            throw new IOException("Canceled");
        }
        h hVar2 = this.stream;
        s.f(hVar2);
        o0 o0VarV = hVar2.v();
        long readTimeoutMillis = this.chain.getReadTimeoutMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        o0VarV.g(readTimeoutMillis, timeUnit);
        h hVar3 = this.stream;
        s.f(hVar3);
        hVar3.E().g(this.chain.getWriteTimeoutMillis(), timeUnit);
    }

    @Override // bf0.d
    public void h() throws IOException {
        this.http2Connection.flush();
    }
}
