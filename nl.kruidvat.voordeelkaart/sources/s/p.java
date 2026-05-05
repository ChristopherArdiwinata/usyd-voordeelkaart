package s;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f66798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f66799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f66800c;

    public String a() {
        String str = this.f66799b;
        if (str == null) {
            return str;
        }
        if ("".equalsIgnoreCase(str.trim())) {
            return null;
        }
        return this.f66799b;
    }

    public boolean b() {
        return !String.valueOf(false).equalsIgnoreCase(this.f66798a);
    }

    @NonNull
    public String toString() {
        return "LogoProperty{show='" + this.f66798a + "', url='" + this.f66799b + "', height='" + ((String) null) + "', width='" + ((String) null) + "', contentDescription='" + this.f66800c + "'}";
    }
}
