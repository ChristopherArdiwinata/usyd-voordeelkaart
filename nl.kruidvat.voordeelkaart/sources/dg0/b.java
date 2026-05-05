package dg0;

import cg0.d;
import cg0.e;

/* JADX INFO: loaded from: classes6.dex */
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f24260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f24261d;

    public b(String str, int i11) {
        this(str, i11, null, e.ANY);
    }

    @Override // cg0.d
    public String a() {
        return this.f24258a;
    }

    public b(String str, int i11, Object obj, e eVar) {
        this.f24258a = str;
        this.f24259b = i11;
        this.f24260c = obj;
        if (obj instanceof e) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        this.f24261d = eVar;
    }
}
