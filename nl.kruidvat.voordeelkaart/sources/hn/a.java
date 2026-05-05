package hn;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: GifDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a {

    /* JADX INFO: renamed from: hn.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GifDecoder.java */
    public interface InterfaceC0500a {
        void a(@NonNull Bitmap bitmap);

        @NonNull
        byte[] b(int i11);

        @NonNull
        Bitmap c(int i11, int i12, @NonNull Bitmap.Config config);

        @NonNull
        int[] d(int i11);

        void e(@NonNull byte[] bArr);

        void f(@NonNull int[] iArr);
    }

    int a();

    Bitmap b();

    void c();

    void clear();

    int d();

    void e(@NonNull Bitmap.Config config);

    int f();

    void g();

    @NonNull
    ByteBuffer getData();

    int h();
}
