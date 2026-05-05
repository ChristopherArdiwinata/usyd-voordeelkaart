package nv;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CompositeFilter.java */
/* JADX INFO: loaded from: classes4.dex */
public class e extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<j> f55270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f55271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<i> f55272c;

    /* JADX INFO: compiled from: CompositeFilter.java */
    public enum a {
        AND("and"),
        OR("or");

        private final String text;

        a(String str) {
            this.text = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.text;
        }
    }

    public e(List<j> list, a aVar) {
        this.f55270a = new ArrayList(list);
        this.f55271b = aVar;
    }

    @Override // nv.j
    public String a() {
        StringBuilder sb2 = new StringBuilder();
        if (g()) {
            Iterator<j> it = this.f55270a.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().a());
            }
            return sb2.toString();
        }
        sb2.append(this.f55271b.toString() + "(");
        sb2.append(TextUtils.join(",", this.f55270a));
        sb2.append(")");
        return sb2.toString();
    }

    @Override // nv.j
    public List<i> b() {
        List<i> list = this.f55272c;
        if (list != null) {
            return Collections.unmodifiableList(list);
        }
        this.f55272c = new ArrayList();
        Iterator<j> it = this.f55270a.iterator();
        while (it.hasNext()) {
            this.f55272c.addAll(it.next().b());
        }
        return Collections.unmodifiableList(this.f55272c);
    }

    public List<j> c() {
        return Collections.unmodifiableList(this.f55270a);
    }

    public a d() {
        return this.f55271b;
    }

    public boolean e() {
        return this.f55271b == a.AND;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof e)) {
            e eVar = (e) obj;
            if (this.f55271b == eVar.f55271b && this.f55270a.equals(eVar.f55270a)) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        Iterator<j> it = this.f55270a.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof e) {
                return false;
            }
        }
        return true;
    }

    public boolean g() {
        return f() && e();
    }

    public int hashCode() {
        return ((1147 + this.f55271b.hashCode()) * 31) + this.f55270a.hashCode();
    }

    public String toString() {
        return a();
    }
}
