package ek0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ViewModelScopeAutoCloseable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0005\u001a\u00060\u0003j\u0002`\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lek0/c;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "", "Lorg/koin/core/scope/ScopeID;", "scopeId", "Ljj0/a;", "koin", "<init>", "(Ljava/lang/String;Ljj0/a;)V", "Ll30/j0;", "close", "()V", "a", "Ljava/lang/String;", "getScopeId", "()Ljava/lang/String;", "b", "Ljj0/a;", "getKoin", "()Ljj0/a;", "koin-core-viewmodel_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String scopeId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final jj0.a koin;

    public c(String scopeId, jj0.a koin) {
        s.i(scopeId, "scopeId");
        s.i(koin, "koin");
        this.scopeId = scopeId;
        this.koin = koin;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.koin.c(this.scopeId);
    }
}
