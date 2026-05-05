package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.p;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: StreamBitmapDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class f0 implements jn.i<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f14319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mn.b f14320b;

    /* JADX INFO: compiled from: StreamBitmapDecoder.java */
    static class a implements p.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c0 f14321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final fo.d f14322b;

        a(c0 c0Var, fo.d dVar) {
            this.f14321a = c0Var;
            this.f14322b = dVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.p.b
        public void a(mn.d dVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionE = this.f14322b.e();
            if (iOExceptionE != null) {
                if (bitmap == null) {
                    throw iOExceptionE;
                }
                dVar.c(bitmap);
                throw iOExceptionE;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.p.b
        public void b() {
            this.f14321a.f();
        }
    }

    public f0(p pVar, mn.b bVar) {
        this.f14319a = pVar;
        this.f14320b = bVar;
    }

    @Override // jn.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ln.c<Bitmap> b(@NonNull InputStream inputStream, int i11, int i12, @NonNull jn.g gVar) throws IOException {
        boolean z11;
        c0 c0Var;
        if (inputStream instanceof c0) {
            c0Var = (c0) inputStream;
            z11 = false;
        } else {
            z11 = true;
            c0Var = new c0(inputStream, this.f14320b);
        }
        fo.d dVarF = fo.d.f(c0Var);
        try {
            ln.c<Bitmap> cVarF = this.f14319a.f(new fo.i(dVarF), i11, i12, gVar, new a(c0Var, dVarF));
            dVarF.g();
            if (z11) {
                c0Var.g();
            }
            return cVarF;
        } finally {
        }
    }

    @Override // jn.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull InputStream inputStream, @NonNull jn.g gVar) {
        return this.f14319a.p(inputStream);
    }
}
