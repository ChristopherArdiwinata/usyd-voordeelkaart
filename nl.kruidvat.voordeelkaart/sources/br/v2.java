package br;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class v2 implements gv.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11234a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11235b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private gv.b f11236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r2 f11237d;

    v2(r2 r2Var) {
        this.f11237d = r2Var;
    }

    private final void b() {
        if (this.f11234a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f11234a = true;
    }

    final void a(gv.b bVar, boolean z11) {
        this.f11234a = false;
        this.f11236c = bVar;
        this.f11235b = z11;
    }

    @Override // gv.f
    @NonNull
    public final gv.f f(String str) throws IOException {
        b();
        this.f11237d.h(this.f11236c, str, this.f11235b);
        return this;
    }

    @Override // gv.f
    @NonNull
    public final gv.f g(boolean z11) throws IOException {
        b();
        this.f11237d.i(this.f11236c, z11 ? 1 : 0, this.f11235b);
        return this;
    }
}
