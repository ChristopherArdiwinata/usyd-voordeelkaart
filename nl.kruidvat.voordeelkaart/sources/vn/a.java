package vn;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import fo.l;
import hn.a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* JADX INFO: compiled from: ByteBufferGifDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements jn.i<ByteBuffer, c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C1204a f81339f = new C1204a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f81340g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f81341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ImageHeaderParser> f81342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f81343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1204a f81344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final vn.b f81345e;

    /* JADX INFO: renamed from: vn.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    static class C1204a {
        C1204a() {
        }

        hn.a a(a.InterfaceC0500a interfaceC0500a, hn.c cVar, ByteBuffer byteBuffer, int i11) {
            return new hn.e(interfaceC0500a, cVar, byteBuffer, i11);
        }
    }

    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<hn.d> f81346a = l.g(0);

        b() {
        }

        synchronized hn.d a(ByteBuffer byteBuffer) {
            hn.d dVarPoll;
            try {
                dVarPoll = this.f81346a.poll();
                if (dVarPoll == null) {
                    dVarPoll = new hn.d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return dVarPoll.p(byteBuffer);
        }

        synchronized void b(hn.d dVar) {
            dVar.a();
            this.f81346a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, mn.d dVar, mn.b bVar) {
        this(context, list, dVar, bVar, f81340g, f81339f);
    }

    private e c(ByteBuffer byteBuffer, int i11, int i12, hn.d dVar, jn.g gVar) {
        StringBuilder sb2;
        long jB = fo.g.b();
        try {
            hn.c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = gVar.c(i.f81386a) == jn.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                hn.a aVarA = this.f81344d.a(this.f81345e, cVarC, byteBuffer, e(cVarC, i11, i12));
                aVarA.e(config);
                aVarA.c();
                Bitmap bitmapB = aVarA.b();
                if (bitmapB == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb2 = new StringBuilder();
                    }
                    return null;
                }
                e eVar = new e(new c(this.f81341a, aVarA, rn.c.c(), i11, i12, bitmapB));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + fo.g.a(jB));
                }
                return eVar;
            }
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                return null;
            }
            sb2 = new StringBuilder();
            sb2.append("Decoded GIF from stream in ");
            sb2.append(fo.g.a(jB));
            Log.v("BufferGifDecoder", sb2.toString());
            return null;
        } catch (Throwable th2) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + fo.g.a(jB));
            }
            throw th2;
        }
    }

    private static int e(hn.c cVar, int i11, int i12) {
        int iMin = Math.min(cVar.a() / i12, cVar.d() / i11);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i11 + "x" + i12 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return iMax;
    }

    @Override // jn.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e b(@NonNull ByteBuffer byteBuffer, int i11, int i12, @NonNull jn.g gVar) {
        hn.d dVarA = this.f81343c.a(byteBuffer);
        try {
            return c(byteBuffer, i11, i12, dVarA, gVar);
        } finally {
            this.f81343c.b(dVarA);
        }
    }

    @Override // jn.i
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull jn.g gVar) throws IOException {
        return !((Boolean) gVar.c(i.f81387b)).booleanValue() && com.bumptech.glide.load.a.g(this.f81342b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    a(Context context, List<ImageHeaderParser> list, mn.d dVar, mn.b bVar, b bVar2, C1204a c1204a) {
        this.f81341a = context.getApplicationContext();
        this.f81342b = list;
        this.f81344d = c1204a;
        this.f81345e = new vn.b(dVar, bVar);
        this.f81343c = bVar2;
    }
}
