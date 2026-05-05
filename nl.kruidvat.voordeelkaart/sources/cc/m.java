package cc;

import ac.v;
import cc.j;
import com.adyen.threeds2.R;
import jf0.f0;
import jf0.z;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import lc.Options;
import sc.w;
import wb.h0;
import x60.r;

/* JADX INFO: compiled from: JarFileFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcc/m;", "Lcc/j;", "Lwb/h0;", "uri", "Llc/m;", "options", "<init>", "(Lwb/h0;Llc/m;)V", "Lcc/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwb/h0;", "b", "Llc/m;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h0 uri;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: compiled from: JarFileFetcher.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcc/m$a;", "Lcc/j$a;", "Lwb/h0;", "<init>", "()V", "data", "", "c", "(Lwb/h0;)Z", "Llc/m;", "options", "Lwb/s;", "imageLoader", "Lcc/j;", "b", "(Lwb/h0;Llc/m;Lwb/s;)Lcc/j;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements j.a<h0> {
        private final boolean c(h0 data) {
            return s.e(data.getCom.adyen.checkout.components.core.paymentmethod.CardPaymentMethod.PAYMENT_METHOD_TYPE java.lang.String(), "jar:file");
        }

        @Override // cc.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(h0 data, Options options, wb.s imageLoader) {
            if (c(data)) {
                return new m(data, options);
            }
            return null;
        }
    }

    public m(h0 h0Var, Options options) {
        this.uri = h0Var;
        this.options = options;
    }

    @Override // cc.j
    public Object a(Continuation<? super i> continuation) {
        String path = this.uri.getPath();
        if (path == null) {
            path = "";
        }
        String str = path;
        int iN0 = r.n0(str, '!', 0, false, 6, null);
        if (iN0 == -1) {
            throw new IllegalStateException(("Invalid jar:file URI: " + this.uri).toString());
        }
        f0.Companion companion = f0.INSTANCE;
        String strSubstring = str.substring(0, iN0);
        s.h(strSubstring, "substring(...)");
        f0 f0VarE = f0.Companion.e(companion, strSubstring, false, 1, null);
        String strSubstring2 = str.substring(iN0 + 1, str.length());
        s.h(strSubstring2, "substring(...)");
        f0 f0VarE2 = f0.Companion.e(companion, strSubstring2, false, 1, null);
        return new SourceFetchResult(v.d(f0VarE2, z.d(this.options.getFileSystem(), f0VarE), null, null, null, 28, null), w.f68827a.a(sc.k.d(f0VarE2)), ac.h.DISK);
    }
}
