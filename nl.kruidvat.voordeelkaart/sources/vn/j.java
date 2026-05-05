package vn;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: StreamGifDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class j implements jn.i<InputStream, c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageHeaderParser> f81388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jn.i<ByteBuffer, c> f81389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mn.b f81390c;

    public j(List<ImageHeaderParser> list, jn.i<ByteBuffer, c> iVar, mn.b bVar) {
        this.f81388a = list;
        this.f81389b = iVar;
        this.f81390c = bVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (IOException e11) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e11);
            return null;
        }
    }

    @Override // jn.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ln.c<c> b(@NonNull InputStream inputStream, int i11, int i12, @NonNull jn.g gVar) throws IOException {
        byte[] bArrE = e(inputStream);
        if (bArrE == null) {
            return null;
        }
        return this.f81389b.b(ByteBuffer.wrap(bArrE), i11, i12, gVar);
    }

    @Override // jn.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull InputStream inputStream, @NonNull jn.g gVar) throws IOException {
        return !((Boolean) gVar.c(i.f81387b)).booleanValue() && com.bumptech.glide.load.a.f(this.f81388a, inputStream, this.f81390c) == ImageHeaderParser.ImageType.GIF;
    }
}
