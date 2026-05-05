package bp;

import com.adyen.checkout.components.core.Address;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: NamedType.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Class<?> f10629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f10630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f10631c;

    public b(Class<?> cls) {
        this(cls, null);
    }

    public String a() {
        return this.f10631c;
    }

    public Class<?> b() {
        return this.f10629a;
    }

    public boolean c() {
        return this.f10631c != null;
    }

    public void d(String str) {
        if (str == null || str.isEmpty()) {
            str = null;
        }
        this.f10631c = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != b.class) {
            return false;
        }
        b bVar = (b) obj;
        return this.f10629a == bVar.f10629a && Objects.equals(this.f10631c, bVar.f10631c);
    }

    public int hashCode() {
        return this.f10630b;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[NamedType, class ");
        sb2.append(this.f10629a.getName());
        sb2.append(", name: ");
        if (this.f10631c == null) {
            str = Address.ADDRESS_NULL_PLACEHOLDER;
        } else {
            str = "'" + this.f10631c + "'";
        }
        sb2.append(str);
        sb2.append("]");
        return sb2.toString();
    }

    public b(Class<?> cls, String str) {
        this.f10629a = cls;
        this.f10630b = cls.getName().hashCode() + (str == null ? 0 : str.hashCode());
        d(str);
    }
}
