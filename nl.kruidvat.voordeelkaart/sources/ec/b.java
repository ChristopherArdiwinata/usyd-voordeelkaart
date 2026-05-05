package ec;

import com.adyen.threeds2.R;
import jf0.f0;
import kotlin.Metadata;
import lc.Options;
import lc.g;
import sc.g0;
import wb.h0;
import wb.i0;

/* JADX INFO: compiled from: FileUriKeyer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lec/b;", "Lec/c;", "Lwb/h0;", "<init>", "()V", "data", "Llc/m;", "options", "", "b", "(Lwb/h0;Llc/m;)Ljava/lang/String;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements c<h0> {
    @Override // ec.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String a(h0 data, Options options) {
        String strD;
        if (!g0.n(data) || !g.b(options) || (strD = i0.d(data)) == null) {
            return null;
        }
        Long lastModifiedAtMillis = options.getFileSystem().a0(f0.Companion.e(f0.INSTANCE, strD, false, 1, null)).getLastModifiedAtMillis();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(data);
        sb2.append('-');
        sb2.append(lastModifiedAtMillis);
        return sb2.toString();
    }
}
