package af0;

import com.adyen.threeds2.R;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ve0.d0;
import ve0.w;

/* JADX INFO: compiled from: ConnectInterceptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laf0/a;", "Lve0/w;", "<init>", "()V", "Lve0/w$a;", "chain", "Lve0/d0;", "intercept", "(Lve0/w$a;)Lve0/d0;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2095a = new a();

    private a() {
    }

    @Override // ve0.w
    public d0 intercept(w.a chain) throws IOException {
        s.i(chain, "chain");
        bf0.g gVar = (bf0.g) chain;
        return bf0.g.d(gVar, 0, gVar.getCall().t(gVar), null, 0, 0, 0, 61, null).a(gVar.j());
    }
}
