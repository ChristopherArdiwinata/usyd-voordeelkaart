package wn;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: BitmapBytesTranscoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements e<Bitmap, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.CompressFormat f84346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f84347b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // wn.e
    public ln.c<byte[]> a(@NonNull ln.c<Bitmap> cVar, @NonNull jn.g gVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        cVar.get().compress(this.f84346a, this.f84347b, byteArrayOutputStream);
        cVar.b();
        return new sn.b(byteArrayOutputStream.toByteArray());
    }

    public a(@NonNull Bitmap.CompressFormat compressFormat, int i11) {
        this.f84346a = compressFormat;
        this.f84347b = i11;
    }
}
