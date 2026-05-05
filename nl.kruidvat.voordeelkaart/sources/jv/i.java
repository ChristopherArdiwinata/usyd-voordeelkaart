package jv;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;

/* JADX INFO: compiled from: ProtobufValueEncoderContext.java */
/* JADX INFO: loaded from: classes4.dex */
class i implements gv.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f42767a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f42768b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private gv.b f42769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f42770d;

    i(f fVar) {
        this.f42770d = fVar;
    }

    private void a() {
        if (this.f42767a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f42767a = true;
    }

    void b(gv.b bVar, boolean z11) {
        this.f42767a = false;
        this.f42769c = bVar;
        this.f42768b = z11;
    }

    @Override // gv.f
    @NonNull
    public gv.f f(String str) throws IOException {
        a();
        this.f42770d.i(this.f42769c, str, this.f42768b);
        return this;
    }

    @Override // gv.f
    @NonNull
    public gv.f g(boolean z11) throws IOException {
        a();
        this.f42770d.o(this.f42769c, z11, this.f42768b);
        return this;
    }
}
