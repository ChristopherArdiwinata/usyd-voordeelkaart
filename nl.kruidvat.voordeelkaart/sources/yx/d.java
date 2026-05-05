package yx;

import android.graphics.Bitmap;
import android.media.Image;
import androidx.annotation.NonNull;
import com.google.mlkit.common.MlKitException;
import java.nio.ByteBuffer;
import kq.j;
import kq.q;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f91234a = new j("MLKitImageUtils", "");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f91235b = new d();

    private d() {
    }

    @NonNull
    public static d b() {
        return f91235b;
    }

    @NonNull
    public sq.b a(@NonNull xx.a aVar) throws MlKitException {
        int iE = aVar.e();
        if (iE == -1) {
            return sq.d.t3((Bitmap) q.l(aVar.b()));
        }
        if (iE != 17) {
            if (iE == 35) {
                return sq.d.t3(aVar.g());
            }
            if (iE != 842094169) {
                throw new MlKitException("Unsupported image format: " + aVar.e(), 3);
            }
        }
        return sq.d.t3((ByteBuffer) q.l(aVar.c()));
    }

    public int c(@NonNull xx.a aVar) {
        if (aVar.e() == -1) {
            return ((Bitmap) q.l(aVar.b())).getAllocationByteCount();
        }
        if (aVar.e() == 17 || aVar.e() == 842094169) {
            return ((ByteBuffer) q.l(aVar.c())).limit();
        }
        if (aVar.e() != 35) {
            return 0;
        }
        return (((Image.Plane[]) q.l(aVar.h()))[0].getBuffer().limit() * 3) / 2;
    }
}
