package cr;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class p implements gv.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f22308a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22309b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private gv.b f22310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f22311d;

    p(l lVar) {
        this.f22311d = lVar;
    }

    private final void b() {
        if (this.f22308a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f22308a = true;
    }

    final void a(gv.b bVar, boolean z11) {
        this.f22308a = false;
        this.f22310c = bVar;
        this.f22309b = z11;
    }

    @Override // gv.f
    @NonNull
    public final gv.f f(String str) throws IOException {
        b();
        this.f22311d.h(this.f22310c, str, this.f22309b);
        return this;
    }

    @Override // gv.f
    @NonNull
    public final gv.f g(boolean z11) throws IOException {
        b();
        this.f22311d.i(this.f22310c, z11 ? 1 : 0, this.f22309b);
        return this;
    }
}
