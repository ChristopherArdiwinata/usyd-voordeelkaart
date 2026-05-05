package s;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f66793a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f66794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f66796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f66797e;

    @NonNull
    public String a() {
        String str = this.f66797e;
        return str != null ? str : "activate";
    }

    @NonNull
    public String toString() {
        return "LinkProperty{linkTextProperty=" + this.f66793a.toString() + "url=" + this.f66794b + "actionDescription=" + this.f66797e + '}';
    }
}
