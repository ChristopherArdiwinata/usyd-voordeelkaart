package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import n5.i2;
import o4.m;

/* JADX INFO: renamed from: x2.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lx2/f3;", "Lo4/m$c;", "Ln5/i2;", "Lx2/k1;", "prefetchState", "<init>", "(Lx2/k1;)V", "p", "Lx2/k1;", "Z2", "()Lx2/k1;", "b3", "", "q", "Ljava/lang/String;", "a3", "()Ljava/lang/String;", "traverseKey", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3641f3 extends m.c implements i2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private C3660k1 prefetchState;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String traverseKey = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode";

    public C3641f3(C3660k1 c3660k1) {
        this.prefetchState = c3660k1;
    }

    /* JADX INFO: renamed from: Z2, reason: from getter */
    public final C3660k1 getPrefetchState() {
        return this.prefetchState;
    }

    @Override // n5.i2
    /* JADX INFO: renamed from: a3, reason: from getter */
    public String getTraverseKey() {
        return this.traverseKey;
    }

    public final void b3(C3660k1 c3660k1) {
        this.prefetchState = c3660k1;
    }
}
