package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: compiled from: Person.java */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    CharSequence f6432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IconCompat f6433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f6434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f6435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f6436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f6437f;

    /* JADX INFO: compiled from: Person.java */
    static class a {
        static Person a(t tVar) {
            return new Person.Builder().setName(tVar.c()).setIcon(tVar.a() != null ? tVar.a().n() : null).setUri(tVar.d()).setKey(tVar.b()).setBot(tVar.e()).setImportant(tVar.f()).build();
        }
    }

    public IconCompat a() {
        return this.f6433b;
    }

    public String b() {
        return this.f6435d;
    }

    public CharSequence c() {
        return this.f6432a;
    }

    public String d() {
        return this.f6434c;
    }

    public boolean e() {
        return this.f6436e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        String strB = b();
        String strB2 = tVar.b();
        return (strB == null && strB2 == null) ? Objects.equals(Objects.toString(c()), Objects.toString(tVar.c())) && Objects.equals(d(), tVar.d()) && Boolean.valueOf(e()).equals(Boolean.valueOf(tVar.e())) && Boolean.valueOf(f()).equals(Boolean.valueOf(tVar.f())) : Objects.equals(strB, strB2);
    }

    public boolean f() {
        return this.f6437f;
    }

    public String g() {
        String str = this.f6434c;
        if (str != null) {
            return str;
        }
        if (this.f6432a == null) {
            return "";
        }
        return "name:" + ((Object) this.f6432a);
    }

    public Person h() {
        return a.a(this);
    }

    public int hashCode() {
        String strB = b();
        return strB != null ? strB.hashCode() : Objects.hash(c(), d(), Boolean.valueOf(e()), Boolean.valueOf(f()));
    }

    public Bundle i() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f6432a);
        IconCompat iconCompat = this.f6433b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.m() : null);
        bundle.putString("uri", this.f6434c);
        bundle.putString("key", this.f6435d);
        bundle.putBoolean("isBot", this.f6436e);
        bundle.putBoolean("isImportant", this.f6437f);
        return bundle;
    }
}
