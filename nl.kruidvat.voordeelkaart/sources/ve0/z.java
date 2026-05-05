package ve0;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import ef0.h;
import hf0.c;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ve0.e;
import ve0.r;

/* JADX INFO: compiled from: OkHttpClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 \u0090\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u000e\u0016B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00108G¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158G¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8G¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8G¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010 R\u0017\u0010*\u001a\u00020%8G¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u00100\u001a\u00020+8G¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u00105\u001a\u0002018G¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b\"\u00104R\u0017\u00108\u001a\u00020+8G¢\u0006\f\n\u0004\b6\u0010-\u001a\u0004\b7\u0010/R\u0017\u0010;\u001a\u00020+8G¢\u0006\f\n\u0004\b9\u0010-\u001a\u0004\b:\u0010/R\u0017\u0010A\u001a\u00020<8G¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010G\u001a\u00020B8G¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010L\u001a\u0004\u0018\u00010H8G¢\u0006\f\n\u0004\b\u0018\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010R\u001a\u00020M8G¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010T\u001a\u0002018G¢\u0006\f\n\u0004\b?\u00103\u001a\u0004\bS\u00104R\u0017\u0010Y\u001a\u00020U8G¢\u0006\f\n\u0004\b\u0012\u0010V\u001a\u0004\bW\u0010XR\u0016\u0010\\\u001a\u0004\u0018\u00010Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010[R\u0019\u0010_\u001a\u0004\u0018\u00010]8G¢\u0006\f\n\u0004\b(\u0010^\u001a\u0004\b_\u0010`R\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020a0\u001b8G¢\u0006\f\n\u0004\b7\u0010\u001e\u001a\u0004\bN\u0010 R\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020c0\u001b8G¢\u0006\f\n\u0004\bd\u0010\u001e\u001a\u0004\be\u0010 R\u0017\u0010k\u001a\u00020g8G¢\u0006\f\n\u0004\be\u0010h\u001a\u0004\bi\u0010jR\u0017\u0010p\u001a\u00020l8G¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\b=\u0010oR\u0019\u0010s\u001a\u0004\u0018\u00010q8G¢\u0006\f\n\u0004\bS\u0010r\u001a\u0004\bs\u0010tR\u0017\u0010x\u001a\u00020u8G¢\u0006\f\n\u0004\bP\u0010v\u001a\u0004\b9\u0010wR\u0017\u0010z\u001a\u00020u8G¢\u0006\f\n\u0004\by\u0010v\u001a\u0004\bC\u0010wR\u0017\u0010{\u001a\u00020u8G¢\u0006\f\n\u0004\b.\u0010v\u001a\u0004\by\u0010wR\u0017\u0010}\u001a\u00020u8G¢\u0006\f\n\u0004\bW\u0010v\u001a\u0004\b|\u0010wR\u0017\u0010~\u001a\u00020u8G¢\u0006\f\n\u0004\b\n\u0010v\u001a\u0004\bd\u0010wR\u001b\u0010\u0081\u0001\u001a\u00020\u007f8G¢\u0006\u000f\n\u0005\b\u0080\u0001\u0010|\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001d\u0010\u0088\u0001\u001a\u00030\u0083\u00018\u0006¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001e\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018G¢\u0006\u000f\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0005\b&\u0010\u008c\u0001R\u0014\u0010\u008f\u0001\u001a\u00020Z8G¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0091\u0001"}, d2 = {"Lve0/z;", "", "Lve0/e$a;", "", "Lve0/z$a;", "builder", "<init>", "(Lve0/z$a;)V", "()V", "Ll30/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Lve0/b0;", "request", "Lve0/e;", "a", "(Lve0/b0;)Lve0/e;", "Lve0/p;", "Lve0/p;", "o", "()Lve0/p;", "dispatcher", "Lve0/k;", "b", "Lve0/k;", "l", "()Lve0/k;", "connectionPool", "", "Lve0/w;", "c", "Ljava/util/List;", "v", "()Ljava/util/List;", "interceptors", "d", "w", "networkInterceptors", "Lve0/r$c;", "e", "Lve0/r$c;", "q", "()Lve0/r$c;", "eventListenerFactory", "", "f", "Z", "E", "()Z", "retryOnConnectionFailure", "Lve0/b;", "g", "Lve0/b;", "()Lve0/b;", "authenticator", "h", "r", "followRedirects", "i", "s", "followSslRedirects", "Lve0/n;", "j", "Lve0/n;", "n", "()Lve0/n;", "cookieJar", "Lve0/q;", "k", "Lve0/q;", "p", "()Lve0/q;", "dns", "Ljava/net/Proxy;", "Ljava/net/Proxy;", "z", "()Ljava/net/Proxy;", "proxy", "Ljava/net/ProxySelector;", "m", "Ljava/net/ProxySelector;", "C", "()Ljava/net/ProxySelector;", "proxySelector", "B", "proxyAuthenticator", "Ljavax/net/SocketFactory;", "Ljavax/net/SocketFactory;", "F", "()Ljavax/net/SocketFactory;", "socketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactoryOrNull", "Ljavax/net/ssl/X509TrustManager;", "Ljavax/net/ssl/X509TrustManager;", "x509TrustManager", "()Ljavax/net/ssl/X509TrustManager;", "Lve0/l;", "connectionSpecs", "Lve0/a0;", "x", "y", "protocols", "Ljavax/net/ssl/HostnameVerifier;", "Ljavax/net/ssl/HostnameVerifier;", "u", "()Ljavax/net/ssl/HostnameVerifier;", "hostnameVerifier", "Lve0/g;", "A", "Lve0/g;", "()Lve0/g;", "certificatePinner", "Lhf0/c;", "Lhf0/c;", "certificateChainCleaner", "()Lhf0/c;", "", "I", "()I", "callTimeoutMillis", m20.a.f49006c, "connectTimeoutMillis", "readTimeoutMillis", "J", "writeTimeoutMillis", "pingIntervalMillis", "", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "minWebSocketMessageToCompress", "()J", "Laf0/h;", "M", "Laf0/h;", "t", "()Laf0/h;", "routeDatabase", "Lve0/c;", "cache", "Lve0/c;", "()Lve0/c;", "G", "()Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactory", "N", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class z implements Cloneable, e.a {

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<a0> Q = we0.d.w(a0.HTTP_2, a0.HTTP_1_1);
    private static final List<l> X = we0.d.w(l.f80816i, l.f80818k);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final g certificatePinner;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final hf0.c certificateChainCleaner;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final int callTimeoutMillis;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final int connectTimeoutMillis;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final int readTimeoutMillis;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final int writeTimeoutMillis;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final int pingIntervalMillis;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final long minWebSocketMessageToCompress;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final af0.h routeDatabase;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p dispatcher;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k connectionPool;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<w> interceptors;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<w> networkInterceptors;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final r.c eventListenerFactory;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean retryOnConnectionFailure;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final b authenticator;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean followRedirects;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean followSslRedirects;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final n cookieJar;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final q dns;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Proxy proxy;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final ProxySelector proxySelector;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final b proxyAuthenticator;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final SocketFactory socketFactory;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final SSLSocketFactory sslSocketFactoryOrNull;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final X509TrustManager x509TrustManager;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final List<l> connectionSpecs;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final List<a0> protocols;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final HostnameVerifier hostnameVerifier;

    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001fJ\u001d\u0010!\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b!\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010\u001fJ\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%R\"\u0010,\u001a\u00020&8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00103\u001a\u00020-8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R \u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u00104\u001a\u0004\b5\u0010\u0007R \u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u00104\u001a\u0004\b7\u0010\u0007R\"\u0010?\u001a\u0002098\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010G\u001a\u00020@8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bA\u0010J\"\u0004\bK\u0010LR\"\u0010P\u001a\u00020@8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bM\u0010B\u001a\u0004\bN\u0010D\"\u0004\bO\u0010FR\"\u0010T\u001a\u00020@8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bQ\u0010B\u001a\u0004\bR\u0010D\"\u0004\bS\u0010FR\"\u0010\\\u001a\u00020U8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010d\u001a\u00020]8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR$\u0010k\u001a\u0004\u0018\u00010e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR$\u0010s\u001a\u0004\u0018\u00010l8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010v\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bX\u0010I\u001a\u0004\bt\u0010J\"\u0004\bu\u0010LR\"\u0010}\u001a\u00020w8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R(\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\b`\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R*\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b;\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R-\u0010\u008e\u0001\u001a\n\u0012\u0005\u0012\u00030\u008b\u00010\u008a\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\bN\u00104\u001a\u0004\bm\u0010\u0007\"\u0006\b\u008c\u0001\u0010\u008d\u0001R.\u0010\u0092\u0001\u001a\n\u0012\u0005\u0012\u00030\u008f\u00010\u008a\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\bR\u00104\u001a\u0005\b\u0090\u0001\u0010\u0007\"\u0006\b\u0091\u0001\u0010\u008d\u0001R(\u0010\u0017\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0093\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R(\u0010\u009d\u0001\u001a\u00030\u0098\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b5\u0010\u0099\u0001\u001a\u0005\bV\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R+\u0010¤\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0005\bQ\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R(\u0010©\u0001\u001a\u00030¥\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b7\u0010\u0085\u0001\u001a\u0005\bM\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R)\u0010¬\u0001\u001a\u00030¥\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bª\u0001\u0010\u0085\u0001\u001a\u0005\b^\u0010¦\u0001\"\u0006\b«\u0001\u0010¨\u0001R*\u0010¯\u0001\u001a\u00030¥\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0085\u0001\u001a\u0006\b\u00ad\u0001\u0010¦\u0001\"\u0006\b®\u0001\u0010¨\u0001R)\u0010²\u0001\u001a\u00030¥\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bg\u0010\u0085\u0001\u001a\u0006\b°\u0001\u0010¦\u0001\"\u0006\b±\u0001\u0010¨\u0001R)\u0010´\u0001\u001a\u00030¥\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bt\u0010\u0085\u0001\u001a\u0006\bª\u0001\u0010¦\u0001\"\u0006\b³\u0001\u0010¨\u0001R'\u0010¸\u0001\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bo\u0010\u0018\u001a\u0006\b\u009f\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R,\u0010¿\u0001\u001a\u0005\u0018\u00010¹\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R+\u0010Á\u0001\u001a\u0005\u0018\u00010À\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0005\bH\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001¨\u0006Æ\u0001"}, d2 = {"Lve0/z$a;", "", "<init>", "()V", "", "Lve0/w;", "K", "()Ljava/util/List;", "interceptor", "a", "(Lve0/w;)Lve0/z$a;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Lve0/b;", "authenticator", "b", "(Lve0/b;)Lve0/z$a;", "Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactory", "Ljavax/net/ssl/X509TrustManager;", "trustManager", "N", "(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lve0/z$a;", "Ljavax/net/ssl/HostnameVerifier;", "hostnameVerifier", "J", "(Ljavax/net/ssl/HostnameVerifier;)Lve0/z$a;", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "d", "(JLjava/util/concurrent/TimeUnit;)Lve0/z$a;", "e", "M", "O", "Lve0/z;", "c", "()Lve0/z;", "Lve0/p;", "Lve0/p;", "o", "()Lve0/p;", "setDispatcher$okhttp", "(Lve0/p;)V", "dispatcher", "Lve0/k;", "Lve0/k;", "l", "()Lve0/k;", "setConnectionPool$okhttp", "(Lve0/k;)V", "connectionPool", "Ljava/util/List;", "u", "interceptors", "w", "networkInterceptors", "Lve0/r$c;", "Lve0/r$c;", "q", "()Lve0/r$c;", "setEventListenerFactory$okhttp", "(Lve0/r$c;)V", "eventListenerFactory", "", "f", "Z", m20.a.f49006c, "()Z", "setRetryOnConnectionFailure$okhttp", "(Z)V", "retryOnConnectionFailure", "g", "Lve0/b;", "()Lve0/b;", "setAuthenticator$okhttp", "(Lve0/b;)V", "h", "r", "setFollowRedirects$okhttp", "followRedirects", "i", "s", "setFollowSslRedirects$okhttp", "followSslRedirects", "Lve0/n;", "j", "Lve0/n;", "n", "()Lve0/n;", "setCookieJar$okhttp", "(Lve0/n;)V", "cookieJar", "Lve0/q;", "k", "Lve0/q;", "p", "()Lve0/q;", "setDns$okhttp", "(Lve0/q;)V", "dns", "Ljava/net/Proxy;", "Ljava/net/Proxy;", "z", "()Ljava/net/Proxy;", "setProxy$okhttp", "(Ljava/net/Proxy;)V", "proxy", "Ljava/net/ProxySelector;", "m", "Ljava/net/ProxySelector;", "B", "()Ljava/net/ProxySelector;", "setProxySelector$okhttp", "(Ljava/net/ProxySelector;)V", "proxySelector", "A", "setProxyAuthenticator$okhttp", "proxyAuthenticator", "Ljavax/net/SocketFactory;", "Ljavax/net/SocketFactory;", "F", "()Ljavax/net/SocketFactory;", "setSocketFactory$okhttp", "(Ljavax/net/SocketFactory;)V", "socketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "G", "()Ljavax/net/ssl/SSLSocketFactory;", "setSslSocketFactoryOrNull$okhttp", "(Ljavax/net/ssl/SSLSocketFactory;)V", "sslSocketFactoryOrNull", "Ljavax/net/ssl/X509TrustManager;", "I", "()Ljavax/net/ssl/X509TrustManager;", "setX509TrustManagerOrNull$okhttp", "(Ljavax/net/ssl/X509TrustManager;)V", "x509TrustManagerOrNull", "", "Lve0/l;", "setConnectionSpecs$okhttp", "(Ljava/util/List;)V", "connectionSpecs", "Lve0/a0;", "y", "setProtocols$okhttp", "protocols", "t", "Ljavax/net/ssl/HostnameVerifier;", "()Ljavax/net/ssl/HostnameVerifier;", "setHostnameVerifier$okhttp", "(Ljavax/net/ssl/HostnameVerifier;)V", "Lve0/g;", "Lve0/g;", "()Lve0/g;", "setCertificatePinner$okhttp", "(Lve0/g;)V", "certificatePinner", "Lhf0/c;", "v", "Lhf0/c;", "()Lhf0/c;", "setCertificateChainCleaner$okhttp", "(Lhf0/c;)V", "certificateChainCleaner", "", "()I", "setCallTimeout$okhttp", "(I)V", "callTimeout", "x", "setConnectTimeout$okhttp", "connectTimeout", "C", "setReadTimeout$okhttp", "readTimeout", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "setWriteTimeout$okhttp", "writeTimeout", "setPingInterval$okhttp", "pingInterval", "()J", "setMinWebSocketMessageToCompress$okhttp", "(J)V", "minWebSocketMessageToCompress", "Laf0/h;", "Laf0/h;", "E", "()Laf0/h;", "setRouteDatabase$okhttp", "(Laf0/h;)V", "routeDatabase", "Lve0/c;", "cache", "Lve0/c;", "()Lve0/c;", "setCache$okhttp", "(Lve0/c;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: A, reason: from kotlin metadata */
        private int pingInterval;

        /* JADX INFO: renamed from: B, reason: from kotlin metadata */
        private long minWebSocketMessageToCompress;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        private af0.h routeDatabase;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private p dispatcher = new p();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private k connectionPool = new k();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final List<w> interceptors = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final List<w> networkInterceptors = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private r.c eventListenerFactory = we0.d.g(r.f80856b);

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private boolean retryOnConnectionFailure = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private b authenticator;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private boolean followRedirects;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private boolean followSslRedirects;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private n cookieJar;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private q dns;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private Proxy proxy;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private ProxySelector proxySelector;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private b proxyAuthenticator;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private SocketFactory socketFactory;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private SSLSocketFactory sslSocketFactoryOrNull;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private X509TrustManager x509TrustManagerOrNull;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private List<l> connectionSpecs;

        /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
        private List<? extends a0> protocols;

        /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
        private HostnameVerifier hostnameVerifier;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private g certificatePinner;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private hf0.c certificateChainCleaner;

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private int callTimeout;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private int connectTimeout;

        /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
        private int readTimeout;

        /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
        private int writeTimeout;

        public a() {
            b bVar = b.f80642b;
            this.authenticator = bVar;
            this.followRedirects = true;
            this.followSslRedirects = true;
            this.cookieJar = n.f80842b;
            this.dns = q.f80853b;
            this.proxyAuthenticator = bVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            kotlin.jvm.internal.s.h(socketFactory, "getDefault()");
            this.socketFactory = socketFactory;
            Companion companion = z.INSTANCE;
            this.connectionSpecs = companion.a();
            this.protocols = companion.b();
            this.hostnameVerifier = hf0.d.f35200a;
            this.certificatePinner = g.f80728d;
            this.connectTimeout = 10000;
            this.readTimeout = 10000;
            this.writeTimeout = 10000;
            this.minWebSocketMessageToCompress = ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS;
        }

        /* JADX INFO: renamed from: A, reason: from getter */
        public final b getProxyAuthenticator() {
            return this.proxyAuthenticator;
        }

        /* JADX INFO: renamed from: B, reason: from getter */
        public final ProxySelector getProxySelector() {
            return this.proxySelector;
        }

        /* JADX INFO: renamed from: C, reason: from getter */
        public final int getReadTimeout() {
            return this.readTimeout;
        }

        /* JADX INFO: renamed from: D, reason: from getter */
        public final boolean getRetryOnConnectionFailure() {
            return this.retryOnConnectionFailure;
        }

        /* JADX INFO: renamed from: E, reason: from getter */
        public final af0.h getRouteDatabase() {
            return this.routeDatabase;
        }

        /* JADX INFO: renamed from: F, reason: from getter */
        public final SocketFactory getSocketFactory() {
            return this.socketFactory;
        }

        /* JADX INFO: renamed from: G, reason: from getter */
        public final SSLSocketFactory getSslSocketFactoryOrNull() {
            return this.sslSocketFactoryOrNull;
        }

        /* JADX INFO: renamed from: H, reason: from getter */
        public final int getWriteTimeout() {
            return this.writeTimeout;
        }

        /* JADX INFO: renamed from: I, reason: from getter */
        public final X509TrustManager getX509TrustManagerOrNull() {
            return this.x509TrustManagerOrNull;
        }

        public final a J(HostnameVerifier hostnameVerifier) {
            kotlin.jvm.internal.s.i(hostnameVerifier, "hostnameVerifier");
            if (!kotlin.jvm.internal.s.e(hostnameVerifier, this.hostnameVerifier)) {
                this.routeDatabase = null;
            }
            this.hostnameVerifier = hostnameVerifier;
            return this;
        }

        public final List<w> K() {
            return this.interceptors;
        }

        public final List<w> L() {
            return this.networkInterceptors;
        }

        public final a M(long timeout, TimeUnit unit) {
            kotlin.jvm.internal.s.i(unit, "unit");
            this.readTimeout = we0.d.k("timeout", timeout, unit);
            return this;
        }

        public final a N(SSLSocketFactory sslSocketFactory, X509TrustManager trustManager) {
            kotlin.jvm.internal.s.i(sslSocketFactory, "sslSocketFactory");
            kotlin.jvm.internal.s.i(trustManager, "trustManager");
            if (!kotlin.jvm.internal.s.e(sslSocketFactory, this.sslSocketFactoryOrNull) || !kotlin.jvm.internal.s.e(trustManager, this.x509TrustManagerOrNull)) {
                this.routeDatabase = null;
            }
            this.sslSocketFactoryOrNull = sslSocketFactory;
            this.certificateChainCleaner = hf0.c.INSTANCE.a(trustManager);
            this.x509TrustManagerOrNull = trustManager;
            return this;
        }

        public final a O(long timeout, TimeUnit unit) {
            kotlin.jvm.internal.s.i(unit, "unit");
            this.writeTimeout = we0.d.k("timeout", timeout, unit);
            return this;
        }

        public final a a(w interceptor) {
            kotlin.jvm.internal.s.i(interceptor, "interceptor");
            this.interceptors.add(interceptor);
            return this;
        }

        public final a b(b authenticator) {
            kotlin.jvm.internal.s.i(authenticator, "authenticator");
            this.authenticator = authenticator;
            return this;
        }

        public final z c() {
            return new z(this);
        }

        public final a d(long timeout, TimeUnit unit) {
            kotlin.jvm.internal.s.i(unit, "unit");
            this.callTimeout = we0.d.k("timeout", timeout, unit);
            return this;
        }

        public final a e(long timeout, TimeUnit unit) {
            kotlin.jvm.internal.s.i(unit, "unit");
            this.connectTimeout = we0.d.k("timeout", timeout, unit);
            return this;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final b getAuthenticator() {
            return this.authenticator;
        }

        public final c g() {
            return null;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getCallTimeout() {
            return this.callTimeout;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final hf0.c getCertificateChainCleaner() {
            return this.certificateChainCleaner;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final g getCertificatePinner() {
            return this.certificatePinner;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getConnectTimeout() {
            return this.connectTimeout;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final k getConnectionPool() {
            return this.connectionPool;
        }

        public final List<l> m() {
            return this.connectionSpecs;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final n getCookieJar() {
            return this.cookieJar;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final p getDispatcher() {
            return this.dispatcher;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final q getDns() {
            return this.dns;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final r.c getEventListenerFactory() {
            return this.eventListenerFactory;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final boolean getFollowRedirects() {
            return this.followRedirects;
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final boolean getFollowSslRedirects() {
            return this.followSslRedirects;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final HostnameVerifier getHostnameVerifier() {
            return this.hostnameVerifier;
        }

        public final List<w> u() {
            return this.interceptors;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final long getMinWebSocketMessageToCompress() {
            return this.minWebSocketMessageToCompress;
        }

        public final List<w> w() {
            return this.networkInterceptors;
        }

        /* JADX INFO: renamed from: x, reason: from getter */
        public final int getPingInterval() {
            return this.pingInterval;
        }

        public final List<a0> y() {
            return this.protocols;
        }

        /* JADX INFO: renamed from: z, reason: from getter */
        public final Proxy getProxy() {
            return this.proxy;
        }
    }

    /* JADX INFO: renamed from: ve0.z$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lve0/z$b;", "", "<init>", "()V", "", "Lve0/a0;", "DEFAULT_PROTOCOLS", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lve0/l;", "DEFAULT_CONNECTION_SPECS", "a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<l> a() {
            return z.X;
        }

        public final List<a0> b() {
            return z.Q;
        }

        private Companion() {
        }
    }

    public z(a builder) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelector;
        kotlin.jvm.internal.s.i(builder, "builder");
        this.dispatcher = builder.getDispatcher();
        this.connectionPool = builder.getConnectionPool();
        this.interceptors = we0.d.S(builder.u());
        this.networkInterceptors = we0.d.S(builder.w());
        this.eventListenerFactory = builder.getEventListenerFactory();
        this.retryOnConnectionFailure = builder.getRetryOnConnectionFailure();
        this.authenticator = builder.getAuthenticator();
        this.followRedirects = builder.getFollowRedirects();
        this.followSslRedirects = builder.getFollowSslRedirects();
        this.cookieJar = builder.getCookieJar();
        builder.g();
        this.dns = builder.getDns();
        this.proxy = builder.getProxy();
        if (builder.getProxy() != null) {
            proxySelector = gf0.a.f32378a;
        } else {
            proxySelector = builder.getProxySelector();
            proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
            if (proxySelector == null) {
                proxySelector = gf0.a.f32378a;
            }
        }
        this.proxySelector = proxySelector;
        this.proxyAuthenticator = builder.getProxyAuthenticator();
        this.socketFactory = builder.getSocketFactory();
        List<l> listM = builder.m();
        this.connectionSpecs = listM;
        this.protocols = builder.y();
        this.hostnameVerifier = builder.getHostnameVerifier();
        this.callTimeoutMillis = builder.getCallTimeout();
        this.connectTimeoutMillis = builder.getConnectTimeout();
        this.readTimeoutMillis = builder.getReadTimeout();
        this.writeTimeoutMillis = builder.getWriteTimeout();
        this.pingIntervalMillis = builder.getPingInterval();
        this.minWebSocketMessageToCompress = builder.getMinWebSocketMessageToCompress();
        af0.h routeDatabase = builder.getRouteDatabase();
        this.routeDatabase = routeDatabase == null ? new af0.h() : routeDatabase;
        if (listM == null || !listM.isEmpty()) {
            Iterator<T> it = listM.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).getIsTls()) {
                    if (builder.getSslSocketFactoryOrNull() != null) {
                        this.sslSocketFactoryOrNull = builder.getSslSocketFactoryOrNull();
                        hf0.c certificateChainCleaner = builder.getCertificateChainCleaner();
                        kotlin.jvm.internal.s.f(certificateChainCleaner);
                        this.certificateChainCleaner = certificateChainCleaner;
                        X509TrustManager x509TrustManagerOrNull = builder.getX509TrustManagerOrNull();
                        kotlin.jvm.internal.s.f(x509TrustManagerOrNull);
                        this.x509TrustManager = x509TrustManagerOrNull;
                        g certificatePinner = builder.getCertificatePinner();
                        kotlin.jvm.internal.s.f(certificateChainCleaner);
                        this.certificatePinner = certificatePinner.e(certificateChainCleaner);
                    } else {
                        h.Companion companion = ef0.h.INSTANCE;
                        X509TrustManager x509TrustManagerO = companion.g().o();
                        this.x509TrustManager = x509TrustManagerO;
                        ef0.h hVarG = companion.g();
                        kotlin.jvm.internal.s.f(x509TrustManagerO);
                        this.sslSocketFactoryOrNull = hVarG.n(x509TrustManagerO);
                        c.Companion companion2 = hf0.c.INSTANCE;
                        kotlin.jvm.internal.s.f(x509TrustManagerO);
                        hf0.c cVarA = companion2.a(x509TrustManagerO);
                        this.certificateChainCleaner = cVarA;
                        g certificatePinner2 = builder.getCertificatePinner();
                        kotlin.jvm.internal.s.f(cVarA);
                        this.certificatePinner = certificatePinner2.e(cVarA);
                    }
                }
            }
            this.sslSocketFactoryOrNull = null;
            this.certificateChainCleaner = null;
            this.x509TrustManager = null;
            this.certificatePinner = g.f80728d;
        } else {
            this.sslSocketFactoryOrNull = null;
            this.certificateChainCleaner = null;
            this.x509TrustManager = null;
            this.certificatePinner = g.f80728d;
        }
        H();
    }

    private final void H() {
        List<w> list = this.interceptors;
        kotlin.jvm.internal.s.g(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + this.interceptors).toString());
        }
        List<w> list2 = this.networkInterceptors;
        kotlin.jvm.internal.s.g(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + this.networkInterceptors).toString());
        }
        List<l> list3 = this.connectionSpecs;
        if (list3 == null || !list3.isEmpty()) {
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).getIsTls()) {
                    if (this.sslSocketFactoryOrNull == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.certificateChainCleaner == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.x509TrustManager == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (this.sslSocketFactoryOrNull != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.certificateChainCleaner != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.x509TrustManager != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!kotlin.jvm.internal.s.e(this.certificatePinner, g.f80728d)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final b getProxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final ProxySelector getProxySelector() {
        return this.proxySelector;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final int getReadTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final boolean getRetryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final SocketFactory getSocketFactory() {
        return this.socketFactory;
    }

    public final SSLSocketFactory G() {
        SSLSocketFactory sSLSocketFactory = this.sslSocketFactoryOrNull;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final int getWriteTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    @Override // ve0.e.a
    public e a(b0 request) {
        kotlin.jvm.internal.s.i(request, "request");
        return new af0.e(this, request, false);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final b getAuthenticator() {
        return this.authenticator;
    }

    public final c e() {
        return null;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getCallTimeoutMillis() {
        return this.callTimeoutMillis;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final g getCertificatePinner() {
        return this.certificatePinner;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getConnectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final k getConnectionPool() {
        return this.connectionPool;
    }

    public final List<l> m() {
        return this.connectionSpecs;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final n getCookieJar() {
        return this.cookieJar;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final p getDispatcher() {
        return this.dispatcher;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final q getDns() {
        return this.dns;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final r.c getEventListenerFactory() {
        return this.eventListenerFactory;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getFollowRedirects() {
        return this.followRedirects;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getFollowSslRedirects() {
        return this.followSslRedirects;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final af0.h getRouteDatabase() {
        return this.routeDatabase;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final HostnameVerifier getHostnameVerifier() {
        return this.hostnameVerifier;
    }

    public final List<w> v() {
        return this.interceptors;
    }

    public final List<w> w() {
        return this.networkInterceptors;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final int getPingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    public final List<a0> y() {
        return this.protocols;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final Proxy getProxy() {
        return this.proxy;
    }

    public z() {
        this(new a());
    }
}
