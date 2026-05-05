package h1;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.utils.ImageUtil;
import java.util.Objects;

/* JADX INFO: compiled from: BitmapEffect.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements r1.a0<r1.b0<Bitmap>, r1.b0<Bitmap>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r1.y f33488a;

    k(r1.y yVar) {
        this.f33488a = yVar;
    }

    @Override // r1.a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public r1.b0<Bitmap> apply(r1.b0<Bitmap> b0Var) throws ImageCaptureException {
        androidx.camera.core.o oVarA = this.f33488a.c(new r1.v(new z0(b0Var), 1)).a();
        Objects.requireNonNull(oVarA);
        Bitmap bitmapC = ImageUtil.c(oVarA.O0(), oVarA.c(), oVarA.b());
        j1.f fVarD = b0Var.d();
        Objects.requireNonNull(fVarD);
        return r1.b0.j(bitmapC, fVarD, b0Var.b(), b0Var.f(), b0Var.g(), b0Var.a());
    }
}
