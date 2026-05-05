package o;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class a extends s.f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f55399m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f55400n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f55401o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public s.f f55402p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f55403q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f55404r = 8;

    @Override // s.f
    @NonNull
    public String a() {
        String str = this.f66772g;
        return str == null ? "" : str;
    }

    @Override // s.f
    public void b(int i11) {
        this.f55399m = i11;
    }

    @Override // s.f
    @NonNull
    public String c() {
        String str = this.f66768c;
        return str != null ? str : "#E8E8E8";
    }

    @Override // s.f
    public int d() {
        return this.f55399m;
    }
}
