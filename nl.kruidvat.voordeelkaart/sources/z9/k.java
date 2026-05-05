package z9;

import com.adyen.threeds2.R;
import ga.d;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AutoClosingRoomOpenHelperFactory.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u000f"}, d2 = {"Lz9/k;", "Lga/d$c;", "delegate", "Lz9/b;", "autoCloser", "<init>", "(Lga/d$c;Lz9/b;)V", "Lga/d$b;", "configuration", "Lz9/g;", "b", "(Lga/d$b;)Lz9/g;", "a", "Lga/d$c;", "Lz9/b;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k implements d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d.c delegate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b autoCloser;

    public k(d.c delegate, b autoCloser) {
        s.i(delegate, "delegate");
        s.i(autoCloser, "autoCloser");
        this.delegate = delegate;
        this.autoCloser = autoCloser;
    }

    @Override // ga.d.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g a(d.b configuration) {
        s.i(configuration, "configuration");
        return new g(this.delegate.a(configuration), this.autoCloser);
    }
}
