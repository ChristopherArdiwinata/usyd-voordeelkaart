package cc;

import ac.v;
import cc.j;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import lc.Options;
import wb.s;

/* JADX INFO: compiled from: ByteArrayFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcc/c;", "Lcc/j;", "", "byteArray", "Llc/m;", "options", "<init>", "([BLlc/m;)V", "Lcc/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "[B", "b", "Llc/m;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final byte[] byteArray;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: compiled from: ByteArrayFetcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcc/c$a;", "Lcc/j$a;", "", "<init>", "()V", "data", "Llc/m;", "options", "Lwb/s;", "imageLoader", "Lcc/j;", "b", "([BLlc/m;Lwb/s;)Lcc/j;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements j.a<byte[]> {
        @Override // cc.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(byte[] data, Options options, s imageLoader) {
            return new c(data, options);
        }
    }

    public c(byte[] bArr, Options options) {
        this.byteArray = bArr;
        this.options = options;
    }

    @Override // cc.j
    public Object a(Continuation<? super i> continuation) {
        jf0.e eVar = new jf0.e();
        eVar.write(this.byteArray);
        return new SourceFetchResult(v.c(eVar, this.options.getFileSystem(), null, 4, null), null, ac.h.MEMORY);
    }
}
