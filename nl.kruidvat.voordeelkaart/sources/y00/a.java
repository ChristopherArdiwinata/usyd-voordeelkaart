package y00;

import com.adyen.threeds2.R;
import com.google.gson.GsonBuilder;
import gk0.z;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ve0.z;

/* JADX INFO: compiled from: ApiHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ly00/a;", "", "<init>", "()V", "Lve0/z;", "c", "()Lve0/z;", "", "useConverter", "", "endpoint", "Ly00/c;", "a", "(ZLjava/lang/String;)Ly00/c;", "taggstar_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static /* synthetic */ c b(a aVar, boolean z11, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return aVar.a(z11, str);
    }

    private final z c() {
        return new b().b();
    }

    public final c a(boolean useConverter, String endpoint) {
        s.i(endpoint, "endpoint");
        z.b bVarF = new z.b().b(endpoint).f(c());
        if (useConverter) {
            bVarF.a(hk0.a.f(new GsonBuilder().create()));
        }
        Object objB = bVarF.d().b(c.class);
        s.h(objB, "retrofitBuilder.build().…(TaggstarApi::class.java)");
        return (c) objB;
    }
}
