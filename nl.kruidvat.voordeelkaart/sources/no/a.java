package no;

import com.fasterxml.jackson.core.JsonParseException;
import java.util.HashSet;

/* JADX INFO: compiled from: DupDetector.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f54950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f54951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f54952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected HashSet<String> f54953d;

    private a(Object obj) {
        this.f54950a = obj;
    }

    public static a e(com.fasterxml.jackson.core.e eVar) {
        return new a(eVar);
    }

    public static a f(com.fasterxml.jackson.core.g gVar) {
        return new a(gVar);
    }

    public a a() {
        return new a(this.f54950a);
    }

    public Object b() {
        return this.f54950a;
    }

    public boolean c(String str) throws JsonParseException {
        String str2 = this.f54951b;
        if (str2 == null) {
            this.f54951b = str;
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        String str3 = this.f54952c;
        if (str3 == null) {
            this.f54952c = str;
            return false;
        }
        if (str.equals(str3)) {
            return true;
        }
        if (this.f54953d == null) {
            HashSet<String> hashSet = new HashSet<>(16);
            this.f54953d = hashSet;
            hashSet.add(this.f54951b);
            this.f54953d.add(this.f54952c);
        }
        return !this.f54953d.add(str);
    }

    public void d() {
        this.f54951b = null;
        this.f54952c = null;
        this.f54953d = null;
    }
}
