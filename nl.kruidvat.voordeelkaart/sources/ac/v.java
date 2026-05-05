package ac;

import ac.u;
import com.adyen.threeds2.R;
import jf0.f0;
import kotlin.Metadata;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljf0/f0;", "file", "Ljf0/k;", "fileSystem", "", "diskCacheKey", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "Lac/u$a;", "metadata", "Lac/u;", "b", "(Ljf0/f0;Ljf0/k;Ljava/lang/String;Ljava/lang/AutoCloseable;Lac/u$a;)Lac/u;", "Ljf0/g;", "source", "a", "(Ljf0/g;Ljf0/k;Lac/u$a;)Lac/u;", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {
    public static final u a(jf0.g gVar, jf0.k kVar, u.a aVar) {
        return new x(gVar, kVar, aVar);
    }

    public static final u b(f0 f0Var, jf0.k kVar, String str, AutoCloseable autoCloseable, u.a aVar) {
        return new t(f0Var, kVar, str, autoCloseable, aVar);
    }

    public static /* synthetic */ u c(jf0.g gVar, jf0.k kVar, u.a aVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            aVar = null;
        }
        return a(gVar, kVar, aVar);
    }

    public static /* synthetic */ u d(f0 f0Var, jf0.k kVar, String str, AutoCloseable autoCloseable, u.a aVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            autoCloseable = null;
        }
        if ((i11 & 16) != 0) {
            aVar = null;
        }
        return b(f0Var, kVar, str, autoCloseable, aVar);
    }
}
