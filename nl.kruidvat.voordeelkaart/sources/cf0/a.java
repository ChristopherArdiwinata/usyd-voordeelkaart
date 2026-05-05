package cf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import jf0.g;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ve0.u;

/* JADX INFO: compiled from: HeadersReader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcf0/a;", "", "Ljf0/g;", "source", "<init>", "(Ljf0/g;)V", "", "b", "()Ljava/lang/String;", "Lve0/u;", "a", "()Lve0/u;", "Ljf0/g;", "getSource", "()Ljf0/g;", "", "J", "headerLimit", "c", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long headerLimit;

    public a(g source) {
        s.i(source, "source");
        this.source = source;
        this.headerLimit = 262144L;
    }

    public final u a() throws IOException {
        u.a aVar = new u.a();
        while (true) {
            String strB = b();
            if (strB.length() == 0) {
                return aVar.f();
            }
            aVar.c(strB);
        }
    }

    public final String b() throws IOException {
        String strU = this.source.U(this.headerLimit);
        this.headerLimit -= (long) strU.length();
        return strU;
    }
}
