package o10;

import com.adyen.threeds2.R;
import gk0.z;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ve0.z;

/* JADX INFO: compiled from: RetrofitProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0005\u001a\u00020\u00042\"\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001`\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a3\u0010\b\u001a\u00020\u00072\"\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001`\u0002H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "headers", "Lgk0/z;", "b", "(Ljava/util/HashMap;)Lgk0/z;", "Lve0/z;", "a", "(Ljava/util/HashMap;)Lve0/z;", "bouquet_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final z a(HashMap<String, String> headers) {
        s.i(headers, "headers");
        return new z.a().a(new a(headers)).c();
    }

    public static final gk0.z b(HashMap<String, String> headers) {
        s.i(headers, "headers");
        gk0.z zVarD = new z.b().b("https://www.google.com").f(a(headers)).d();
        s.h(zVarD, "Builder()\n    .baseUrl(\"…nt(headers))\n    .build()");
        return zVarD;
    }
}
