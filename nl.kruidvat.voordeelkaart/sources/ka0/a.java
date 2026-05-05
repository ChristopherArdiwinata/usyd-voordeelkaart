package ka0;

import com.adyen.threeds2.R;
import com.google.gson.GsonBuilder;
import gk0.z;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ve0.z;

/* JADX INFO: compiled from: BaseRetrofitController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lka0/a;", "", "", "baseUrl", "<init>", "(Ljava/lang/String;)V", "Lgk0/z;", "a", "()Lgk0/z;", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String baseUrl;

    public a(String baseUrl) {
        s.i(baseUrl, "baseUrl");
        this.baseUrl = baseUrl;
    }

    protected final z a() {
        z zVarD = new z.b().a(hk0.a.f(new GsonBuilder().serializeNulls().setLenient().create())).b(this.baseUrl).f(new z.a().c()).d();
        s.h(zVarD, "build(...)");
        return zVarD;
    }
}
