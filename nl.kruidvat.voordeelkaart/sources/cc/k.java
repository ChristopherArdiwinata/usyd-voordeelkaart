package cc;

import ac.v;
import cc.j;
import com.adyen.threeds2.R;
import jf0.f0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import lc.Options;
import sc.g0;
import sc.w;
import wb.h0;
import wb.i0;
import wb.s;

/* JADX INFO: compiled from: FileUriFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcc/k;", "Lcc/j;", "Lwb/h0;", "uri", "Llc/m;", "options", "<init>", "(Lwb/h0;Llc/m;)V", "Lcc/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwb/h0;", "b", "Llc/m;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h0 uri;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: compiled from: FileUriFetcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcc/k$a;", "Lcc/j$a;", "Lwb/h0;", "<init>", "()V", "data", "Llc/m;", "options", "Lwb/s;", "imageLoader", "Lcc/j;", "b", "(Lwb/h0;Llc/m;Lwb/s;)Lcc/j;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements j.a<h0> {
        @Override // cc.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(h0 data, Options options, s imageLoader) {
            if (g0.n(data)) {
                return new k(data, options);
            }
            return null;
        }
    }

    public k(h0 h0Var, Options options) {
        this.uri = h0Var;
        this.options = options;
    }

    @Override // cc.j
    public Object a(Continuation<? super i> continuation) {
        f0.Companion companion = f0.INSTANCE;
        String strD = i0.d(this.uri);
        if (strD == null) {
            throw new IllegalStateException("filePath == null");
        }
        f0 f0VarE = f0.Companion.e(companion, strD, false, 1, null);
        return new SourceFetchResult(v.d(f0VarE, this.options.getFileSystem(), null, null, null, 28, null), w.f68827a.a(sc.k.d(f0VarE)), ac.h.DISK);
    }
}
