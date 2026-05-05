package kh0;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f44703d = new c("ml-dsa-44", 2, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f44704e = new c("ml-dsa-65", 3, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f44705f = new c("ml-dsa-87", 5, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f44706g = new c("ml-dsa-44-with-sha512", 2, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f44707h = new c("ml-dsa-65-with-sha512", 3, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f44708i = new c("ml-dsa-87-with-sha512", 5, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44711c;

    private c(String str, int i11, int i12) {
        this.f44710b = str;
        this.f44709a = i11;
        this.f44711c = i12;
    }

    a a(SecureRandom secureRandom) {
        return new a(this.f44709a, secureRandom);
    }

    public String b() {
        return this.f44710b;
    }
}
