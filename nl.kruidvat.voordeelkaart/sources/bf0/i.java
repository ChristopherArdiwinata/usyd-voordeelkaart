package bf0;

import com.adyen.threeds2.R;
import java.net.Proxy;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ve0.b0;
import ve0.v;

/* JADX INFO: compiled from: RequestLine.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lbf0/i;", "", "<init>", "()V", "Lve0/b0;", "request", "Ljava/net/Proxy$Type;", "proxyType", "", "b", "(Lve0/b0;Ljava/net/Proxy$Type;)Z", "", "a", "(Lve0/b0;Ljava/net/Proxy$Type;)Ljava/lang/String;", "Lve0/v;", "url", "c", "(Lve0/v;)Ljava/lang/String;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f10342a = new i();

    private i() {
    }

    private final boolean b(b0 request, Proxy.Type proxyType) {
        return !request.f() && proxyType == Proxy.Type.HTTP;
    }

    public final String a(b0 request, Proxy.Type proxyType) {
        s.i(request, "request");
        s.i(proxyType, "proxyType");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(request.getMethod());
        sb2.append(' ');
        i iVar = f10342a;
        if (iVar.b(request, proxyType)) {
            sb2.append(request.getUrl());
        } else {
            sb2.append(iVar.c(request.getUrl()));
        }
        sb2.append(" HTTP/1.1");
        String string = sb2.toString();
        s.h(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final String c(v url) {
        s.i(url, "url");
        String strD = url.d();
        String strF = url.f();
        if (strF == null) {
            return strD;
        }
        return strD + '?' + strF;
    }
}
