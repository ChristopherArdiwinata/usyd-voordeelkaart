package eo;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import jn.e;

/* JADX INFO: compiled from: EmptySignature.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f26645b = new a();

    private a() {
    }

    @NonNull
    public static a c() {
        return f26645b;
    }

    public String toString() {
        return "EmptySignature";
    }

    @Override // jn.e
    public void b(@NonNull MessageDigest messageDigest) {
    }
}
