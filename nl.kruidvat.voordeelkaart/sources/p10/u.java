package p10;

import com.adyen.threeds2.R;
import g40.w;
import kotlin.Metadata;

/* JADX INFO: compiled from: -MoshiKotlinExtensions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "Lp10/q;", "Lg40/p;", "ktype", "Lp10/f;", "a", "(Lp10/q;Lg40/p;)Lp10/f;", "moshi"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u {
    public static final <T> f<T> a(q qVar, g40.p ktype) {
        kotlin.jvm.internal.s.i(qVar, "<this>");
        kotlin.jvm.internal.s.i(ktype, "ktype");
        f<T> fVarD = qVar.d(w.f(ktype));
        if ((fVarD instanceof q10.b) || (fVarD instanceof q10.a)) {
            return fVarD;
        }
        if (ktype.e()) {
            f<T> fVarE = fVarD.e();
            kotlin.jvm.internal.s.h(fVarE, "{\n    adapter.nullSafe()\n  }");
            return fVarE;
        }
        f<T> fVarD2 = fVarD.d();
        kotlin.jvm.internal.s.h(fVarD2, "{\n    adapter.nonNull()\n  }");
        return fVarD2;
    }
}
