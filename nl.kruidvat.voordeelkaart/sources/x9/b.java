package x9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import u9.d0;
import z30.p;

/* JADX INFO: compiled from: SupportSQLiteConnectionPool.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JB\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\tH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lx9/b;", "Lw9/b;", "Lx9/c;", "supportDriver", "<init>", "(Lx9/c;)V", "R", "", "isReadOnly", "Lkotlin/Function2;", "Lu9/d0;", "Lkotlin/coroutines/Continuation;", "", "block", "g0", "(ZLz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "close", "()V", "a", "Lx9/c;", "f", "()Lx9/c;", "Lx9/d;", "e", "()Lx9/d;", "supportConnection", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements w9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c supportDriver;

    public b(c supportDriver) {
        s.i(supportDriver, "supportDriver");
        this.supportDriver = supportDriver;
    }

    private final d e() {
        String name = this.supportDriver.getOpenHelper().getName();
        if (name == null) {
            name = ":memory:";
        }
        return new d(this.supportDriver.a(name));
    }

    @Override // w9.b, java.lang.AutoCloseable
    public void close() {
        this.supportDriver.getOpenHelper().close();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final c getSupportDriver() {
        return this.supportDriver;
    }

    @Override // w9.b
    public <R> Object g0(boolean z11, p<? super d0, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) {
        return pVar.invoke(e(), continuation);
    }
}
