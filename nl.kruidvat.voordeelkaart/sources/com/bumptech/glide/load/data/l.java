package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: LocalUriFetcher.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final boolean f14085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f14086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentResolver f14087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private T f14088d;

    l(ContentResolver contentResolver, Uri uri, boolean z11) {
        this.f14087c = contentResolver;
        this.f14086b = uri;
        this.f14085a = z11;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        T t11 = this.f14088d;
        if (t11 != null) {
            try {
                c(t11);
            } catch (IOException unused) {
            }
        }
    }

    protected abstract void c(T t11) throws IOException;

    protected abstract T d(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public jn.a e() {
        return jn.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void f(@NonNull com.bumptech.glide.g gVar, @NonNull d.a<? super T> aVar) {
        try {
            T tD = d(this.f14086b, this.f14087c);
            this.f14088d = tD;
            aVar.d(tD);
        } catch (FileNotFoundException e11) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e11);
            }
            aVar.c(e11);
        }
    }

    protected AssetFileDescriptor g(Uri uri) throws FileNotFoundException {
        return (this.f14085a && kn.b.d(uri) && kn.b.c()) ? kn.b.h(uri, this.f14087c) : this.f14087c.openAssetFileDescriptor(uri, "r");
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
