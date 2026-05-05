package kotlin;

import com.adyen.threeds2.R;
import f2.g1;
import f2.t0;
import kotlin.Metadata;

/* JADX INFO: renamed from: x2.v2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00050\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\tR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lx2/v2;", "", "<init>", "()V", "contentType", "Lx2/c;", "a", "(Ljava/lang/Object;)Lx2/c;", "Lf2/t0;", "Lf2/t0;", "averagesByContentType", "b", "Ljava/lang/Object;", "lastUsedContentType", "c", "Lx2/c;", "lastUsedAverage", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3705v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, C3622c> averagesByContentType = g1.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Object lastUsedContentType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private C3622c lastUsedAverage;

    public final C3622c a(Object contentType) {
        C3622c c3622c = this.lastUsedAverage;
        if (this.lastUsedContentType == contentType && c3622c != null) {
            return c3622c;
        }
        t0<Object, C3622c> t0Var = this.averagesByContentType;
        C3622c c3622cE = t0Var.e(contentType);
        if (c3622cE == null) {
            c3622cE = new C3622c();
            t0Var.x(contentType, c3622cE);
        }
        C3622c c3622c2 = c3622cE;
        this.lastUsedContentType = contentType;
        this.lastUsedAverage = c3622c2;
        return c3622c2;
    }
}
