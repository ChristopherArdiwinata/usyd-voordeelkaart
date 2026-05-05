package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.d;
import java.io.IOException;

/* JADX INFO: compiled from: AssetPathFetcher.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AssetManager f14062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f14063c;

    public b(AssetManager assetManager, String str) {
        this.f14062b = assetManager;
        this.f14061a = str;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        T t11 = this.f14063c;
        if (t11 == null) {
            return;
        }
        try {
            c(t11);
        } catch (IOException unused) {
        }
    }

    protected abstract void c(T t11) throws IOException;

    protected abstract T d(AssetManager assetManager, String str) throws IOException;

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public jn.a e() {
        return jn.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public void f(@NonNull com.bumptech.glide.g gVar, @NonNull d.a<? super T> aVar) {
        try {
            T tD = d(this.f14062b, this.f14061a);
            this.f14063c = tD;
            aVar.d(tD);
        } catch (IOException e11) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e11);
            }
            aVar.c(e11);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
