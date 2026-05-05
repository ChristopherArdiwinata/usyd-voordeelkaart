package rn;

import android.content.Context;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jn.k;

/* JADX INFO: compiled from: UnitTransformation.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c<T> implements k<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k<?> f66087b = new c();

    private c() {
    }

    @NonNull
    public static <T> c<T> c() {
        return (c) f66087b;
    }

    @Override // jn.e
    public void b(@NonNull MessageDigest messageDigest) {
    }

    @Override // jn.k
    @NonNull
    public ln.c<T> a(@NonNull Context context, @NonNull ln.c<T> cVar, int i11, int i12) {
        return cVar;
    }
}
