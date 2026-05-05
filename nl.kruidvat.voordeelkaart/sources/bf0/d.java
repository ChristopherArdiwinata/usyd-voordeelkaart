package bf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import jf0.m0;
import jf0.n0;
import kotlin.Metadata;
import ve0.b0;
import ve0.d0;

/* JADX INFO: compiled from: ExchangeCodec.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\rR\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lbf0/d;", "", "Lve0/b0;", "request", "", "contentLength", "Ljf0/m0;", "c", "(Lve0/b0;J)Ljf0/m0;", "Ll30/j0;", "g", "(Lve0/b0;)V", "h", "()V", "a", "", "expectContinue", "Lve0/d0$a;", "f", "(Z)Lve0/d0$a;", "Lve0/d0;", "response", "e", "(Lve0/d0;)J", "Ljf0/n0;", "d", "(Lve0/d0;)Ljf0/n0;", "cancel", "Laf0/f;", "b", "()Laf0/f;", "connection", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface d {
    void a() throws IOException;

    /* JADX INFO: renamed from: b */
    af0.f getConnection();

    m0 c(b0 request, long contentLength) throws IOException;

    void cancel();

    n0 d(d0 response) throws IOException;

    long e(d0 response) throws IOException;

    d0.a f(boolean expectContinue) throws IOException;

    void g(b0 request) throws IOException;

    void h() throws IOException;
}
