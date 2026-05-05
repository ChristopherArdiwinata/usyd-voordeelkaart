package kc;

import com.adyen.threeds2.R;
import f70.n;
import java.io.IOException;
import kotlin.Metadata;
import l30.j0;
import l30.u;
import l30.v;
import ve0.d0;
import ve0.f;
import z30.l;

/* JADX INFO: compiled from: calls.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u00012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lkc/c;", "Lve0/f;", "Lkotlin/Function1;", "", "Ll30/j0;", "Lkotlinx/coroutines/CompletionHandler;", "Lve0/e;", "call", "Lf70/n;", "Lve0/d0;", "continuation", "<init>", "(Lve0/e;Lf70/n;)V", "response", "d", "(Lve0/e;Lve0/d0;)V", "Ljava/io/IOException;", "Lokio/IOException;", "e", "c", "(Lve0/e;Ljava/io/IOException;)V", "cause", "a", "(Ljava/lang/Throwable;)V", "Lve0/e;", "b", "Lf70/n;", "coil-network-okhttp"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class c implements f, l<Throwable, j0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ve0.e call;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n<d0> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public c(ve0.e eVar, n<? super d0> nVar) {
        this.call = eVar;
        this.continuation = nVar;
    }

    public void a(Throwable cause) {
        try {
            this.call.cancel();
        } catch (Throwable unused) {
        }
    }

    @Override // ve0.f
    public void c(ve0.e call, IOException e11) {
        if (call.getCanceled()) {
            return;
        }
        n<d0> nVar = this.continuation;
        u.Companion companion = u.INSTANCE;
        nVar.resumeWith(u.b(v.a(e11)));
    }

    @Override // ve0.f
    public void d(ve0.e call, d0 response) {
        this.continuation.resumeWith(u.b(response));
    }

    @Override // z30.l
    public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
        a(th2);
        return j0.f45804a;
    }
}
